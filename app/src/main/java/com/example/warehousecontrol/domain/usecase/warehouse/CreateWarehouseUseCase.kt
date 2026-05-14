package com.example.warehousecontrol.domain.usecase.warehouse

import com.example.warehousecontrol.domain.repository.WarehouseRepository

class CreateWarehouseUseCase(private val repository: WarehouseRepository) {
    suspend operator fun invoke(
        title: String?,
        address: String,
        capacity: Int?,
        width: Long,
        length: Long,
        height: Long
    ) = repository.createWarehouse(title, address, capacity, width, length, height)
}