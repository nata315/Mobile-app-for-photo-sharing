package com.example.mobile_app_for_photo_sharing.screens.gallery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import androidx.compose.ui.res.stringResource
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem

@Composable
fun GalleryScreen(
    friends: List<PhotoItem>,//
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