package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.WarehouseCategoryGroupDto
import com.example.warehousecontrol.data.dto.WarehouseProductDetailDto
import com.example.warehousecontrol.data.dto.WarehouseResponseDto
import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.domain.model.WarehouseCategoryGroup
import com.example.warehousecontrol.domain.model.WarehouseProductDetail

fun WarehouseResponseDto.toDomain() = Warehouse(
    warehouseId = warehouseId,
    title = title,
    address = address,
    capacity = capacity,
    width = width,
    length = length,
    height = height
)

fun WarehouseCategoryGroupDto.toDomain() = WarehouseCategoryGroup(
    categoryId = categoryId,
    categoryTitle = categoryTitle,
    products = products.map { it.toDomain() }
)

fun WarehouseProductDetailDto.toDomain() = WarehouseProductDetail(
    warehouseProductId = warehouseProductId,
    quantity = quantity,
    product = product.toDomain()
)