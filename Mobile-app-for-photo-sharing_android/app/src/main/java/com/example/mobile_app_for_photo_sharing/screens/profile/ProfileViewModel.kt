
package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile_app_for_photo_sharing.data.remote.UserProfile
import com.example.mobile_app_for_photo_sharing.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileUiState(
    val profile: UserProfile? = null,
    val email: String = "",
    val isLoading: Boolean = true,
    val error: String? = null
)

class ProfileViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val profile = repository.getProfile()
                val email = repository.getCurrentEmail()

                _uiState.update {
                    it.copy(
                        profile = profile,
                        email = email,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Ошибка загрузки профиля"
                    )
                }
            }
        }
    }

    fun saveProfile(
        username: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            if (username.isBlank()) {
                _uiState.update {
                    it.copy(error = "Имя не может быть пустым")
                }
                return@launch
            }

            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                repository.updateProfile(username.trim())

                val updatedProfile = repository.getProfile()

                _uiState.update {
                    it.copy(
                        profile = updatedProfile,
                        isLoading = false,
                        error = null
                    )
                }

                onSuccess()

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Ошибка сохранения профиля"
                    )
                }
            }
        }
    }
}
