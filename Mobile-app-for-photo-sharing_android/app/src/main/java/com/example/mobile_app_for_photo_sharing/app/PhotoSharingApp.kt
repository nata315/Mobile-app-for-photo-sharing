
package com.example.mobile_app_for_photo_sharing.app

import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import com.example.mobile_app_for_photo_sharing.screens.createpost.CreatePostScreen

import kotlinx.coroutines.launch

@Composable
fun PhotoSharingApp() {

    // Репозиторий создается один раз
    val friendRepository = remember {
        InMemoryFriendRepository()
    }

    // Получаем список друзей
    val friends by friendRepository.observeFriends()
        .collectAsState(initial = emptyList())

    // Область запуска корутин
    val coroutineScope = rememberCoroutineScope()

    // Текущий раздел приложения
    var currentDestination by rememberSaveable {
        mutableStateOf(AppDestination.FEED)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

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
            when (currentDestination) {

                AppDestination.FEED -> {
                    FeedScreen(
                        onFriendsClick = {
                            currentDestination = AppDestination.FRIENDS
                        },
                        onGalleryClick = {
                            currentDestination = AppDestination.GALLERY
                        },
                        onCreateClick = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onNotifycationsClick = {
                            currentDestination = AppDestination.NOTIFICATIONS
                        },
                        onProfileClick = {
                            currentDestination = AppDestination.PROFILE
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.FRIENDS -> {
                    FriendsScreen(
                        friends = friends,
                        onAddFriendClick = {
                            // Позже откроем форму добавления друга
                        },
                        onSendToFriend = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onRemoveFriend = { friend ->
                            coroutineScope.launch {
                                friendRepository.removeFriend(friend)
                            }
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.GALLERY -> {
                    FeedScreen(
                        onFriendsClick = {
                            currentDestination = AppDestination.FRIENDS
                        },
                        onGalleryClick = {
                            currentDestination = AppDestination.GALLERY
                        },
                        onCreateClick = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onNotifycationsClick = {
                            currentDestination = AppDestination.NOTIFICATIONS
                        },
                        onProfileClick = {
                            currentDestination = AppDestination.PROFILE
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.CREATE_POST -> {
                    CreatePostScreen(
                        onFriendsClick = {
                            currentDestination = AppDestination.FRIENDS
                        },
                        onGalleryClick = {
                            currentDestination = AppDestination.GALLERY
                        },
                        onCreateClick = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onNotifycationsClick = {
                            currentDestination = AppDestination.NOTIFICATIONS
                        },
                        onProfileClick = {
                            currentDestination = AppDestination.PROFILE
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.NOTIFICATIONS -> {
                    NotificationsScreen(
                        onFriendsClick = {
                            currentDestination = AppDestination.FRIENDS
                        },
                        onGalleryClick = {
                            currentDestination = AppDestination.GALLERY
                        },
                        onCreateClick = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onNotifycationsClick = {
                            currentDestination = AppDestination.NOTIFICATIONS
                        },
                        onProfileClick = {
                            currentDestination = AppDestination.PROFILE
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.PROFILE -> {
                    ProfileScreen(
                        onFriendsClick = {
                            currentDestination = AppDestination.FRIENDS
                        },
                        onGalleryClick = {
                            currentDestination = AppDestination.GALLERY
                        },
                        onCreateClick = {
                            currentDestination = AppDestination.CREATE_POST
                        },
                        onNotifycationsClick = {
                            currentDestination = AppDestination.NOTIFICATIONS
                        },
                        onProfileClick = {
                            currentDestination = AppDestination.PROFILE
                        },
                        onSettingsClick = {
                            currentDestination = AppDestination.SETTINGS
                        }
                    )
                }

                AppDestination.SETTINGS -> {
                    PlaceholderScreen(stringResource(R.string.textSettings))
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
