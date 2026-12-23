
package com.example.mobile_app_for_photo_sharing.data.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri

import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem
import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc
import io.github.jan.supabase.storage.storage
import io.ktor.http.ContentType

import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive

import java.io.ByteArrayOutputStream
import java.util.UUID

import kotlin.time.Duration.Companion.hours
import android.graphics.ImageDecoder
import android.os.Build
import android.util.Log
import com.example.mobile_app_for_photo_sharing.data.model.SentPhotoDto
import java.io.IOException
import kotlin.math.roundToInt
import com.example.mobile_app_for_photo_sharing.data.model.ReceivedPhotoDto

class PhotoRepository {

    private val supabase = SupabaseClientProvider.client

    companion object {
        const val BUCKET = "shared-photos"
        const val MAX_FILE_SIZE = 20 * 1024 * 1024
        const val MAX_IMAGE_DIMENSION = 1920
    }

    private fun getCurrentUserId(): String {
        return supabase.auth.currentSessionOrNull()
            ?.user?.id
            ?: throw IllegalStateException(
                "Пользователь не авторизован"
            )
    }
    private fun decodeImageLegacy(context: Context, uri: Uri): Bitmap {
        val resolver = context.contentResolver

        // Первый поток — только для определения размеров.
        val bounds = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }

        val boundsStream = resolver.openInputStream(uri)
            ?: throw IOException("Не удалось открыть поток фотографии для определения размеров")

