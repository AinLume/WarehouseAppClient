package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.Supply
import com.example.warehousecontrol.domain.model.SupplyDetail
import com.example.warehousecontrol.domain.model.SupplyProduct
import com.example.warehousecontrol.domain.model.SupplyStatus

interface SupplyRepository {
    suspend fun getSupplies(warehouseId: Int? = null, status: SupplyStatus? = null): List<Supply>
    suspend fun getSupplyDetail(id: Long): SupplyDetail
    suspend fun createSupply(supplierId: Int, warehouseId: Int): Supply
    suspend fun addSupplyProduct(supplyId: Long, productId: Long, quantity: Int, unitPrice: Long): SupplyProduct
    suspend fun updateSupplyStatus(id: Long, status: SupplyStatus): Supply
    suspend fun deleteSupply(id: Long)
}