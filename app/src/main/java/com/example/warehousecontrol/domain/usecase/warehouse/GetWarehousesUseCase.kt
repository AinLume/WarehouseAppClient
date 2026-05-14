package com.example.warehousecontrol.domain.usecase.warehouse

import com.example.warehousecontrol.domain.repository.WarehouseRepository

class GetWarehousesUseCase(private val repository: WarehouseRepository) {
    suspend operator fun invoke() = repository.getWarehouses()
}