package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val productId: Long,
    val categoryId: Int,
    val categoryTitle: String? = null,
    val title: String,
    val description: String? = null,
    val width: Int,
    val length: Int,
    val height: Int
)

@Serializable
data class CreateProductRequestDto(
    val categoryId: Int,
    val title: String,
    val description: String? = null,
    val width: Int,
    val length: Int,
    val height: Int
)