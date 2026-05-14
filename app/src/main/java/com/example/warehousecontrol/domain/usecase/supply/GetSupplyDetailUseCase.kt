package com.example.warehousecontrol.domain.usecase.supply

import com.example.warehousecontrol.domain.repository.SupplyRepository

class GetSupplyDetailUseCase(private val repository: SupplyRepository) {
    suspend operator fun invoke(id: Long) = repository.getSupplyDetail(id)
}