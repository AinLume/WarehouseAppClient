package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.domain.model.WarehouseCategoryGroup

interface WarehouseRepository {
    suspend fun getWarehouses(): List<Warehouse>
    suspend fun getWarehouseById(id: Int): Warehouse
    suspend fun createWarehouse(
        title: String?,
        address: String,
        capacity: Int?,
        width: Long,
        length: Long,
        height: Long
    ): Warehouse
    suspend fun updateWarehouse(
        id: Int,
        title: String?,
        address: String?,
        capacity: Int?,
        width: Long?,
        length: Long?,
        height: Long?
    ): Warehouse
    suspend fun deleteWarehouse(id: Int)
    suspend fun getWarehouseProducts(id: Int): List<WarehouseCategoryGroup>
}