package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.CreateSupplierRequestDto
import com.example.warehousecontrol.data.dto.SupplierResponseDto
import retrofit2.http.*

interface SupplierApi {
    @GET("api/v1/suppliers")
    suspend fun getSuppliers(): List<SupplierResponseDto>

    @POST("api/v1/suppliers")
    suspend fun createSupplier(@Body body: CreateSupplierRequestDto): SupplierResponseDto

    @DELETE("api/v1/suppliers/{id}")
    suspend fun deleteSupplier(@Path("id") id: Int)
}