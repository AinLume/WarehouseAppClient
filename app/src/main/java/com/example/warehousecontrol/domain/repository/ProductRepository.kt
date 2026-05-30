package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(categoryId: Int? = null, search: String? = null): List<Product>
    suspend fun createProduct(
        categoryId: Int,
        title: String,
        description: String?,
        width: Int,
        length: Int,
        height: Int
    ): Product
    suspend fun deleteProduct(id: Long)
}