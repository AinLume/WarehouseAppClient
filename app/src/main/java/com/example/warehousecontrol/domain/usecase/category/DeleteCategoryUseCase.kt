package com.example.warehousecontrol.domain.usecase.category

import com.example.warehousecontrol.domain.repository.CategoryRepository

class DeleteCategoryUseCase(private val repository: CategoryRepository) {
    suspend operator fun invoke(id: Int) = repository.deleteCategory(id)
}