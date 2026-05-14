package com.example.warehousecontrol.domain.usecase.category

import com.example.warehousecontrol.domain.repository.CategoryRepository

class GetCategoriesUseCase(private val repository: CategoryRepository) {
    suspend operator fun invoke() = repository.getCategories()
}