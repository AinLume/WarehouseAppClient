package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.CategoryResponseDto
import com.example.warehousecontrol.data.dto.CreateCategoryRequestDto
import retrofit2.http.*

interface CategoryApi {
    @GET("api/v1/categories")
    suspend fun getCategories(): List<CategoryResponseDto>

    @POST("api/v1/categories")
    suspend fun createCategory(@Body body: CreateCategoryRequestDto): CategoryResponseDto

    @DELETE("api/v1/categories/{id}")
    suspend fun deleteCategory(@Path("id") id: Int)
}