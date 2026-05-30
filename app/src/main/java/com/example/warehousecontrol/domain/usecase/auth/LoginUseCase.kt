package com.example.warehousecontrol.domain.usecase.auth

import com.example.warehousecontrol.domain.model.AuthToken
import com.example.warehousecontrol.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): AuthToken =
        repository.login(username, password)
}
