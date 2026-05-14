package com.example.warehousecontrol.domain.model

data class Warehouse(
    val warehouseId: Int,
    val title: String?,
    val address: String,
    val capacity: Int?,
    val width: Long,
    val length: Long,
    val height: Long
)

data class WarehouseCategoryGroup(
    val categoryId: Int,
    val categoryTitle: String,
    val products: List<WarehouseProductDetail>
)

data class WarehouseProductDetail(
    val warehouseProductId: Long,
    val quantity: Int,
    val product: Product
)