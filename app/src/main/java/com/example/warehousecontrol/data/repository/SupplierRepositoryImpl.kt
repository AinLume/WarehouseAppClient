package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.SupplierApi
import com.example.warehousecontrol.data.dto.CreateSupplierRequestDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.SupplierRepository

class SupplierRepositoryImpl(
    private val api: SupplierApi
) : SupplierRepository {
    override suspend fun getSuppliers() = api.getSuppliers().map { it.toDomain() }

    override suspend fun createSupplier(
        name: String, phone: String,
        email: String?, address: String?
    ) = api.createSupplier(
        CreateSupplierRequestDto(name, phone, email, address)
    ).toDomain()

    override suspend fun deleteSupplier(id: Int) = api.deleteSupplier(id)
}