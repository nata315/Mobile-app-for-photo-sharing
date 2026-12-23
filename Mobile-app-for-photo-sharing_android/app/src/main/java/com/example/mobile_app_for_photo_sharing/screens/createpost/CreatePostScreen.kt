
package com.example.mobile_app_for_photo_sharing.screens.createpost

import android.net.Uri

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

import coil.compose.AsyncImage

import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.components.UserAvatar
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun CreatePostScreen(
    onFriendsClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCreateClick: () -> Unit,
    onNotifycationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit
) {

    val viewModel: CreatePostViewModel = viewModel()
    val state by viewModel.uiState.collectAsState()

    val context = LocalContext.current

    var selectedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var caption by remember {
        mutableStateOf("")
    }

    val selectedFriendIds = remember {
        mutableStateListOf<String>()
    }

    // Галерея
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri
    }

    LaunchedEffect(Unit) {
        viewModel.loadFriends()
    }

    // После успешной отправки очищаем форму
    LaunchedEffect(state.message) {
        if (state.message != null) {
            selectedImageUri = null
            caption = ""
            selectedFriendIds.clear()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground)
    ) {

        TopIcon(
            message = "Отправить фотографию",
            onSettingsClick = onSettingsClick
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Выберите фотографию",
                color = AppColors.Text,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            // Предварительный просмотр
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(AppColors.Lavender)
                    .clickable {
                        galleryLauncher.launch("image/*")
                    },
                contentAlignment = Alignment.Center
            ) {

                if (selectedImageUri != null) {

                    AsyncImage(
                        model = selectedImageUri,
                        contentDescription = "Выбранная фотография",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                } else {

                    Text(
                        text = "Нажмите, чтобы выбрать фото",
                        color = AppColors.Text,
                        fontSize = 18.sp
                    )
                }
            }

            Button(
                onClick = {
                    galleryLauncher.launch("image/*")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.PurpleButton
                )
            ) {
                Text("Выбрать фотографию")
            }

            // Подпись
            OutlinedTextField(
                value = caption,
                onValueChange = {
                    caption = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Подпись к фотографии")
                },
                placeholder = {
                    Text("Введите сообщение...")
                },
                minLines = 2,
                maxLines = 4
            )

            HorizontalDivider()

            Text(
                text = "Выберите получателей",
                color = AppColors.Text,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            if (state.isLoadingFriends) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

            } else if (state.friends.isEmpty()) {

                Text(
                    text = "У вас пока нет друзей",
                    color = AppColors.GreyText
                )

            } else {

                Text(
                    text = "Выбрано: ${selectedFriendIds.size}",
                    color = AppColors.PurpleButton
                )

                state.friends.forEach { friend ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppColors.SkyBlue)
                            .padding(10.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        UserAvatar(
                            name = friend.name,
                            avatarUrl = friend.avatarUrl,
                            size = 48.dp
                        )

                        Text(
                            text = friend.name,
                            color = AppColors.Text,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 12.dp)
                        )

                        Checkbox(
                            checked = friend.id in selectedFriendIds,
                            onCheckedChange = { checked ->

                                if (checked) {
                                    if (friend.id !in selectedFriendIds) {
                                        selectedFriendIds.add(friend.id)
                                    }
                                } else {
                                    selectedFriendIds.remove(friend.id)
                                }
                            }
                        )
                    }
                }
            }

            // Ошибка
            state.error?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            // Успех
            state.message?.let { message ->
                Text(
                    text = message,
                    color = AppColors.PurpleButton,
                    fontWeight = FontWeight.Bold
                )
            }

            // Отправка
            Button(
                onClick = {

                    selectedImageUri?.let { uri ->

                        viewModel.sendPhoto(
                            context = context,
                            uri = uri,
                            receiverIds = selectedFriendIds.toList(),
                            caption = caption
                        )
                    }
                },
                enabled = selectedImageUri != null &&
                        selectedFriendIds.isNotEmpty() &&
                        !state.isSending,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),

                shape = RoundedCornerShape(30.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Accent,
                    contentColor = AppColors.Text
                )
            ) {

                if (state.isSending) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = AppColors.Text
                    )

                } else {

                    Text(
                        text = "ОТПРАВИТЬ ФОТО",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
