package com.example.warehousecontrol.domain.usecase.auth

import com.example.warehousecontrol.domain.model.AuthToken
import com.example.warehousecontrol.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, email: String, password: String): AuthToken =
        repository.register(username, email, password)
}
