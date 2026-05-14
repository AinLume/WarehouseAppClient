package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.SupplyApi
import com.example.warehousecontrol.data.dto.AddSupplyProductRequestDto
import com.example.warehousecontrol.data.dto.CreateSupplyRequestDto
import com.example.warehousecontrol.data.dto.UpdateSupplyStatusRequestDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.model.SupplyProduct
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.domain.repository.SupplyRepository

class SupplyRepositoryImpl(
    private val api: SupplyApi
) : SupplyRepository {

    override suspend fun getSupplies(warehouseId: Int?, status: SupplyStatus?) =
        api.getSupplies(warehouseId, status?.name).map { it.toDomain() }

    override suspend fun getSupplyDetail(id: Long) =
        api.getSupplyDetail(id).toDomain()

    override suspend fun createSupply(supplierId: Int, warehouseId: Int) =
        api.createSupply(CreateSupplyRequestDto(supplierId, warehouseId)).toDomain()

    override suspend fun addSupplyProduct(
        supplyId: Long, productId: Long, quantity: Int, unitPrice: Long
    ): SupplyProduct =
        api.addSupplyProduct(
            supplyId,
            AddSupplyProductRequestDto(productId, quantity, unitPrice)
        ).toDomain()

    override suspend fun updateSupplyStatus(id: Long, status: SupplyStatus) =
        api.updateSupplyStatus(id, UpdateSupplyStatusRequestDto(status.name)).toDomain()

    override suspend fun deleteSupply(id: Long) =
        api.deleteSupply(id)
}