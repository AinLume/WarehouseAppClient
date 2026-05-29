package com.example.warehousecontrol.presentation.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.data.auth.AuthManager
import com.example.warehousecontrol.data.preferences.ThemeManager
import com.example.warehousecontrol.data.preferences.ThemeMode
import com.example.warehousecontrol.domain.model.User
import com.example.warehousecontrol.domain.usecase.auth.GetCurrentUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProfileUiState {
    data object Loading : ProfileUiState()
    data class Success(val user: User) : ProfileUiState()
    data class Error(val message: String) : ProfileUiState()
}

class ProfileViewModel(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val authManager: AuthManager,
    private val themeManager: ThemeManager
) : ViewModel() {

    private val _state = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    val currentThemeMode: ThemeMode
        get() = themeManager.getThemeMode()

    init {
        loadUser()
    }

    fun loadUser() {
        viewModelScope.launch {
            _state.value = ProfileUiState.Loading
            try {
                val user = getCurrentUserUseCase()
                _state.value = ProfileUiState.Success(user)
            } catch (e: Exception) {
                _state.value = ProfileUiState.Error(e.message ?: "Ошибка загрузки данных")
            }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        themeManager.setThemeMode(mode)
    }

    suspend fun logout() {
        authManager.logout()
    }
}
