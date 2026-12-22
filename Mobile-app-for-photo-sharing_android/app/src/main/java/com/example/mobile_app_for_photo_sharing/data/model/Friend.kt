package com.example.mobile_app_for_photo_sharing.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
data class Friend(
    val id: String,
    val name: String,
    @SerialName("avatar_path")
    val avatarPath: String? = null,
    @Transient
    val avatarUrl: String? = null
)
