package com.example.warehousecontrol.domain.usecase.product

import com.example.warehousecontrol.domain.repository.ProductRepository

class GetProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(categoryId: Int? = null, search: String? = null) =
        repository.getProducts(categoryId, search)
}