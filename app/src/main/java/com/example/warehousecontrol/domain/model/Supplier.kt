package com.example.warehousecontrol.domain.model

data class Supplier(
    val supplierId: Int,
    val name: String,
    val phone: String,
    val email: String?,
    val address: String?
)