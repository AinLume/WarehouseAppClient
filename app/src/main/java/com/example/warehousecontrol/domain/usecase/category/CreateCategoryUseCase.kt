package com.example.warehousecontrol.domain.usecase.category

import com.example.warehousecontrol.domain.repository.CategoryRepository

class CreateCategoryUseCase(private val repository: CategoryRepository) {
    suspend operator fun invoke(title: String) = repository.createCategory(title)
}