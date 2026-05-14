package com.example.warehousecontrol.domain.usecase.warehouse

import com.example.warehousecontrol.domain.repository.WarehouseRepository

class GetWarehouseProductsUseCase(private val repository: WarehouseRepository) {
    suspend operator fun invoke(id: Int) = repository.getWarehouseProducts(id)
}