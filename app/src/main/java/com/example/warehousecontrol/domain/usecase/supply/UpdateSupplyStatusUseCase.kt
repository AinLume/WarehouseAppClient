package com.example.warehousecontrol.domain.usecase.supply

import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.domain.repository.SupplyRepository

class UpdateSupplyStatusUseCase(private val repository: SupplyRepository) {
    suspend operator fun invoke(id: Long, status: SupplyStatus) =
        repository.updateSupplyStatus(id, status)
}