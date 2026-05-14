package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WarehouseResponseDto(
    val warehouseId: Int,
    val title: String? = null,
    val address: String,
    val capacity: Int? = null,
    val width: Long,
    val length: Long,
    val height: Long
)

@Serializable
data class WarehouseCategoryGroupDto(
    val categoryId: Int,
    val categoryTitle: String,
    val products: List<WarehouseProductDetailDto>
)

@Serializable
data class WarehouseProductDetailDto(
    val warehouseProductId: Long,
    val quantity: Int,
    val product: ProductDto
)

@Serializable
data class CreateWarehouseRequestDto(
    val title: String? = null,
    val address: String,
    val capacity: Int? = null,
    val width: Long,
    val length: Long,
    val height: Long
)

@Serializable
data class UpdateWarehouseRequestDto(
    val title: String? = null,
    val address: String? = null,
    val capacity: Int? = null,
    val width: Long? = null,
    val length: Long? = null,
    val height: Long? = null
)