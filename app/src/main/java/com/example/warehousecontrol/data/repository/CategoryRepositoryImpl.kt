package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.CategoryApi
import com.example.warehousecontrol.data.dto.CreateCategoryRequestDto
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.CategoryRepository

class CategoryRepositoryImpl(
    private val api: CategoryApi
) : CategoryRepository {
    override suspend fun getCategories() =
        api.getCategories().map { it.toDomain() }

    override suspend fun createCategory(title: String) =
        api.createCategory(CreateCategoryRequestDto(title)).toDomain()

    override suspend fun deleteCategory(id: Int) =
        api.deleteCategory(id)
}