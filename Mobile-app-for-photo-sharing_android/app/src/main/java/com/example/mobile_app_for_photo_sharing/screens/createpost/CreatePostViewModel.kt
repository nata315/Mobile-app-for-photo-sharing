
package com.example.mobile_app_for_photo_sharing.screens.createpost

import android.content.Context
import android.net.Uri

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.data.repository.PhotoRepository
import com.example.mobile_app_for_photo_sharing.data.repository.SupabaseFriendRepository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CreatePostUiState(
    val friends: List<Friend> = emptyList(),
    val isLoadingFriends: Boolean = true,
    val isSending: Boolean = false,
    val error: String? = null,
    val message: String? = null
)

class CreatePostViewModel(
    private val friendRepository: SupabaseFriendRepository =
        SupabaseFriendRepository(),

    private val photoRepository: PhotoRepository =
        PhotoRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CreatePostUiState()
    )

    val uiState = _uiState.asStateFlow()

    fun loadFriends() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoadingFriends = true,
                    error = null
                )
            }

            try {
                val friends = friendRepository.getFriends()

                _uiState.update {
                    it.copy(
                        friends = friends,
                        isLoadingFriends = false
                    )
                }

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoadingFriends = false,
                        error = e.message ?: "Не удалось загрузить друзей"
                    )
                }
            }
        }
    }

    fun sendPhoto(
        context: Context,
        uri: Uri,
        receiverIds: List<String>,
        caption: String
    ) {
        if (receiverIds.isEmpty()) {
            _uiState.update {
                it.copy(error = "Выберите получателей")
            }
            return
        }

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isSending = true,
                    error = null,
                    message = null
                )
            }

            try {

                photoRepository.sendPhoto(
                    context = context.applicationContext,
                    uri = uri,
                    receiverIds = receiverIds,
                    caption = caption
                )

                _uiState.update {
                    it.copy(
                        isSending = false,
                        message = "Фотография успешно отправлена"
                    )
                }

            } catch (e: Exception) {

                android.util.Log.e(
                    "PHOTO_SEND",
                    "Ошибка отправки фотографии",
                    e
                )

                _uiState.update {
                    it.copy(
                        isSending = false,
                        error = e.message
                            ?: "Не удалось отправить фотографию"
                    )
                }
            }
        }
    }
}
