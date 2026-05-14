package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.SupplyDetailResponseDto
import com.example.warehousecontrol.data.dto.SupplyProductDetailDto
import com.example.warehousecontrol.data.dto.SupplyProductDto
import com.example.warehousecontrol.data.dto.SupplyResponseDto
import com.example.warehousecontrol.domain.model.Supply
import com.example.warehousecontrol.domain.model.SupplyDetail
import com.example.warehousecontrol.domain.model.SupplyProduct
import com.example.warehousecontrol.domain.model.SupplyProductDetail
import com.example.warehousecontrol.domain.model.SupplyStatus

fun SupplyResponseDto.toDomain() = Supply(
    supplyId = supplyId,
    supplierId = supplierId,
    supplierName = supplierName,
    warehouseId = warehouseId,
    warehouseTitle = warehouseTitle,
    status = SupplyStatus.valueOf(status),
    totalPrice = totalPrice,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun SupplyDetailResponseDto.toDomain() = SupplyDetail(
    supplyId = supplyId,
    supplierId = supplierId,
    supplierName = supplierName,
    warehouseId = warehouseId,
    warehouseTitle = warehouseTitle,
    status = SupplyStatus.valueOf(status),
    totalPrice = totalPrice,
    createdAt = createdAt,
    updatedAt = updatedAt,
    products = products.map { it.toDomain() }
)

fun SupplyProductDetailDto.toDomain() = SupplyProductDetail(
    supplyProductId = supplyProductId,
    quantity = quantity,
    unitPrice = unitPrice,
    product = product.toDomain()
)

fun SupplyProductDto.toDomain() = SupplyProduct(
    supplyId = supplyId,
    productId = productId,
    quantity = quantity,
    unitPrice = unitPrice,
    totalPrice = totalPrice
)