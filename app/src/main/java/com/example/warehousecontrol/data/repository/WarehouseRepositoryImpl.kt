package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.WarehouseApi
import com.example.warehousecontrol.data.dto.CreateWarehouseRequestDto
import com.example.warehousecontrol.data.dto.UpdateWarehouseRequestDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.WarehouseRepository

class WarehouseRepositoryImpl(
    private val api: WarehouseApi
) : WarehouseRepository {

    override suspend fun getWarehouses() =
        api.getWarehouses().map { it.toDomain() }

    override suspend fun getWarehouseById(id: Int) =
        api.getWarehouseById(id).toDomain()

    override suspend fun createWarehouse(
        title: String?, address: String, capacity: Int?,
        width: Long, length: Long, height: Long
    ) = api.createWarehouse(
        CreateWarehouseRequestDto(title, address, capacity, width, length, height)
    ).toDomain()

    override suspend fun updateWarehouse(
        id: Int, title: String?, address: String?, capacity: Int?,
        width: Long?, length: Long?, height: Long?
    ) = api.updateWarehouse(
        id, UpdateWarehouseRequestDto(title, address, capacity, width, length, height)
    ).toDomain()

    override suspend fun deleteWarehouse(id: Int) =
        api.deleteWarehouse(id)

    override suspend fun getWarehouseProducts(id: Int) =
        api.getWarehouseProducts(id).map { it.toDomain() }
}