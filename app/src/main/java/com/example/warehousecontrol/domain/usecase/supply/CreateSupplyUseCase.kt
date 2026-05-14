package com.example.warehousecontrol.domain.usecase.supply

import com.example.warehousecontrol.domain.model.Supply
import com.example.warehousecontrol.domain.repository.SupplyRepository

class CreateSupplyUseCase(private val repository: SupplyRepository) {
    suspend operator fun invoke(supplierId: Int, warehouseId: Int): Supply =
        repository.createSupply(supplierId, warehouseId)
}