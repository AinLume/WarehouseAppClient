package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.Category

interface CategoryRepository {
    suspend fun getCategories(): List<Category>
    suspend fun createCategory(title: String): Category
    suspend fun deleteCategory(id: Int)
}