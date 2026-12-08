package com.example.mobile_app_for_photo_sharing.screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun Component(//одно уведомление
    message: String,//send/friend
    modifier: Modifier = Modifier,
    friend: Friend,
    onSendClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Box(
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(48.dp).background(AppColors.FeedBackground).padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            //Временный текстовый аватар
            Box(
                modifier = Modifier.size(34.dp).background(
                    color = AppColors.Lavender,
                    shape = CircleShape
                ),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = friend.name.take(1).uppercase(),
                    color = AppColors.Text
                )
            }
            //имя друга
            Text(
                text = friend.name,
                color = AppColors.PurpleButton,
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            )
            if(message == "send"){
                Text(
                    text = stringResource(R.string.textSentPhoto),
                    color = AppColors.Text,
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                )
            }
            else if(message == "friend"){
                //отправить фото
                Text(
                    text = stringResource(R.string.textSentFriendRequest),
                    color = AppColors.Text,
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                )
                IconButton(onClick = onSendClick) {
                    Icon(
                        imageVector = Icons.Outlined.PersonAdd,
                        contentDescription = stringResource(R.string.textAddFriend),
                        tint = AppColors.Text
                    )
                }
                //удалить друга
                IconButton(onClick = onDeleteClick) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = stringResource(R.string.textDeleteFriend),
                        tint = AppColors.Text
                    )
                }
            }

        }
    }
}