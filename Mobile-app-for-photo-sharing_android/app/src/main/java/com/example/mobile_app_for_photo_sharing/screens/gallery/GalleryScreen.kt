package com.example.mobile_app_for_photo_sharing.screens.gallery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobile_app_for_photo_sharing.components.EmptyState
import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import java.nio.file.WatchEvent
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.res.stringResource
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.data.model.Photo

@Composable
fun GalleryScreen(
    friends: List<Photo>,//
    onAddFriendClick: () -> Unit,
    onSendToFriend: (Friend) -> Unit,
    onRemoveFriend: (Friend) -> Unit,
    onSettingsClick:()->Unit
){
    Column(
        modifier = Modifier.fillMaxSize().background(AppColors.FeedBackground)
    ) {
        //верхняя панель
        TopIcon(
            message = stringResource(R.string.textListOfFriends),
            onSettingsClick = onSettingsClick
        )
        Row(){
            Column(){}//ну здесь можно пербор по четным
            Column(){ }//тут по нечетным
            //в цикле создавать компонент с картинкой и отправителем
        }
    }
}