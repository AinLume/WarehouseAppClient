package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.AuthApi
import com.example.warehousecontrol.data.dto.LoginRequestDto
import com.example.warehousecontrol.data.dto.RefreshTokenRequestDto
import com.example.warehousecontrol.data.dto.RegisterRequestDto
import com.example.warehousecontrol.data.dto.UserRoleDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(username: String, password: String) =
        api.login(LoginRequestDto(username, password)).toDomain()

    override suspend fun register(username: String, email: String, password: String) =
        api.register(RegisterRequestDto(username, email, password)).toDomain()

    override suspend fun refreshToken(refreshToken: String) =
        api.refresh(RefreshTokenRequestDto(refreshToken)).toDomain()

    override suspend fun getCurrentUser() =
        api.getCurrentUser().toDomain()
}
