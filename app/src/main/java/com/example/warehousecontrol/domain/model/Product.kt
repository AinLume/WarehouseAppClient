package com.example.warehousecontrol.domain.model

data class Product(
    val productId: Long,
    val categoryId: Int,
    val categoryTitle: String?,
    val title: String,
    val description: String?,
    val width: Int,
    val length: Int,
    val height: Int
)