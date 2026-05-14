package com.example.warehousecontrol.presentation.screens.warehouses.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.domain.model.WarehouseCategoryGroup
import com.example.warehousecontrol.domain.usecase.warehouse.GetWarehouseDetailUseCase
import com.example.warehousecontrol.domain.usecase.warehouse.GetWarehouseProductsUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WarehouseDetailViewModel(
    private val getWarehouseDetail: GetWarehouseDetailUseCase,
    private val getWarehouseProducts: GetWarehouseProductsUseCase
) : ViewModel() {

    private val _warehouse = MutableStateFlow<UiState<Warehouse>>(UiState.Loading)
    val warehouse: StateFlow<UiState<Warehouse>> = _warehouse

    private val _products = MutableStateFlow<UiState<List<WarehouseCategoryGroup>>>(UiState.Loading)
    val products: StateFlow<UiState<List<WarehouseCategoryGroup>>> = _products

    private val _selectedCategory = MutableStateFlow<Int?>(null)
    val selectedCategory: StateFlow<Int?> = _selectedCategory

    private val _occupancy = MutableStateFlow<Int?>(null)
    val occupancy: StateFlow<Int?> = _occupancy

    fun load(id: Int) {
        viewModelScope.launch {
            try {
                _warehouse.value = UiState.Success(getWarehouseDetail(id))
            } catch (e: Exception) {
                _warehouse.value = UiState.Error(e.message ?: "Ошибка")
            }
        }
        viewModelScope.launch {
            try {
                _products.value = UiState.Success(getWarehouseProducts(id))
                calculateOccupancy()
            } catch (e: Exception) {
                _products.value = UiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun selectCategory(id: Int?) {
        _selectedCategory.value = id
    }

    private fun calculateOccupancy() {
        val warehouse = (_warehouse.value as? UiState.Success)?.data ?: return
        val groups = (_products.value as? UiState.Success)?.data ?: return

        val allProducts = groups.flatMap { it.products }

        val occupancy = if (warehouse.capacity != null) {
            val totalQuantity = allProducts.sumOf { it.quantity }
            (totalQuantity * 100) / warehouse.capacity
        } else {
            val warehouseVolume = warehouse.width * warehouse.length * warehouse.height
            val usedVolume = allProducts.sumOf {
                it.quantity * (it.product.width * it.product.length * it.product.height)
            }
            ((usedVolume / warehouseVolume) * 100).toInt()
        }

        _occupancy.value = occupancy.coerceIn(0, 100)
    }
}