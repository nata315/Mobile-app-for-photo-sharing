package com.example.mobile_app_for_photo_sharing.screens.notifications

import androidx.compose.foundation.background
import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.PersonAddDisabled
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.components.EmptyState
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.screens.friends.FriendsViewModel
import com.example.mobile_app_for_photo_sharing.screens.profile.ProfileViewModel
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.heightIn
import com.example.mobile_app_for_photo_sharing.components.UserAvatar

@Composable
fun NotificationsScreen(
    onFriendsClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCreateClick: () -> Unit,
    onNotifycationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground)
    ) {
        TopIcon(
            message = stringResource(R.string.textNotifications),
            onSettingsClick = onSettingsClick
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ){


        if (friendsState.incomingRequests.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .heightIn(min = 64.dp)
                        .background(
                            color = AppColors.FeedInBackground,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Пока нет новых заявок",
                        color = AppColors.GreyText
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .heightIn(min = 64.dp)
                        .background(
                            color = AppColors.FeedInBackground,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp),

                ) {
                    friendsState.incomingRequests.forEach { request ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 64.dp)
                                .background(
                                    color = AppColors.FeedBackground,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            UserAvatar(
                                name = request.username,
                                avatarUrl = request.avatarUrl,
                                size = 44.dp
                            )
                            Text(
                                text = request.username,
                                color = AppColors.Text,
                                modifier = Modifier.weight(1f).padding(start = 12.dp)
                            )

                            IconButton(
                                onClick = {
                                    friendsViewModel.acceptRequest(request.id)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.PersonAdd,
                                    contentDescription = "Принять заявку"
                                )
                            }

                            IconButton(
                                onClick = {
                                    friendsViewModel.rejectRequest(request.id)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = "Отклонить заявку"
                                )
                            }
                        }
                    }
                }
            }
        }
        }
    }
}