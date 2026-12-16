
package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile_app_for_photo_sharing.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import android.util.Log
import com.example.mobile_app_for_photo_sharing.data.remote.SupabaseClientProvider
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.first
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
    val destination: AuthDestination? = null,
    val isCheckingSession: Boolean = true
)

class LoginViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()
    private val supabase = SupabaseClientProvider.client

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
        val state = _uiState.value
        val email = state.email.trim()
        val password = state.password

        if (email.isBlank() || password.isBlank()) {
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                repository.login(email, password)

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
                Log.e("AUTH_LOGIN", "Login failed", e)

                _uiState.update {
                    it.copy(isLoading = false, error = null)
                }

            }
        }
    }

    fun register() {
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
                it.copy(error = "Пароль должен содержать минимум 8 символов")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                repository.register(email, password)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        destination = AuthDestination.COMPLETE_PROFILE
                    )
                }

            } catch (e: Exception) {
                Log.e("AUTH_REGISTER", "Registration failed", e)

                _uiState.update {
                    it.copy(isLoading = false, error = null)
                }
            }
        }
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
                Log.e("AUTH_ERROR", "Ошибка авторизации", e)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = null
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

    init {
        restoreSession()
    }

    private fun restoreSession() {
        viewModelScope.launch {
            try {
                // Ждём, пока Supabase закончит загружать сохранённую сессию
                repository.waitForSessionInitialization()

                if (repository.isLoggedIn()) {
                    val profileExists = repository.checkProfileExists()

                    _uiState.update {
                        it.copy(
                            isCheckingSession = false,
                            destination = if (profileExists) {
                                AuthDestination.HOME
                            } else {
                                AuthDestination.COMPLETE_PROFILE
                            }
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(isCheckingSession = false)
                    }
                }
            } catch (e: Exception) {
                Log.e("AUTH_RESTORE", "Session restore failed", e)

                _uiState.update {
                    it.copy(
                        isCheckingSession = false,
                        error = e.message
                    )
                }
            }
        }
    }
    fun logout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.logout()

                _uiState.update {
                    LoginUiState(isCheckingSession = false)
                }

                onSuccess()
            } catch (e: Exception) {
                Log.e("AUTH_LOGOUT", "Logout failed", e)

                _uiState.update {
                    it.copy(error = "Не удалось выйти из аккаунта")
                }
            }
        }
    }
}
