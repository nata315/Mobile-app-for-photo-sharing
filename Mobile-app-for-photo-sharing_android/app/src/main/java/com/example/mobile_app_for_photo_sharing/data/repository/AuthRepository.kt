
package com.example.mobile_app_for_photo_sharing.data.repository

import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider
import com.example.mobile_app_for_photo_sharing.data.remote.ProfileCheck
import com.example.mobile_app_for_photo_sharing.data.remote.UserProfile
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.first
import android.content.Context
import android.net.Uri
import io.github.jan.supabase.storage.storage
import java.util.UUID
class AuthRepository {

    private val supabase = SupabaseClientProvider.client

    suspend fun register(email: String, password: String) {
        supabase.auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun login(email: String, password: String) {
        supabase.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun isLoggedIn(): Boolean {
        return supabase.auth.currentSessionOrNull() != null
    }

    suspend fun getCurrentUserId(): String {
        return supabase.auth.currentSessionOrNull()
            ?.user?.id
            ?: throw IllegalStateException("Пользователь не авторизован")
    }

    suspend fun getCurrentEmail(): String {
        return supabase.auth.currentSessionOrNull()
            ?.user?.email.orEmpty()
    }

    suspend fun logout() {
        supabase.auth.signOut()
    }

    suspend fun checkProfileExists(): Boolean {
        val userId = getCurrentUserId()

        val profiles = supabase
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeList<ProfileCheck>()

        return profiles.isNotEmpty()
    }

    // Получение профиля текущего пользователя
    suspend fun getProfile(): UserProfile? {
        val userId = getCurrentUserId()

        return supabase
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeList<UserProfile>()
            .firstOrNull()
    }

    // Сохранение имени пользователя
    suspend fun updateProfile(username: String) {
        val userId = getCurrentUserId()

        supabase
            .from("profiles")
            .update({
                set("username", username)
            }) {
                filter {
                    eq("id", userId)
                }
            }
    }
    suspend fun waitForSessionInitialization() {
        supabase.auth.sessionStatus.first {
            it != SessionStatus.Initializing
        }
    }

    // Загрузка фотографии профиля
    suspend fun uploadAvatar(
        context: Context,
        uri: Uri
    ): String {

        val userId = getCurrentUserId()

        val mimeType = context.contentResolver.getType(uri)
            ?: "image/jpeg"

        val extension = when (mimeType) {
            "image/png" -> "png"
            "image/webp" -> "webp"
            else -> "jpg"
        }

        val bytes = context.contentResolver
            .openInputStream(uri)
            ?.use { it.readBytes() }
            ?: throw IllegalStateException("Не удалось прочитать фотографию")

        require(bytes.isNotEmpty()) {
            "Выбранное изображение пустое"
        }

        val path = "$userId/${UUID.randomUUID()}.$extension"

        supabase.storage
            .from("avatars")
            .upload(path, bytes) {
                upsert = false
            }

        return path
    }


    // Сохранение пути фотографии в profiles
    suspend fun updateAvatarPath(path: String) {

        val userId = getCurrentUserId()

        supabase
            .from("profiles")
            .update({
                set("avatar_path", path)
            }) {
                filter {
                    eq("id", userId)
                }
            }
    }


    // Получение публичной ссылки
    fun getAvatarUrl(path: String): String {

        return supabase.storage
            .from("avatars")
            .publicUrl(path)
    }

}
