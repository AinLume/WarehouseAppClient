package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CategoryResponseDto(
    val categoryId: Int,
    val title: String
)

@Serializable
data class CreateCategoryRequestDto(
    val title: String
)