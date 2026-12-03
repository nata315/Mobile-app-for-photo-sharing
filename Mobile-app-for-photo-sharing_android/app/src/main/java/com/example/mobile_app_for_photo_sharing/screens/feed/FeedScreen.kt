package com.example.mobile_app_for_photo_sharing.screens.feed

import androidx.compose.foundation.background
import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mobile_app_for_photo_sharing.components.AppBottomBar
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun FeedScreen(
    onFriendsClick:() -> Unit,
    onGalleryClick:()-> Unit,
    onCreateClick:() -> Unit,
    onNotifycationsClick:() -> Unit,
    onProfileClick:()->Unit,
    onSettingsClick:()->Unit
){
    Column(
        modifier = Modifier.fillMaxSize().background(AppColors.FeedBackground)
    ) {
        //верхняя панель
        TopIcon(
            message = stringResource(R.string.textPublicationFeed),
            onSettingsClick = onSettingsClick
        )
        //Основная область ленты
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Text(
                text = stringResource(R.string.textNoPublications),
                color = AppColors.Text,
                modifier = Modifier.padding(top = 14.dp)
            )
        }

    }
}


