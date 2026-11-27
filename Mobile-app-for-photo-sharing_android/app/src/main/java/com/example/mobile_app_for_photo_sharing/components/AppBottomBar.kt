package com.example.mobile_app_for_photo_sharing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.border
import androidx.compose.material.icons.outlined.People
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun AppBottomBar(
    onFriendsClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCreateClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxWidth().height(65.dp).background(AppColors.Lavender)
    ){
        Row(modifier = Modifier.fillMaxSize().padding(bottom = 12.dp),verticalAlignment = Alignment.CenterVertically)
        {
            BottomBarIcon(
                icon = Icons.Outlined.People,
                description = "Друзья",
                onClick = onFriendsClick,
                modifier = Modifier.weight(1f)
            )
            BottomBarIcon(
                icon = Icons.Outlined.Image,
                description = "Галерея",
                onClick = onGalleryClick,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.weight(1f))

            BottomBarIcon(
                icon = Icons.Outlined.NotificationsNone,
                description = "Уведомления",
                onClick = onNotificationsClick,
                modifier = Modifier.weight(1f)
            )
            BottomBarIcon(
                icon = Icons.Outlined.AccountCircle,
                description = "Профиль",
                onClick = onProfileClick,
                modifier = Modifier.weight(1f)
            )
        }

        IconButton(
            onClick = onCreateClick,
            modifier = Modifier.align(Alignment.Center).offset(y = (-15).dp).size(55.dp).clip(CircleShape).background(AppColors.Accent).border(7.dp, AppColors.Lavender, CircleShape)
        ){
            Icon(
                imageVector= Icons.Outlined.Add,
                contentDescription = "Создать публикацию",
                tint = AppColors.Text,
                modifier = Modifier.size(30.dp)
            )
        }
        }
    }

@Composable
private fun BottomBarIcon(
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ){
        IconButton(onClick = onClick){
            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = AppColors.Text,
                modifier = Modifier.size(27.dp)
            )
        }
    }
}