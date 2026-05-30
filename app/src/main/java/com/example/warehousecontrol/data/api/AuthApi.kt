package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.AuthResponseDto
import com.example.warehousecontrol.data.dto.LoginRequestDto
import com.example.warehousecontrol.data.dto.RefreshTokenRequestDto
import com.example.warehousecontrol.data.dto.RegisterRequestDto
import com.example.warehousecontrol.data.dto.UserDto
import retrofit2.http.*

interface AuthApi {

    @POST("api/v1/auth/register")
    suspend fun register(@Body body: RegisterRequestDto): AuthResponseDto

    @POST("api/v1/auth/login")
    suspend fun login(@Body body: LoginRequestDto): AuthResponseDto

    @POST("api/v1/auth/refresh")
    suspend fun refresh(@Body body: RefreshTokenRequestDto): AuthResponseDto

    @GET("api/v1/auth/me")
    suspend fun getCurrentUser(@Header("Authorization") authorization: String): UserDto
}
