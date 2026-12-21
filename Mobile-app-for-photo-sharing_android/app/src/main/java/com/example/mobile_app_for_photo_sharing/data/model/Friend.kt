package com.example.mobile_app_for_photo_sharing.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Friend(
    val id: String,
    val name: String
)