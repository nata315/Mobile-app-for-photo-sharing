package com.example.mobile_app_for_photo_sharing.screens.friends

import android.content.ClipData
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowOutward
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.CopyAll
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.toClipEntry
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.screens.profile.ProfileViewModel
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import kotlinx.coroutines.launch
import androidx.compose.material3.Button
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.screens.friends.FriendsViewModel
@Composable
fun AddFriendsScreen(
    onSettingsClick: () -> Unit,
    onBackClick: () -> Unit = {}
) {
    val friendCode = remember { mutableStateOf("") }
    val context = LocalContext.current
    val clipboard = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()

    val profileViewModel: ProfileViewModel = viewModel()
    val state by profileViewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        profileViewModel.loadProfile()
    }

    val friendsViewModel: FriendsViewModel = viewModel()
    val friendsState by friendsViewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        friendsViewModel.loadData()
    }

    val friendCodeState = state.profile?.friendCode

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground)
    ) {
        // Верхняя панель
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            TopIcon(
                message = "",//stringResource(R.string.textListOfFriends),
                onSettingsClick = onSettingsClick
            )
            IconButton(
                onClick = {
                    onBackClick
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ChevronLeft,
                    contentDescription = stringResource(R.string.textAddFriend),
                    tint = AppColors.Text
                )
            }
        }

        // Блок ввода кода друга
        Row(
            modifier = Modifier
                .background(AppColors.FeedInBackground)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 350.dp)
                    .padding(horizontal = 24.dp)
                    .shadow(10.dp, shape = RoundedCornerShape(25.dp))
                    .clip(RoundedCornerShape(25.dp))
                    .background(AppColors.SkyBlue)
                    .padding(horizontal = 24.dp, vertical = 40.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = stringResource(R.string.textAddFriend),
                    color = AppColors.Text,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.CenterStart
                ) {
                    TextField(
                        value = friendCode.value,
                        onValueChange = { friendCode.value = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                text = stringResource(R.string.textInsertFriendshipCode),
                                color = AppColors.GreyText
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        val clipEntry = clipboard.getClipEntry() ?: return@launch
                                        val pastedText = clipEntry.clipData
                                            .takeIf { it.itemCount > 0 }
                                            ?.getItemAt(0)
                                            ?.coerceToText(context)
                                            ?.toString()
                                        if (!pastedText.isNullOrEmpty()) {
                                            friendCode.value = pastedText
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ContentPaste,
                                    contentDescription = stringResource(R.string.textInsertFriendshipCode),
                                    tint = AppColors.Text
                                )
                            }
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedTextColor = AppColors.Text,
                            unfocusedTextColor = AppColors.Text
                        ),
                        singleLine = true
                    )
                }
                Text(
                    text = stringResource(R.string.textGeneratedFriendshipCode),
                    color = AppColors.Text,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.CenterStart
                ) {
                    TextField(
                        value = friendCodeState.orEmpty(),
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                text = stringResource(R.string.textGeneratedFriendshipCode),
                                color = AppColors.GreyText
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        clipboard.setClipEntry(
                                            ClipData.newPlainText(
                                                "friendCode",
                                                friendCodeState.orEmpty()
                                            ).toClipEntry()
                                        )
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CopyAll,
                                    contentDescription = stringResource(R.string.textGeneratedFriendshipCode),
                                    tint = AppColors.Text
                                )
                            }
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedTextColor = AppColors.Text,
                            unfocusedTextColor = AppColors.Text
                        ),
                        singleLine = true
                    )
                }
                //кнопка оправить
                Box() {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(),
                        contentAlignment = Alignment.BottomStart

                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentAlignment = Alignment.BottomEnd

                        ) {
                            IconButton(
                                onClick = {
                                    friendsViewModel.sendRequest(friendCode.value)

                                },
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(40.dp)
                                    .background(
                                        color = AppColors.Lavender,
                                        shape = CircleShape
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ArrowOutward,
                                    contentDescription = stringResource(R.string.textAddFriend),
                                    tint = AppColors.Text
                                )
                            }
                        }
                    }

                }
                if (friendsState.isSending) {
                    Text("Отправка заявки...")
                }

                friendsState.message?.let { message ->
                    Text(
                        text = message,
                        color = AppColors.Text
                    )
                }

                friendsState.error?.let { error ->
                    Text(
                        text = error,
                        color = Color.Red
                    )
                }

                //перенести в уведомления
                /*
                Text(
                    text = "Входящие заявки",
                    color = AppColors.Text,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                if (friendsState.incomingRequests.isEmpty()) {
                    Text(
                        text = "Пока нет новых заявок",
                        color = AppColors.GreyText
                    )
                } else {
                    friendsState.incomingRequests.forEach { request ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = request.username,
                                color = AppColors.Text,
                                modifier = Modifier.weight(1f)
                            )

                            Button(
                                onClick = {
                                    friendsViewModel.acceptRequest(request.id)
                                }
                            ) {
                                Text("Принять")
                            }

                            IconButton(
                                onClick = {
                                    friendsViewModel.rejectRequest(request.id)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.PersonAdd,
                                    contentDescription = "Отклонить заявку"
                                )
                            }
                        }
                    }


                }*/
            }
        }
    }
}

