package com.example.warehousecontrol.domain.usecase.supplier

import com.example.warehousecontrol.domain.repository.SupplierRepository

class DeleteSupplierUseCase(private val repository: SupplierRepository) {
    suspend operator fun invoke(id: Int) = repository.deleteSupplier(id)
}