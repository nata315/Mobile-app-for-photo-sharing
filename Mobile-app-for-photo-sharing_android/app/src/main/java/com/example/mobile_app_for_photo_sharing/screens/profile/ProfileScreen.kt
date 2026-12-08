package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.background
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
import com.example.mobile_app_for_photo_sharing.components.EmptyState
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun ProfileScreen(
    onFriendsClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCreateClick: () -> Unit,
    onNotifycationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit
    //EditProfile:()->Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().background(AppColors.FeedBackground)
    ) {
        TopIcon(
            message = "",
            onSettingsClick = onSettingsClick
        )
        //основная часть
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.FeedBackground)
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ){
            //проверить состояние аутентификации с бд и показать нужный экран


            //Login();//->//
            //EditProfile();//->//
            ProfileView()//EditProfile);
        }

    }
}