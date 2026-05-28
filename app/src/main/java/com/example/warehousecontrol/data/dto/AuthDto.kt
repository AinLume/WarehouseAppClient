package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val username: String,
    val password: String
)

@Serializable
data class RegisterRequestDto(
    val username: String,
    val email: String,
    val password: String,
    val role: UserRoleDto? = null
)

@Serializable
enum class UserRoleDto {
    OWNER, MANAGER, WORKER
}

@Serializable
data class RefreshTokenRequestDto(
    val refreshToken: String
)

@Serializable
data class AuthResponseDto(
    val accessToken: String,
    val refreshToken: String,
    val user: UserDto
)

@Serializable
data class UserDto(
    val id: Int,
    val username: String,
    val email: String,
    val role: UserRoleDto
)
