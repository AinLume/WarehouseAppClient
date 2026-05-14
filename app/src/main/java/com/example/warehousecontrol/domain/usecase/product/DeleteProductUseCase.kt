package com.example.warehousecontrol.domain.usecase.product

import com.example.warehousecontrol.domain.repository.ProductRepository

class DeleteProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(id: Long) = repository.deleteProduct(id)
}