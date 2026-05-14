package com.example.warehousecontrol.domain.usecase.supplier

import com.example.warehousecontrol.domain.repository.SupplierRepository

class CreateSupplierUseCase(private val repository: SupplierRepository) {
    suspend operator fun invoke(
        name: String,
        phone: String,
        email: String?,
        address: String?
    ) = repository.createSupplier(name, phone, email, address)
}
