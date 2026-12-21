package com.example.mobile_app_for_photo_sharing.screens.friends

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile_app_for_photo_sharing.data.model.Friend
import com.example.mobile_app_for_photo_sharing.data.model.FriendRequest
import com.example.mobile_app_for_photo_sharing.data.repository.SupabaseFriendRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FriendsUiState(
    val friends: List<Friend> = emptyList(),
    val incomingRequests: List<FriendRequest> = emptyList(),
    val isLoading: Boolean = false,
    val isSending: Boolean = false,
    val error: String? = null,
    val message: String? = null
)

class FriendsViewModel(
    private val repository: SupabaseFriendRepository =
        SupabaseFriendRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(FriendsUiState())
    val uiState = _uiState.asStateFlow()

    fun loadData() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val friends = repository.getFriends()
                val requests = repository.getIncomingRequests()

                _uiState.update {
                    it.copy(
                        friends = friends,
                        incomingRequests = requests,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Не удалось загрузить друзей"
                    )
                }
            }
        }
    }

    fun sendRequest(code: String) {
        if (code.isBlank()) {
            _uiState.update {
                it.copy(error = "Введите код дружбы")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isSending = true, error = null, message = null)
            }

            try {
                repository.sendFriendRequest(code)

                _uiState.update {
                    it.copy(
                        isSending = false,
                        message = "Заявка успешно отправлена"
                    )
                }

                loadData()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isSending = false,
                        error = e.message ?: "Не удалось отправить заявку"
                    )
                }
            }
        }
    }

    fun acceptRequest(requestId: String) {
        viewModelScope.launch {
            try {
                repository.acceptRequest(requestId)
                _uiState.update {
                    it.copy(message = "Заявка принята", error = null)
                }
                loadData()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(error = e.message ?: "Не удалось принять заявку")
                }
            }
        }
    }

    fun rejectRequest(requestId: String) {
        viewModelScope.launch {
            try {
                repository.rejectRequest(requestId)
                _uiState.update {
                    it.copy(message = "Заявка отклонена", error = null)
                }
                loadData()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(error = e.message ?: "Не удалось отклонить заявку")
                }
            }
        }
    }

    fun removeFriend(friend: Friend) {
        viewModelScope.launch {
            try {
                repository.removeFriend(friend.id)
                loadData()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(error = e.message ?: "Не удалось удалить друга")
                }
            }
        }
    }
}