package com.example.mobile_app_for_photo_sharing.screens.createpost

import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import com.example.mobile_app_for_photo_sharing.components.AppBottomBar
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

//выбор фотографии для публикации
@Composable
fun CreatePostScreen(
    onFriendsClick:()->Unit,
    onGalleryClick:()->Unit,
    onCreateClick:()->Unit,
    onNotifycationsClick:()->Unit,
    onProfileClick:()->Unit,
    onSettingsClick:()->Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground),


    ){
        TopIcon(
            message = "",
            onSettingsClick = onSettingsClick
        )

            Column(
                modifier = Modifier
                .fillMaxSize()
                .background(AppColors.FeedBackground),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = ColorPainter(Color.Gray),
                        modifier = Modifier.size(350.dp)
                            .padding(horizontal = 0.dp, vertical = 20.dp)
                            .shadow(10.dp, shape = RoundedCornerShape(16.dp))
                            .clip(RoundedCornerShape(16.dp)),
                        contentDescription = stringResource(R.string.textChoosePhoto)
                    )
                    Text(
                        text = stringResource(R.string.textChoosePhoto),
                        color = AppColors.White,
                        fontSize = 45.sp
                    )
                }
                Button(
                    onClick = {},
                    modifier = Modifier.widthIn(350.dp),
                    shape = RoundedCornerShape(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = AppColors.White,       // цвет текста
                        containerColor = AppColors.PurpleButton
                    )     // цвет фона

                ) { Text(stringResource(R.string.textEdit), fontSize = 25.sp) }
                Button(
                    onClick = {},
                    modifier = Modifier.widthIn(350.dp),
                    shape = RoundedCornerShape(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = AppColors.Text,       // цвет текста
                        containerColor = AppColors.Accent
                    )     // цвет фона

                ) { Text(stringResource(R.string.textSentPhoto), fontSize = 25.sp) }


            }
        }
    }
