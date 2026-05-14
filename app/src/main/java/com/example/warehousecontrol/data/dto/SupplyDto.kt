package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SupplyResponseDto(
    val supplyId: Long,
    val supplierId: Int,
    val supplierName: String,
    val warehouseId: Int,
    val warehouseTitle: String?,
    val status: String,
    val totalPrice: Long,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class SupplyDetailResponseDto(
    val supplyId: Long,
    val supplierId: Int,
    val supplierName: String,
    val warehouseId: Int,
    val warehouseTitle: String?,
    val status: String,
    val totalPrice: Long,
    val createdAt: String,
    val updatedAt: String,
    val products: List<SupplyProductDetailDto>
)

@Serializable
data class SupplyProductDetailDto(
    val supplyProductId: Long,
    val quantity: Int,
    val unitPrice: Long,
    val product: ProductDto
)

@Serializable
data class CreateSupplyRequestDto(
    val supplierId: Int,
    val warehouseId: Int
)

@Serializable
data class UpdateSupplyStatusRequestDto(
    val status: String
)

@Serializable
data class AddSupplyProductRequestDto(
    val productId: Long,
    val quantity: Int,
    val unitPrice: Long
)

@Serializable
data class SupplyProductDto(
    val supplyId: Long,
    val productId: Long,
    val quantity: Int,
    val unitPrice: Long,
    val totalPrice: Long
)