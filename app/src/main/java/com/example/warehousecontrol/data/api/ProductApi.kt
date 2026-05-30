package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.CreateProductRequestDto
import com.example.warehousecontrol.data.dto.ProductDto
import retrofit2.http.*

interface ProductApi {
    @GET("api/v1/products")
    suspend fun getProducts(
        @Query("categoryId") categoryId: Int? = null,
        @Query("search") search: String? = null
    ): List<ProductDto>

    @POST("api/v1/products")
    suspend fun createProduct(@Body body: CreateProductRequestDto): ProductDto

    @DELETE("api/v1/products/{id}")
    suspend fun deleteProduct(@Path("id") id: Long)
}