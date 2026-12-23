
package com.example.mobile_app_for_photo_sharing.screens.gallery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem
import com.example.mobile_app_for_photo_sharing.data.repository.PhotoRepository
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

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
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {

                            AsyncImage(
                                model = photo.imageUrl,
                                contentDescription = "Фотография от друга",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    .clip(
                                        RoundedCornerShape(12.dp)
                                    ),
                                contentScale = ContentScale.Crop
                            )

                            Text(
                                text = "От: ${photo.senderName ?: "Пользователь"}",
                                color = AppColors.Text,
                                fontSize = 13.sp
                            )

                            photo.caption?.let { caption ->
                                Text(
                                    text = caption,
                                    color = AppColors.GreyText,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