        boundsStream.use {
            BitmapFactory.decodeStream(it, null, bounds)
        }

        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            throw IOException(
                "Не удалось определить размеры изображения: ${bounds.outWidth}x${bounds.outHeight}"
            )
        }

        // Вычисляем коэффициент предварительного уменьшения.
        val originalMaxSide = maxOf(bounds.outWidth, bounds.outHeight)
        var sampleSize = 1

        while (originalMaxSide / sampleSize > MAX_IMAGE_DIMENSION * 2) {
            sampleSize *= 2
        }

        // Важно: второй раз открываем URI, а не используем уже прочитанный поток.
        val options = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }

        val imageStream = resolver.openInputStream(uri)
            ?: throw IOException("Не удалось повторно открыть фотографию")

        return imageStream.use {
            BitmapFactory.decodeStream(it, null, options)
                ?: throw IOException("BitmapFactory не смог декодировать фотографию")
        }
    }

    // Сжатие изображения перед загрузкой
    private fun compressImage(context: Context, uri: Uri): ByteArray {
        // Открываем изображение с учётом версии Android.
        val bitmap = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val source = ImageDecoder.createSource(
                    context.contentResolver,
                    uri
                )

                ImageDecoder.decodeBitmap(source) { decoder, imageInfo, _ ->
                    // Нужен программный Bitmap, чтобы затем сохранить его в JPEG.
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE

                    val width = imageInfo.size.width.coerceAtLeast(1)
                    val height = imageInfo.size.height.coerceAtLeast(1)
                    val maxSide = maxOf(width, height)

                    // Сразу уменьшаем слишком большие изображения.
                    if (maxSide > MAX_IMAGE_DIMENSION) {
                        val scale = MAX_IMAGE_DIMENSION.toFloat() / maxSide

                        val targetWidth = (width * scale)
                            .roundToInt()
                            .coerceAtLeast(1)

                        val targetHeight = (height * scale)
                            .roundToInt()
                            .coerceAtLeast(1)

                        decoder.setTargetSize(targetWidth, targetHeight)
                    }
                }
            } else {
                decodeImageLegacy(context, uri)
            }
        } catch (e: Exception) {
            Log.e(
                "PHOTO_SEND",
                "Не удалось декодировать изображение. URI: $uri",
                e
            )

            throw IllegalStateException(
                "Не удалось прочитать выбранную фотографию: ${e.message}",
                e
            )
        }

        // Дополнительная проверка размера.
        val outputBitmap = try {
            val maxSide = maxOf(bitmap.width, bitmap.height)

            if (maxSide > MAX_IMAGE_DIMENSION) {
                val scale = MAX_IMAGE_DIMENSION.toFloat() / maxSide

                Bitmap.createScaledBitmap(
                    bitmap,
                    (bitmap.width * scale).roundToInt().coerceAtLeast(1),
                    (bitmap.height * scale).roundToInt().coerceAtLeast(1),
                    true
                )
            } else {
                bitmap
            }
        } catch (e: Exception) {
            bitmap.recycle()
            throw e
        }

        return try {
            ByteArrayOutputStream().use { output ->
                val success = outputBitmap.compress(
                    Bitmap.CompressFormat.JPEG,
                    85,
                    output
                )

                if (!success) {
                    throw IOException("Не удалось преобразовать фотографию в JPEG")
                }

                output.toByteArray()
            }
        } finally {
            if (outputBitmap !== bitmap) {
                outputBitmap.recycle()
            }
            bitmap.recycle()
        }
    }

    // Отправка фотографии нескольким друзьям
    suspend fun sendPhoto(
        context: Context,
        uri: Uri,
        receiverIds: List<String>,
        caption: String?
    ) {

        require(receiverIds.isNotEmpty()) {
            "Выберите хотя бы одного получателя"
        }

        require(receiverIds.distinct().size == receiverIds.size) {
            "В списке есть повторяющиеся получатели"
        }

        val senderId = getCurrentUserId()
        val messageId = UUID.randomUUID().toString()

        val fileName = "$messageId.jpg"

        val storagePath =
            "$senderId/$messageId/$fileName"

        val bytes = compressImage(context, uri)

        require(bytes.isNotEmpty()) {
            "Фотография пустая"
        }

        require(bytes.size <= MAX_FILE_SIZE) {
            "Фотография слишком большая"
        }

        val bucket = supabase.storage.from(BUCKET)

        try {

            // 1. Загружаем файл
            bucket.upload(storagePath, bytes) {
                upsert = false
                contentType = ContentType.Image.JPEG
            }

            // 2. Сохраняем информацию в базе
            supabase.postgrest.rpc(
                function = "create_photo_message",
                parameters = buildJsonObject {

                    put(
                        "p_message_id",
                        messageId
                    )

                    put(
                        "p_storage_path",
                        storagePath
                    )

                    put(
                        "p_file_name",
                        fileName
                    )

                    put(
                        "p_mime_type",
                        "image/jpeg"
                    )

                    put(
                        "p_file_size",
                        bytes.size.toLong()
                    )

                    put(
                        "p_receiver_ids",
                        buildJsonArray {
                            receiverIds.forEach {
                                add(JsonPrimitive(it))
                            }
                        }
                    )

                    put(
                        "p_caption",
                        caption
                            ?.takeIf { it.isNotBlank() }
                            ?.let { JsonPrimitive(it) }
                            ?: JsonNull
                    )
                }
            )

        } catch (e: Exception) {

            // Если запись в базе не удалась,
            // пытаемся удалить загруженный файл
            runCatching {
                bucket.delete(storagePath)
            }

            throw e
        }
    }

    // Создание временной ссылки на приватный файл
    private suspend fun attachImageUrl(
        photo: PhotoItem
    ): PhotoItem {

        return try {
            val url = supabase.storage
                .from(BUCKET)
                .createSignedUrl(
                    path = photo.storagePath,
                    expiresIn = 24.hours
                )

            Log.d("PHOTO_DEBUG", "Path: ${photo.storagePath}")

            photo.copy(imageUrl = url)

        } catch (e: Exception) {
            Log.e(
                "PHOTO_DEBUG",
                "Ошибка получения ссылки: ${photo.storagePath}",
                e
            )
            throw e
        }
    }

    // Отправленные фотографии
    suspend fun getSentPhotos(): List<PhotoItem> {

        val result = supabase.postgrest
            .rpc("get_my_sent_photos")
            .decodeList<SentPhotoDto>()

        return result.map { item ->

            val photo = PhotoItem(
                messageId = item.messageId,
                senderId = item.senderId,
                caption = item.caption,
                createdAt = item.createdAt,
                storagePath = item.storagePath,
                fileName = item.fileName,
                mimeType = item.mimeType,
                fileSize = item.fileSize,
                recipientsCount = item.recipientsCount
            )

            attachImageUrl(photo)
        }
    }

    // Полученные фотографии
    suspend fun getReceivedPhotos(): List<PhotoItem> {

        val result = supabase.postgrest
            .rpc("get_my_received_photos")
            .decodeList<ReceivedPhotoDto>()

        return result.map { item ->

            val photo = PhotoItem(
                messageId = item.messageId,
                senderId = item.senderId,
                senderName = item.senderName,
                senderAvatarPath = item.senderAvatarPath,
                caption = item.caption,
                createdAt = item.createdAt,
                storagePath = item.storagePath,
                fileName = item.fileName,
                mimeType = item.mimeType,
                fileSize = item.fileSize,
                readAt = item.readAt
            )

            attachImageUrl(photo)
        }
    }




    // Удаление фотографии у всех получателей
    suspend fun deleteSentPhoto(
        photo: PhotoItem
    ): Boolean {

        val userId = getCurrentUserId()

        require(
            photo.storagePath.startsWith("$userId/")
        ) {
            "Можно удалить только собственную фотографию"
        }

        // Сначала удаляем данные и доступы в БД
        supabase.postgrest.rpc(
            function = "delete_my_photo_message",
            parameters = buildJsonObject {
                put(
                    "p_message_id",
                    photo.messageId
                )
            }
        )

        // Затем физически удаляем файл
        return runCatching {
            supabase.storage
                .from(BUCKET)
                .delete(photo.storagePath)
        }.isSuccess
    }
}
