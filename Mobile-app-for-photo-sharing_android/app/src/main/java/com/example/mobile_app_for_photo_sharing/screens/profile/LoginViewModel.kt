
package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile_app_for_photo_sharing.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AuthDestination {
    HOME,
    COMPLETE_PROFILE
}

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isRegistration: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val destination: AuthDestination? = null
)

class LoginViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun updateEmail(value: String) {
        _uiState.update {
            it.copy(email = value, error = null)
        }
    }

    fun updatePassword(value: String) {
        _uiState.update {
            it.copy(password = value, error = null)
        }
    }

    fun toggleMode() {
        _uiState.update {
            it.copy(
                isRegistration = !it.isRegistration,
                error = null
            )
        }
    }

    fun login() {
        authenticate(isRegistration = false)
    }

    fun register() {
        authenticate(isRegistration = true)
    }

    private fun authenticate(isRegistration: Boolean) {
        val state = _uiState.value

        val email = state.email.trim()
        val password = state.password

        if (email.isBlank() || !email.contains("@")) {
            _uiState.update {
                it.copy(error = "Введите корректный Email")
            }
            return
        }

        if (password.length < 8) {
            _uiState.update {
                it.copy(error = "Пароль должен содержать не менее 8 символов")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    destination = null
                )
            }

            try {
                if (isRegistration) {
                    repository.register(email, password)
                } else {
                    repository.login(email, password)
                }

                val profileExists = repository.checkProfileExists()

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        destination = if (profileExists) {
                            AuthDestination.HOME
                        } else {
                            AuthDestination.COMPLETE_PROFILE
                        }
                    )
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Ошибка авторизации"
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update {
            it.copy(error = null)
        }
    }
}
