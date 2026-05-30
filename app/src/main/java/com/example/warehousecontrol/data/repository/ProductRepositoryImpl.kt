package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.ProductApi
import com.example.warehousecontrol.data.dto.CreateProductRequestDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: ProductApi
) : ProductRepository {
    override suspend fun getProducts(categoryId: Int?, search: String?) =
        api.getProducts(categoryId, search).map { it.toDomain() }

    override suspend fun createProduct(
        categoryId: Int, title: String, description: String?,
        width: Int, length: Int, height: Int
    ) = api.createProduct(
        CreateProductRequestDto(categoryId, title, description, width, length, height)
    ).toDomain()

    override suspend fun deleteProduct(id: Long) = api.deleteProduct(id)
}