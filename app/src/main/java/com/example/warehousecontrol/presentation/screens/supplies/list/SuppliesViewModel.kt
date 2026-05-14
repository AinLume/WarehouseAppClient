package com.example.warehousecontrol.presentation.screens.supplies.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Supply
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.domain.usecase.supply.GetSuppliesUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SuppliesViewModel(
    private val getSupplies: GetSuppliesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Supply>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Supply>>> = _state

    private val _selectedStatus = MutableStateFlow<SupplyStatus?>(null)
    val selectedStatus: StateFlow<SupplyStatus?> = _selectedStatus

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getSupplies(status = _selectedStatus.value))
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun selectStatus(status: SupplyStatus?) {
        _selectedStatus.value = status
        load()
    }
}