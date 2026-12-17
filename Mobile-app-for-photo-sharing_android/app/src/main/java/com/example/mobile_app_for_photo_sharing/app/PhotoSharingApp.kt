
package com.example.mobile_app_for_photo_sharing.app

import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.example.mobile_app_for_photo_sharing.data.local.InMemoryFriendRepository
import com.example.mobile_app_for_photo_sharing.navigation.AppDestination
import com.example.mobile_app_for_photo_sharing.screens.feed.FeedScreen
import com.example.mobile_app_for_photo_sharing.screens.friends.FriendsScreen
import com.example.mobile_app_for_photo_sharing.screens.notifications.NotificationsScreen
import com.example.mobile_app_for_photo_sharing.screens.profile.ProfileScreen
import com.example.mobile_app_for_photo_sharing.components.AppBottomBar
import com.example.mobile_app_for_photo_sharing.navigation.AppDestination.*
import com.example.mobile_app_for_photo_sharing.screens.createpost.CreatePostScreen
import com.example.mobile_app_for_photo_sharing.screens.profile.EditProfile

import kotlinx.coroutines.launch
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.screens.friends.AddFriendsScreen
import com.example.mobile_app_for_photo_sharing.screens.profile.Login
import com.example.mobile_app_for_photo_sharing.screens.profile.LoginViewModel
import com.example.mobile_app_for_photo_sharing.screens.profile.AuthDestination
import com.example.mobile_app_for_photo_sharing.screens.settings.SettingsScreen


@Composable
fun PhotoSharingApp() {
    val loginViewModel: LoginViewModel = viewModel()
    val loginState by loginViewModel.uiState.collectAsState()

    var isAuthenticated by remember {
        mutableStateOf(false)
    }

    var currentDestination by rememberSaveable {
        mutableStateOf(AppDestination.FEED)
    }

    // Репозиторий друзей
    val friendRepository = remember {
        InMemoryFriendRepository()
    }

    val friends by friendRepository.observeFriends()
        .collectAsState(initial = emptyList())

    val coroutineScope = rememberCoroutineScope()

    // Пока пользователь не авторизован — показываем Login
    if (loginState.isCheckingSession) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    if (!isAuthenticated && loginState.destination != null) {
        LaunchedEffect(loginState.destination) {
            loginState.destination?.let { destination ->
                when (destination) {
                    AuthDestination.HOME -> {
                        currentDestination = AppDestination.PROFILE
                        isAuthenticated = true
                    }

                    AuthDestination.COMPLETE_PROFILE -> {
                        currentDestination = AppDestination.EDITPROFILE
                        isAuthenticated = true
                    }
                }
            }
        }
    }

    if (!isAuthenticated) {
        Login(
            viewModel = loginViewModel,
            onNavigate = { destination ->
                when (destination) {
                    AuthDestination.HOME -> {
                        currentDestination = AppDestination.PROFILE
                        isAuthenticated = true
                    }

                    AuthDestination.COMPLETE_PROFILE -> {
                        currentDestination = AppDestination.EDITPROFILE
                        isAuthenticated = true
                    }
                }
            }
        )
        return
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            AppBottomBar(
                onFriendsClick = {
                    currentDestination = AppDestination.FRIENDS
                },
                onGalleryClick = {
                    currentDestination = AppDestination.GALLERY
                },
                onCreateClick = {
                    currentDestination = AppDestination.CREATE_POST
                },
                onNotificationsClick = {
                    currentDestination = AppDestination.NOTIFICATIONS
                },
                onProfileClick = {
                    currentDestination = AppDestination.PROFILE
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                when (currentDestination) {

                    FEED -> {
                        FeedScreen(
                            onFriendsClick = {
                                currentDestination = FRIENDS
                            },
                            onGalleryClick = {
                                currentDestination = GALLERY
                            },
                            onCreateClick = {
                                currentDestination = CREATE_POST
                            },
                            onNotifycationsClick = {
                                currentDestination = NOTIFICATIONS
                            },
                            onProfileClick = {
                                currentDestination = PROFILE
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            }
                        )
                    }

                    FRIENDS -> {
                        FriendsScreen(
                            friends = friends,
                            onAddFriendClick = {
                                currentDestination = ADD_FRIENDS
                            },
                            onSendToFriend = {
                                currentDestination = CREATE_POST
                            },
                            onRemoveFriend = { friend ->
                                coroutineScope.launch {
                                    friendRepository.removeFriend(friend)
                                }
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            }
                        )
                    }

                    GALLERY -> {
                        FeedScreen(
                            onFriendsClick = {
                                currentDestination = FRIENDS
                            },
                            onGalleryClick = {
                                currentDestination = GALLERY
                            },
                            onCreateClick = {
                                currentDestination = CREATE_POST
                            },
                            onNotifycationsClick = {
                                currentDestination = NOTIFICATIONS
                            },
                            onProfileClick = {
                                currentDestination = PROFILE
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            }
                        )
                    }

                    CREATE_POST -> {
                        CreatePostScreen(
                            onFriendsClick = {
                                currentDestination = FRIENDS
                            },
                            onGalleryClick = {
                                currentDestination = GALLERY
                            },
                            onCreateClick = {
                                currentDestination = CREATE_POST
                            },
                            onNotifycationsClick = {
                                currentDestination = NOTIFICATIONS
                            },
                            onProfileClick = {
                                currentDestination = PROFILE
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            }
                        )
                    }

                    NOTIFICATIONS -> {
                        NotificationsScreen(
                            onFriendsClick = {
                                currentDestination = FRIENDS
                            },
                            onGalleryClick = {
                                currentDestination = GALLERY
                            },
                            onCreateClick = {
                                currentDestination = CREATE_POST
                            },
                            onNotifycationsClick = {
                                currentDestination = NOTIFICATIONS
                            },
                            onProfileClick = {
                                currentDestination = PROFILE
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            }
                        )
                    }

                    PROFILE -> {
                        ProfileScreen(
                            onFriendsClick = {
                                currentDestination = FRIENDS
                            },
                            onGalleryClick = {
                                currentDestination = GALLERY
                            },
                            onCreateClick = {
                                currentDestination = CREATE_POST
                            },
                            onNotifycationsClick = {
                                currentDestination = NOTIFICATIONS
                            },
                            onProfileClick = {
                                currentDestination = PROFILE
                            },
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            },
                            onEditProfileClick = { currentDestination = EDITPROFILE }
                        )
                    }

                    SETTINGS -> {
                        SettingsScreen(
                            onLogoutClick = {
                                loginViewModel.logout {
                                    isAuthenticated = false
                                    currentDestination = FEED
                                }
                            }
                        )
                    }

                    SETTINGS -> {
                        SettingsScreen(
                            onLogoutClick = {
                                loginViewModel.logout {
                                    isAuthenticated = false
                                    currentDestination = FEED
                                }
                            }
                        )
                    }

                    ADD_FRIENDS -> {
                        AddFriendsScreen(
                            onSettingsClick = {
                                currentDestination = SETTINGS
                            },
                            onBackClick = {
                                currentDestination = FRIENDS
                            }
                        )
                    }

                    EDITPROFILE -> TODO()
                }
            }
        }
    }

}

@Composable
private fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = title)
    }
}
