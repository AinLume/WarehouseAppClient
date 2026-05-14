package com.example.warehousecontrol.presentation.screens.supplies.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.SupplyDetail
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.domain.usecase.supply.GetSupplyDetailUseCase
import com.example.warehousecontrol.domain.usecase.supply.UpdateSupplyStatusUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SupplyDetailViewModel(
    private val getSupplyDetail: GetSupplyDetailUseCase,
    private val updateSupplyStatus: UpdateSupplyStatusUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<SupplyDetail>>(UiState.Loading)
    val state: StateFlow<UiState<SupplyDetail>> = _state

    fun load(id: Long) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getSupplyDetail(id))
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun updateStatus(id: Long, status: SupplyStatus) {
        viewModelScope.launch {
            try {
                updateSupplyStatus(id, status)
                load(id)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка обновления")
            }
        }
    }
}