package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.Supplier

interface SupplierRepository {
    suspend fun getSuppliers(): List<Supplier>
    suspend fun createSupplier(
        name: String,
        phone: String,
        email: String?,
        address: String?
    ): Supplier
    suspend fun deleteSupplier(id: Int)
}