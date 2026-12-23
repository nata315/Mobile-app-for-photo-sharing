
package com.example.mobile_app_for_photo_sharing.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
data class PhotoItem(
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
    val recipientsCount: Int = 0,

    @SerialName("sender_name")
    val senderName: String? = null,

    @SerialName("sender_avatar_path")
    val senderAvatarPath: String? = null,

    @SerialName("read_at")
    val readAt: String? = null,

    @Transient
    val imageUrl: String? = null
)
