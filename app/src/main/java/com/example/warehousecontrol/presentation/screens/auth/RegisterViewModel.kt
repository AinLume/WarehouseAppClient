package com.example.warehousecontrol.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.data.auth.TokenManager
import com.example.warehousecontrol.domain.usecase.auth.RegisterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RegisterUiState {
    data object Idle : RegisterUiState()
    data object Loading : RegisterUiState()
    data object Success : RegisterUiState()
    data class Error(val message: String) : RegisterUiState()
}

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _state = MutableStateFlow<RegisterUiState>(RegisterUiState.Idle)
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun register(username: String, email: String, password: String, confirmPassword: String) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            _state.value = RegisterUiState.Error("Заполните все поля")
            return
        }

        if (password != confirmPassword) {
            _state.value = RegisterUiState.Error("Пароли не совпадают")
            return
        }

        if (password.length < 6) {
            _state.value = RegisterUiState.Error("Пароль должен быть не менее 6 символов")
            return
        }

        viewModelScope.launch {
            _state.value = RegisterUiState.Loading
            try {
                val authToken = registerUseCase(username, email, password)
                tokenManager.saveTokens(authToken.accessToken, authToken.refreshToken)
                _state.value = RegisterUiState.Success
            } catch (e: Exception) {
                _state.value = RegisterUiState.Error(e.message ?: "Ошибка регистрации")
            }
        }
    }

    fun resetState() {
        _state.value = RegisterUiState.Idle
    }
}
