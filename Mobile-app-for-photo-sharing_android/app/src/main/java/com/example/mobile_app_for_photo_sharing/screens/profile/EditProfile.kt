
package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun EditProfile(
    username: String,
    email: String,
    onSaveClick: (String) -> Unit,
    onCancelClick: () -> Unit
) {
    var userName by remember(username) {
        mutableStateOf(username)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        onSaveClick(userName.trim())
                    },
                    enabled = userName.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Done,
                        contentDescription = "Сохранить",
                        tint = AppColors.Text
                    )
                }

                IconButton(onClick = onCancelClick) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Отмена",
                        tint = AppColors.Text
                    )
                }
            }

            Box(
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .size(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = ColorPainter(Color.Gray),
                    contentDescription = "Фото профиля",
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(10.dp, CircleShape)
                        .clip(CircleShape)
                )

                Icon(
                    imageVector = Icons.Outlined.AddAPhoto,
                    contentDescription = "Добавить фото",
                    tint = AppColors.Text
                )
            }

            OutlinedTextField(
                value = userName,
                onValueChange = { userName = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp),
                label = { Text("Имя пользователя") },
                singleLine = true
            )

            OutlinedTextField(
                value = email,
                onValueChange = {},
                enabled = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp),
                label = { Text("Email") },
                singleLine = true
            )
        }
    }
}
