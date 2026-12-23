package com.example.mobile_app_for_photo_sharing.screens.profile

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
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
import com.example.mobile_app_for_photo_sharing.components.UserAvatar
import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun ProfileView(
    username: String,
    email: String,
    avatarUrl: String?,
    friendsCount: Int,
    publicationsCount: Int,
    sentPhotos: List<PhotoItem>,
    onEditProfileClick: () -> Unit,
    onDeletePhoto: (PhotoItem) -> Unit
) {
    var selectedPhoto by remember {
        mutableStateOf<PhotoItem?>(null)
    }
    var photoToDelete by remember {
        mutableStateOf<PhotoItem?>(null)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    UserAvatar(
                        name = username,
                        avatarUrl = avatarUrl,
                        size = 110.dp
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 16.dp)
                    ) {
                        Text(
                            text = username,
                            color = AppColors.Text,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = email,
                            color = AppColors.GreyText,
                            fontSize = 12.sp
                        )

                        Text(
                            text = "Друзья: $friendsCount",
                            color = AppColors.PurpleButton
                        )

                        Text(
                            text = "Публикации: $publicationsCount",
                            color = AppColors.PurpleButton
                        )

                        Button(
                            onClick = onEditProfileClick,
                            modifier = Modifier.padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AppColors.PurpleButton
                            ),
                            shape = RoundedCornerShape(30.dp)
                        ) {
                            Text("Изменить профиль")
                        }
                    }
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = "Отправленные фотографии",
                    color = AppColors.Text,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            }

            if (sentPhotos.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Text(
                        text = "Вы ещё не отправляли фотографии",
                        color = AppColors.GreyText,
                        modifier = Modifier.padding(vertical = 24.dp)
                    )
                }
            } else {
                items(
                    items = sentPhotos,
                    key = { it.messageId }
                ) { photo ->
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(AppColors.SkyBlue)
                        ) {
                            AsyncImage(
                                model = photo.imageUrl,
                                contentDescription = "Отправленная фотография",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clickable {
                                        selectedPhoto = photo
                                    },
                                contentScale = ContentScale.Crop,
                                onError = { state ->
                                    Log.e(
                                        "PHOTO_COIL",
                                        "Ошибка загрузки фото ${photo.messageId}, url=${photo.imageUrl}",
                                        state.result.throwable
                                    )
                                }
                            )

                            IconButton(
                                onClick = { photoToDelete = photo },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(5.dp)
                                    .size(38.dp)
                                    .background(
                                        Color.Black.copy(alpha = 0.55f),
                                        RoundedCornerShape(50)
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteOutline,
                                    contentDescription = "Удалить фотографию",
                                    tint = Color.White
                                )
                            }
                        }

                        Text(
                            text = formatPhotoDate(photo.createdAt),
                            color = AppColors.GreyText,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 5.dp)
                        )

                        Text(
                            text = "Получателей: ${photo.recipientsCount}",
                            color = AppColors.Text,
                            fontSize = 12.sp,
                            maxLines = 2,
                            modifier = Modifier.padding(top = 3.dp)
                        )

                        if (!photo.caption.isNullOrBlank()) {
                            Text(
                                text = photo.caption,
                                color = AppColors.Text,
                                fontSize = 13.sp,
                                maxLines = 2,
                                modifier = Modifier.padding(top = 3.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    // Полноэкранный просмотр выбранного фото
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

                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = { photoToDelete = photo },
                        modifier = Modifier.background(
                            Color.Black.copy(alpha = 0.6f),
                            RoundedCornerShape(50)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteOutline,
                            contentDescription = "Удалить фотографию",
                            tint = Color.White
                        )
                    }

                    IconButton(
                        onClick = { selectedPhoto = null },
                        modifier = Modifier.background(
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
                        text = formatPhotoDate(photo.createdAt),
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )

                    Text(
                        text = "Получателей: ${photo.recipientsCount}",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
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

    // Подтверждение удаления
    photoToDelete?.let { photo ->
        AlertDialog(
            onDismissRequest = { photoToDelete = null },
            title = { Text("Удалить фотографию?") },
            text = {
                Text("Она будет удалена из профиля и станет недоступна всем получателям.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeletePhoto(photo)
                        if (selectedPhoto?.messageId == photo.messageId) {
                            selectedPhoto = null
                        }
                        photoToDelete = null
                    }
                ) {
                    Text("Удалить")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { photoToDelete = null }
                ) {
                    Text("Отмена")
                }
            }
        )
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
        rawDate.take(16).replace('T', ' ')
    }
}
