package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.CreateWarehouseRequestDto
import com.example.warehousecontrol.data.dto.UpdateWarehouseRequestDto
import com.example.warehousecontrol.data.dto.WarehouseCategoryGroupDto
import com.example.warehousecontrol.data.dto.WarehouseResponseDto
import retrofit2.http.*

interface WarehouseApi {

    @GET("api/v1/warehouses")
    suspend fun getWarehouses(): List<WarehouseResponseDto>

    @GET("api/v1/warehouses/{id}")
    suspend fun getWarehouseById(@Path("id") id: Int): WarehouseResponseDto

    @POST("api/v1/warehouses")
    suspend fun createWarehouse(@Body body: CreateWarehouseRequestDto): WarehouseResponseDto

    @PUT("api/v1/warehouses/{id}")
    suspend fun updateWarehouse(
        @Path("id") id: Int,
        @Body body: UpdateWarehouseRequestDto
    ): WarehouseResponseDto

    @DELETE("api/v1/warehouses/{id}")
    suspend fun deleteWarehouse(@Path("id") id: Int)

    @GET("api/v1/warehouses/{id}/products")
    suspend fun getWarehouseProducts(@Path("id") id: Int): List<WarehouseCategoryGroupDto>
}