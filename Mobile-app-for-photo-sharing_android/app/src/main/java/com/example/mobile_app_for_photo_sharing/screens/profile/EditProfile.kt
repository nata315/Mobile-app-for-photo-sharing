package com.example.mobile_app_for_photo_sharing.screens.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun EditProfile(
    username: String,
    email: String,
    avatarUrl: String?,
    onSaveClick: (String, Uri?) -> Unit,
    onCancelClick: () -> Unit
) {

    var userName by remember(username) {
        mutableStateOf(username)
    }

    var selectedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    // Открытие галереи
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp)
            .heightIn(min = 450.dp)
            .shadow(10.dp, RoundedCornerShape(25.dp))
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.SkyBlue)
            .padding(vertical = 20.dp),

        contentAlignment = Alignment.TopCenter
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Верхние кнопки
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                IconButton(
                    onClick = onCancelClick
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Отмена",
                        tint = AppColors.Text
                    )
                }

                IconButton(
                    onClick = {
                        onSaveClick(
                            userName.trim(),
                            selectedImageUri
                        )
                    },
                    enabled = userName.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Done,
                        contentDescription = "Сохранить",
                        tint = AppColors.Text
                    )
                }
            }

            // Фотография профиля
            Box(
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .size(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(8.dp, CircleShape)
                        .clip(CircleShape)
                        .background(AppColors.Lavender),
                    contentAlignment = Alignment.Center
                ) {
                    val imageModel = selectedImageUri ?: avatarUrl

                    if (imageModel != null && imageModel.toString().isNotBlank()) {
                        AsyncImage(
                            model = imageModel,
                            contentDescription = "Фото профиля",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Outlined.AddAPhoto,
                            contentDescription = "Нет фотографии",
                            tint = AppColors.Text,
                            modifier = Modifier.size(55.dp)
                        )
                    }
                }

                // Отдельная кнопка изменения фотографии
                IconButton(
                    onClick = {
                        galleryLauncher.launch("image/*")
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(46.dp)
                        .background(
                            color = AppColors.SkyBlue,
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AddAPhoto,
                        contentDescription = "Изменить фотографию",
                        tint = AppColors.Text
                    )
                }
            }

            OutlinedTextField(
                value = userName,
                onValueChange = {
                    userName = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp),
                label = {
                    Text("Имя пользователя")
                },
                singleLine = true
            )

            OutlinedTextField(
                value = email,
                onValueChange = {},
                enabled = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp),
                label = {
                    Text("Email")
                },
                singleLine = true
            )
        }
    }
}