package com.example.warehousecontrol.domain.usecase.auth

import com.example.warehousecontrol.domain.model.AuthToken
import com.example.warehousecontrol.domain.repository.AuthRepository

class RefreshTokenUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(refreshToken: String): AuthToken =
        repository.refreshToken(refreshToken)
}
