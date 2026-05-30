package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.AuthToken
import com.example.warehousecontrol.domain.model.User

interface AuthRepository {
    suspend fun login(username: String, password: String): AuthToken
    suspend fun register(username: String, email: String, password: String): AuthToken
    suspend fun refreshToken(refreshToken: String): AuthToken
    suspend fun getCurrentUser(): User
}
