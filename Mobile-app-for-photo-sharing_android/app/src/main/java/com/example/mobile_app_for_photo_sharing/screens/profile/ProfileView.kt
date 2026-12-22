package com.example.mobile_app_for_photo_sharing.screens.profile

import android.media.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.mobile_app_for_photo_sharing.screens.profile.EditProfile
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors


@Composable
fun ProfileView(
    username: String,
    email: String,
    avatarUrl: String?,
    friendsCount: Int,
    publicationsCount: Int,
    onEditProfileClick: () -> Unit
) {
    val friends = stringResource(R.string.textFriends) + ": $friendsCount"
    val publications = stringResource(R.string.textPublications) + ": $publicationsCount"

    Column(
        modifier = Modifier.padding(15.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Box(
                modifier = Modifier.widthIn(220.dp).padding(start = 8.dp)
            ) {
                Column {
                    Text(
                        text = username,
                        color = AppColors.Text,
                        fontSize = 20.sp
                    )

                    Text(
                        text = friends,
                        color = AppColors.PurpleButton,
                        fontSize = 20.sp
                    )

                    Text(
                        text = publications,
                        color = AppColors.PurpleButton,
                        fontSize = 20.sp
                    )
                    //кнопка
                    Button(
                        onClick = {
                            onEditProfileClick();
                        },
                        modifier = Modifier.widthIn(200.dp).padding(vertical = 20.dp),
                        shape = RoundedCornerShape(60.dp),
                        colors = ButtonDefaults.buttonColors(
                            contentColor = AppColors.White,       // цвет текста
                            containerColor = AppColors.PurpleButton
                        )     // цвет фона

                    ) { Text(stringResource(R.string.textEdit), fontSize = 25.sp) }

                }
            }

            AsyncImage(
                model = avatarUrl,
                contentDescription = "Фото профиля",
                modifier = Modifier
                    .padding(horizontal = 0.dp).size(150.dp).padding(bottom = 8.dp)
                    .shadow(10.dp, shape = CircleShape)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }
        Box(
            //голубой
            modifier = Modifier
                .widthIn(300.dp)
                .height(600.dp)
                .background(AppColors.SkyBlue)
        ){
            //если нет фото
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = stringResource(R.string.textNoPublications))
            }
            //генерировать список по 2 последних фото
            //https://metanit.com/kotlin/jetpack/2.4.php
        }

    }
}