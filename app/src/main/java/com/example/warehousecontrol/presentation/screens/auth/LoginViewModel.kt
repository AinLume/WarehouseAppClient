package com.example.warehousecontrol.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.data.auth.TokenManager
import com.example.warehousecontrol.domain.usecase.auth.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class LoginUiState {
    data object Idle : LoginUiState()
    data object Loading : LoginUiState()
    data object Success : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _state = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _state.value = LoginUiState.Error("Заполните все поля")
            return
        }

        viewModelScope.launch {
            _state.value = LoginUiState.Loading
            try {
                val authToken = loginUseCase(username, password)
                tokenManager.saveTokens(authToken.accessToken, authToken.refreshToken)
                _state.value = LoginUiState.Success
            } catch (e: Exception) {
                _state.value = LoginUiState.Error(e.message ?: "Ошибка входа")
            }
        }
    }

    fun resetState() {
        _state.value = LoginUiState.Idle
    }
}
