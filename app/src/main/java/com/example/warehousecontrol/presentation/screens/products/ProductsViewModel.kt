package com.example.warehousecontrol.presentation.screens.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Product
import com.example.warehousecontrol.domain.usecase.category.GetCategoriesUseCase
import com.example.warehousecontrol.domain.usecase.product.CreateProductUseCase
import com.example.warehousecontrol.domain.usecase.product.DeleteProductUseCase
import com.example.warehousecontrol.domain.usecase.product.GetProductsUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val getProducts: GetProductsUseCase,
    private val createProduct: CreateProductUseCase,
    private val deleteProduct: DeleteProductUseCase,
    private val getCategories: GetCategoriesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Product>>> = _state

    private val _categories = MutableStateFlow<List<com.example.warehousecontrol.domain.model.Category>>(emptyList())
    val categories: StateFlow<List<com.example.warehousecontrol.domain.model.Category>> = _categories

    private val _searchQuery = MutableStateFlow<String?>(null)
    val searchQuery: StateFlow<String?> = _searchQuery

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _categories.value = getCategories()
                _state.value = UiState.Success(getProducts())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun search(query: String) {
        viewModelScope.launch {
            _isSearching.value = true
            _searchQuery.value = query.takeIf { it.isNotBlank() }
            try {
                _state.value = UiState.Success(
                    getProducts(search = _searchQuery.value)
                )
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка поиска")
            } finally {
                _isSearching.value = false
            }
        }
    }

    fun clearSearch() {
        _searchQuery.value = null
        load()
    }

    fun delete(id: Long) {
        viewModelScope.launch {
            try {
                deleteProduct(id)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка удаления")
            }
        }
    }

    fun create(categoryId: Int, title: String, description: String?, width: Int, length: Int, height: Int) {
        viewModelScope.launch {
            try {
                createProduct(categoryId, title, description, width, length, height)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка создания")
            }
        }
    }
}
