package com.example.warehousecontrol.domain.usecase.supplier

import com.example.warehousecontrol.domain.repository.SupplierRepository

class GetSuppliersUseCase(private val repository: SupplierRepository) {
    suspend operator fun invoke() = repository.getSuppliers()
}