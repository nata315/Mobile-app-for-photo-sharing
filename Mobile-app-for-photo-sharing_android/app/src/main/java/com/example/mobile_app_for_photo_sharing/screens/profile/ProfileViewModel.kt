package com.example.mobile_app_for_photo_sharing.screens.profile

import android.content.Context
import android.net.Uri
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
    val avatarUrl: String? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)

class ProfileViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    // Загрузка профиля
    fun loadProfile() {

        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {

                val profile = repository.getProfile()
                val email = repository.getCurrentEmail()

                val avatarUrl = profile?.avatarPath
                    ?.let { repository.getAvatarUrl(it) }

                _uiState.update {
                    it.copy(
                        profile = profile,
                        email = email,
                        avatarUrl = avatarUrl,
                        isLoading = false,
                        error = null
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


    // Сохранение имени и фотографии
    fun saveProfile(
        username: String,
        avatarUri: Uri?,
        context: Context,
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

                // Сначала загружаем фотографию
                val avatarPath = avatarUri?.let {
                    repository.uploadAvatar(context, it)
                }

                // Обновляем имя
                repository.updateProfile(username.trim())

                // Сохраняем путь фотографии
                if (avatarPath != null) {
                    repository.updateAvatarPath(avatarPath)
                }

                // Получаем обновлённый профиль
                val updatedProfile = repository.getProfile()

                val avatarUrl = updatedProfile?.avatarPath
                    ?.let { repository.getAvatarUrl(it) }

                _uiState.update {
                    it.copy(
                        profile = updatedProfile,
                        avatarUrl = avatarUrl,
                        isLoading = false,
                        error = null
                    )
                }

                onSuccess()

            } catch (e: Exception) {

                android.util.Log.e(
                    "AVATAR_UPLOAD",
                    "Ошибка сохранения профиля",
                    e
                )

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