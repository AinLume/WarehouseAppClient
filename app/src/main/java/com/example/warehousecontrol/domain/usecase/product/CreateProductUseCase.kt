package com.example.warehousecontrol.domain.usecase.product

import com.example.warehousecontrol.domain.repository.ProductRepository

class CreateProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(
        categoryId: Int,
        title: String,
        description: String?,
        width: Int,
        length: Int,
        height: Int
    ) = repository.createProduct(categoryId, title, description, width, length, height)
}