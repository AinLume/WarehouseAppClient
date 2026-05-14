package com.example.warehousecontrol.domain.usecase.warehouse

import com.example.warehousecontrol.domain.repository.WarehouseRepository

class GetWarehouseDetailUseCase(private val repository: WarehouseRepository) {
    suspend operator fun invoke(id: Int) = repository.getWarehouseById(id)
}