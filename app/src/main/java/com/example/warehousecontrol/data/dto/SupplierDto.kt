package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SupplierResponseDto(
    val supplierId: Int,
    val name: String,
    val phone: String,
    val email: String? = null,
    val address: String? = null
)

@Serializable
data class CreateSupplierRequestDto(
    val name: String,
    val phone: String,
    val email: String? = null,
    val address: String? = null
)