package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.AuthResponseDto
import com.example.warehousecontrol.data.dto.UserDto
import com.example.warehousecontrol.data.dto.UserRoleDto
import com.example.warehousecontrol.domain.model.AuthToken
import com.example.warehousecontrol.domain.model.User
import com.example.warehousecontrol.domain.model.UserRole

fun UserRoleDto.toDomain() = when (this) {
    UserRoleDto.OWNER -> UserRole.OWNER
    UserRoleDto.MANAGER -> UserRole.MANAGER
    UserRoleDto.WORKER -> UserRole.WORKER
}

fun UserDto.toDomain() = User(
    id = id,
    username = username,
    email = email,
    role = role.toDomain()
)

fun AuthResponseDto.toDomain() = AuthToken(
    accessToken = accessToken,
    refreshToken = refreshToken,
    user = user.toDomain()
)
