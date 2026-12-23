package com.example.mobile_app_for_photo_sharing.screens.profile

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile_app_for_photo_sharing.data.model.PhotoItem
import com.example.mobile_app_for_photo_sharing.data.remote.UserProfile
import com.example.mobile_app_for_photo_sharing.data.repository.AuthRepository
import com.example.mobile_app_for_photo_sharing.data.repository.PhotoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileUiState(
    val profile: UserProfile? = null,
    val email: String = "",
    val avatarUrl: String? = null,
    val isLoading: Boolean = true,
    val isDeletingPhoto: Boolean = false,
    val error: String? = null,
    val sentPhotos: List<PhotoItem> = emptyList()
)

class ProfileViewModel(
    private val repository: AuthRepository = AuthRepository(),
    private val photoRepository: PhotoRepository = PhotoRepository()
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
                val avatarUrl = profile?.avatarPath
                    ?.let { repository.getAvatarUrl(it) }

                val sentPhotos = runCatching {
                    photoRepository.getSentPhotos()
                }.getOrElse { e ->
                    android.util.Log.e(
                        "PROFILE_PHOTOS",
                        "Ошибка загрузки отправленных фото",
                        e
                    )
                    emptyList()
                }

                _uiState.update {
                    it.copy(
                        profile = profile,
                        email = email,
                        avatarUrl = avatarUrl,
                        sentPhotos = sentPhotos,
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

    fun deleteSentPhoto(photo: PhotoItem) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isDeletingPhoto = true, error = null)
            }

            try {
                photoRepository.deleteSentPhoto(photo)

                _uiState.update { state ->
                    val updatedPhotos = state.sentPhotos.filterNot {
                        it.messageId == photo.messageId
                    }
                    val updatedProfile = state.profile?.copy(
                        publicationCount = (state.profile.publicationCount - 1).coerceAtLeast(0)
                    )

                    state.copy(
                        profile = updatedProfile,
                        sentPhotos = updatedPhotos,
                        isDeletingPhoto = false
                    )
                }
            } catch (e: Exception) {
                android.util.Log.e(
                    "PROFILE_PHOTOS",
                    "Ошибка удаления фото ${photo.messageId}",
                    e
                )
                _uiState.update {
                    it.copy(
                        isDeletingPhoto = false,
                        error = e.message ?: "Не удалось удалить фотографию"
                    )
                }
            }
        }
    }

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
                val avatarPath = avatarUri?.let {
                    repository.uploadAvatar(context, it)
                }

                repository.updateProfile(username.trim())

                if (avatarPath != null) {
                    repository.updateAvatarPath(avatarPath)
                }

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
