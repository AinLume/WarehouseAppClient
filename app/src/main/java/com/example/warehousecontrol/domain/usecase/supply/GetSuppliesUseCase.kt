package com.example.warehousecontrol.domain.usecase.supply

import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.domain.repository.SupplyRepository

class GetSuppliesUseCase(private val repository: SupplyRepository) {
    suspend operator fun invoke(
        warehouseId: Int? = null,
        status: SupplyStatus? = null
    ) = repository.getSupplies(warehouseId, status)
}