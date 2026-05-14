package com.example.warehousecontrol.presentation.screens.warehouses.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.domain.usecase.warehouse.CreateWarehouseUseCase
import com.example.warehousecontrol.domain.usecase.warehouse.DeleteWarehouseUseCase
import com.example.warehousecontrol.domain.usecase.warehouse.GetWarehousesUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WarehousesViewModel(
    private val getWarehouses: GetWarehousesUseCase,
    private val deleteWarehouse: DeleteWarehouseUseCase,
    private val createWarehouse: CreateWarehouseUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Warehouse>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Warehouse>>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getWarehouses())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            try {
                deleteWarehouse(id)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка удаления")
            }
        }
    }

    fun create(
        title: String?,
        address: String,
        capacity: Int?,
        width: Long,
        length: Long,
        height: Long
    ) {
        viewModelScope.launch {
            try {
                createWarehouse(title, address, capacity, width, length, height)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка создания")
            }
        }
    }
}