package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.SupplierResponseDto
import com.example.warehousecontrol.domain.model.Supplier

fun SupplierResponseDto.toDomain() = Supplier(
    supplierId = supplierId,
    name = name,
    phone = phone,
    email = email,
    address = address
)