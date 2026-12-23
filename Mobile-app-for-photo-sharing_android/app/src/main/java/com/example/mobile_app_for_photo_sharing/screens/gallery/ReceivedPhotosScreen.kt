package com.example.mobile_app_for_photo_sharing.screens.gallery

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem
import com.example.mobile_app_for_photo_sharing.data.repository.PhotoRepository
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun ReceivedPhotosScreen(
    onSettingsClick: () -> Unit
) {
    val repository = remember {
        PhotoRepository()
    }

    var photos by remember {
        mutableStateOf<List<PhotoItem>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var error by remember {
        mutableStateOf<String?>(null)
    }

    var selectedPhoto by remember {
        mutableStateOf<PhotoItem?>(null)
    }

    LaunchedEffect(Unit) {
        isLoading = true

        try {
            photos = repository.getReceivedPhotos()
            error = null
        } catch (e: Exception) {
            error = e.message ?: "Ошибка загрузки фотографий"
        }

        isLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground)
    ) {
        TopIcon(
            message = "Полученные фотографии",
            onSettingsClick = onSettingsClick
        )

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = error!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            photos.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Пока никто не отправлял вам фотографии",
                        color = AppColors.GreyText
                    )
                }
            }

            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = photos,
                        key = { it.messageId }
                    ) { photo ->
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            AsyncImage(
                                model = photo.imageUrl,
                                contentDescription = "Фотография от друга",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(AppColors.SkyBlue)
                                    .clickable {
                                        selectedPhoto = photo
                                    },
                                contentScale = ContentScale.Crop,
                                onError = { state ->
                                    Log.e(
                                        "RECEIVED_PHOTO_COIL",
                                        "Ошибка загрузки фото ${photo.messageId}",
                                        state.result.throwable
                                    )
                                }
                            )

                            Text(
                                text = formatPhotoDate(photo.createdAt),
                                color = AppColors.GreyText,
                                fontSize = 11.sp
                            )

                            Text(
                                text = "От: ${photo.senderName ?: "Пользователь"}",
                                color = AppColors.Text,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )

                            photo.caption?.takeIf { it.isNotBlank() }?.let { caption ->
                                Text(
                                    text = caption,
                                    color = AppColors.GreyText,
                                    fontSize = 12.sp,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    selectedPhoto?.let { photo ->
        Dialog(
            onDismissRequest = { selectedPhoto = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
            ) {
                AsyncImage(
                    model = photo.imageUrl,
                    contentDescription = "Полный размер фотографии",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )

                IconButton(
                    onClick = { selectedPhoto = null },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .background(
                            Color.Black.copy(alpha = 0.6f),
                            RoundedCornerShape(50)
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Закрыть",
                        tint = Color.White
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.65f))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "От: ${photo.senderName ?: "Пользователь"}",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = formatPhotoDate(photo.createdAt),
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )

                    photo.caption?.takeIf { it.isNotBlank() }?.let { caption ->
                        Text(
                            text = caption,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

private fun formatPhotoDate(rawDate: String): String {
    return try {
        val instant = Instant.parse(rawDate)
        val formatter = DateTimeFormatter
            .ofPattern("dd.MM.yyyy HH:mm", Locale.getDefault())
            .withZone(ZoneId.systemDefault())
        formatter.format(instant)
    } catch (_: Exception) {
        rawDate
    }
}
