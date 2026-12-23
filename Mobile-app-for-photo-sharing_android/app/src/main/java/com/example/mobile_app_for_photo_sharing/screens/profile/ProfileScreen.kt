package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.components.TopIcon
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun ProfileScreen(
    onFriendsClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCreateClick: () -> Unit,
    onNotifycationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onEditProfileClick: () -> Unit
) {
    val profileViewModel: ProfileViewModel = viewModel()
    val state by profileViewModel.uiState.collectAsState()
    val context = LocalContext.current

    var isEditing by rememberSaveable {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        profileViewModel.loadProfile()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.FeedBackground)
    ) {
        TopIcon(
            message = "",
            onSettingsClick = onSettingsClick
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.FeedBackground)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.profile != null -> {
                    if (isEditing) {
                        EditProfile(
                            username = state.profile!!.username,
                            email = state.email,
                            avatarUrl = state.avatarUrl,
                            onSaveClick = { newUsername, avatarUri ->
                                profileViewModel.saveProfile(
                                    username = newUsername,
                                    avatarUri = avatarUri,
                                    context = context
                                ) {
                                    isEditing = false
                                }
                            },
                            onCancelClick = {
                                isEditing = false
                            }
                        )
                    } else {
                        ProfileView(
                            username = state.profile!!.username,
                            email = state.email,
                            avatarUrl = state.avatarUrl,
                            friendsCount = state.profile!!.friendsCount,
                            publicationsCount = state.sentPhotos.size.coerceAtLeast(
                                state.profile!!.publicationCount
                            ),
                            sentPhotos = state.sentPhotos,
                            onEditProfileClick = {
                                isEditing = true
                            },
                            onDeletePhoto = { photo ->
                                profileViewModel.deleteSentPhoto(photo)
                            }
                        )
                    }
                }

                state.error != null -> {
                    Text(
                        text = state.error!!,
                        color = Color.Red,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}
