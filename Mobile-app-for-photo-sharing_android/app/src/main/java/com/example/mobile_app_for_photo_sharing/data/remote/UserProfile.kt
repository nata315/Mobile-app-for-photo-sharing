package com.example.mobile_app_for_photo_sharing.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val id: String,
    val username: String = "",

    @SerialName("avatar_path")
    val avatarPath: String? = null,

    @SerialName("friend_code")
    val friendCode: String = "",

    @SerialName("friends_count")
    val friendsCount: Int = 0,

    @SerialName("publication_count")
    val publicationCount: Int = 0,

    @SerialName("created_at")
    val createdAt: String? = null
)
