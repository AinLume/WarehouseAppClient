package com.example.warehousecontrol.domain.usecase.auth

import com.example.warehousecontrol.domain.model.User
import com.example.warehousecontrol.domain.repository.AuthRepository

class GetCurrentUserUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(): User =
        repository.getCurrentUser()
}
