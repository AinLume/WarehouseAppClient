package com.example.warehousecontrol.presentation.screens.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Category
import com.example.warehousecontrol.domain.usecase.category.CreateCategoryUseCase
import com.example.warehousecontrol.domain.usecase.category.DeleteCategoryUseCase
import com.example.warehousecontrol.domain.usecase.category.GetCategoriesUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoriesViewModel(
    private val getCategories: GetCategoriesUseCase,
    private val createCategory: CreateCategoryUseCase,
    private val deleteCategory: DeleteCategoryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Category>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Category>>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getCategories())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            try {
                deleteCategory(id)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка удаления")
            }
        }
    }

    fun create(title: String) {
        viewModelScope.launch {
            try {
                createCategory(title)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка создания")
            }
        }
    }
}