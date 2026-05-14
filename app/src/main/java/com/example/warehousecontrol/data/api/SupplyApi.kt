package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.AddSupplyProductRequestDto
import com.example.warehousecontrol.data.dto.CreateSupplyRequestDto
import com.example.warehousecontrol.data.dto.SupplyDetailResponseDto
import com.example.warehousecontrol.data.dto.SupplyProductDto
import com.example.warehousecontrol.data.dto.SupplyResponseDto
import com.example.warehousecontrol.data.dto.UpdateSupplyStatusRequestDto
import retrofit2.http.*

interface SupplyApi {

    @GET("api/v1/supplies")
    suspend fun getSupplies(
        @Query("warehouseId") warehouseId: Int? = null,
        @Query("status") status: String? = null
    ): List<SupplyResponseDto>

    @GET("api/v1/supplies/{id}")
    suspend fun getSupplyDetail(@Path("id") id: Long): SupplyDetailResponseDto

    @POST("api/v1/supplies")
    suspend fun createSupply(@Body body: CreateSupplyRequestDto): SupplyResponseDto

    @POST("api/v1/supplies/{id}/products")
    suspend fun addSupplyProduct(
        @Path("id") supplyId: Long,
        @Body body: AddSupplyProductRequestDto
    ): SupplyProductDto

    @PATCH("api/v1/supplies/{id}/status")
    suspend fun updateSupplyStatus(
        @Path("id") id: Long,
        @Body body: UpdateSupplyStatusRequestDto
    ): SupplyResponseDto

    @DELETE("api/v1/supplies/{id}")
    suspend fun deleteSupply(@Path("id") id: Long)
}