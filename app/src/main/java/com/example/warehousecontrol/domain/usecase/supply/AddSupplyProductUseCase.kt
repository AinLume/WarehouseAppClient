package com.example.warehousecontrol.domain.usecase.supply

import com.example.warehousecontrol.domain.model.SupplyProduct
import com.example.warehousecontrol.domain.repository.SupplyRepository

class AddSupplyProductUseCase(private val repository: SupplyRepository) {
    suspend operator fun invoke(
        supplyId: Long,
        productId: Long,
        quantity: Int,
        unitPrice: Long
    ): SupplyProduct = repository.addSupplyProduct(supplyId, productId, quantity, unitPrice)
}