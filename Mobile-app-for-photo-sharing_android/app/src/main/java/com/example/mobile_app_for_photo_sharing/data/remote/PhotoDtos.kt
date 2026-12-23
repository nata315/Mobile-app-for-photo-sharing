package com.example.mobile_app_for_photo_sharing.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SentPhotoDto(

    @SerialName("message_id")
    val messageId: String,

    @SerialName("sender_id")
    val senderId: String,

    val caption: String? = null,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("storage_path")
    val storagePath: String,

    @SerialName("file_name")
    val fileName: String,

    @SerialName("mime_type")
    val mimeType: String,

    @SerialName("file_size")
    val fileSize: Long,

    @SerialName("recipients_count")
    val recipientsCount: Int
)

@Serializable
data class ReceivedPhotoDto(
    @SerialName("message_id")
    val messageId: String,

    @SerialName("sender_id")
    val senderId: String,

    @SerialName("sender_name")
    val senderName: String,

    @SerialName("sender_avatar_path")
    val senderAvatarPath: String? = null,

    val caption: String? = null,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("storage_path")
    val storagePath: String,

    @SerialName("file_name")
    val fileName: String,

    @SerialName("mime_type")
    val mimeType: String,

    @SerialName("file_size")
    val fileSize: Long,

    @SerialName("read_at")
    val readAt: String? = null
)