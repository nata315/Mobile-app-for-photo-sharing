package com.example.mobile_app_for_photo_sharing.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FriendRequest(
    val id: String,

    @SerialName("sender_id")
    val senderId: String,

    val username: String,



    @SerialName("friend_code")
    val friendCode: String,

    @SerialName("created_at")
    val createdAt: String,

    @SerialName("avatar_path")
    val avatarPath: String? = null,
    @Transient
    val avatarUrl: String? = null
)