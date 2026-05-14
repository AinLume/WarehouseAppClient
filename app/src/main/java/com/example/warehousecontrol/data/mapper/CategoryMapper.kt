package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.CategoryResponseDto
import com.example.warehousecontrol.domain.model.Category

fun CategoryResponseDto.toDomain() = Category(
    categoryId = categoryId,
    title = title
)