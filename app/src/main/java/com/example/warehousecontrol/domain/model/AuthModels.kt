package com.example.warehousecontrol.domain.model

data class AuthToken(
    val accessToken: String,
    val refreshToken: String,
    val user: User
)

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val role: UserRole
)

enum class UserRole {
    OWNER, MANAGER, WORKER
}
