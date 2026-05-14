package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.ProductDto
import com.example.warehousecontrol.domain.model.Product

fun ProductDto.toDomain() = Product(
    productId = productId,
    categoryId = categoryId,
    categoryTitle = categoryTitle,
    title = title,
    description = description,
    width = width,
    length = length,
    height = height
)