package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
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
    onSettingsClick: () -> Unit,
    onEditProfileClick:()->Unit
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
        modifier = Modifier.fillMaxSize().background(AppColors.FeedBackground)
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

        ) {


            if (state.isLoading) {
                CircularProgressIndicator()
            }else if (state.profile != null) {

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
                        friendsCount = state.profile!!.friendsCount,
                        publicationsCount = state.profile!!.publicationCount,
                        avatarUrl = state.avatarUrl,

                        onEditProfileClick = {
                            isEditing = true
                        }
                    )
                }
            }
            state.error?.let { error ->

                Text(
                    text = error,
                    color = androidx.compose.ui.graphics.Color.Red
                )
            }

        }
    }


}