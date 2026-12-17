package com.example.mobile_app_for_photo_sharing.screens.friends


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
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.screens.friends.AddFriendsScreen


@Composable
fun FriendsScreen(//просмотр списка друзей
    friends: List<Friend>,
    onAddFriendClick:  () -> Unit,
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
        //список
        Box(
            modifier = Modifier
                .weight(1f)
                .background(AppColors.FeedInBackground)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            if (friends.isEmpty()) {
                EmptyState(stringResource(R.string.textNoFriends))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 6.dp),
                    contentPadding = PaddingValues(vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = friends,
                        key = { friend -> friend.id }
                    ) { friend ->
                        FriendItem(
                            friend = friend,
                            onSendClick = { onSendToFriend(friend) },
                            onDeleteClick = { onRemoveFriend(friend) }
                        )
                    }
                }
            }

            // кнопка добавления друга
            IconButton(
                onClick = onAddFriendClick,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(30.dp)
                    .size(40.dp)
                    .background(
                        color = AppColors.Lavender,
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Outlined.PersonAdd,
                    contentDescription = stringResource(R.string.textAddFriend),
                    tint = AppColors.Text
                )
            }
        }
    }
}
@Composable
private fun FriendItem(
    friend: Friend,
    onSendClick: () -> Unit,
    onDeleteClick: () -> Unit
){
    Row(
        modifier = Modifier.fillMaxWidth().height(48.dp).background(AppColors.FeedBackground).padding(horizontal = 6.dp, vertical = 10.dp),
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
            color = AppColors.Text,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )
        //отправить фото
        IconButton(onClick = onSendClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.Send,
                contentDescription = "Отправить фотографию",
                tint = AppColors.Text
            )
        }
        //удалить друга
        IconButton(onClick = onDeleteClick) {
            Icon(
                imageVector = Icons.Outlined.DeleteOutline,
                contentDescription = "Удалить друга",
                tint = AppColors.Text
            )
        }
    }
}
@Composable
private fun PostFriendItem(
    friend: Friend,
    onSendClick: () -> Unit,
    onDeleteClick: () -> Unit
){
    Row(
        modifier = Modifier.fillMaxWidth().height(48.dp).background(AppColors.FeedBackground).padding(horizontal = 6.dp, vertical = 10.dp),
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
            color = AppColors.Text,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )
        val checkedState = remember { mutableStateOf(false) }
        Checkbox(
            checked = checkedState.value,
            onCheckedChange = { checkedState.value = it }
        )
    }
}