package com.example.warehousecontrol.data.auth

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthManager(private val tokenManager: TokenManager) {

    val isAuthenticated: Flow<Boolean> = tokenManager.accessToken.map { it != null }

    suspend fun logout() {
        tokenManager.clearTokens()
    }
}
