package com.example.warehousecontrol.presentation.screens.suppliers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Supplier
import com.example.warehousecontrol.domain.usecase.supplier.CreateSupplierUseCase
import com.example.warehousecontrol.domain.usecase.supplier.DeleteSupplierUseCase
import com.example.warehousecontrol.domain.usecase.supplier.GetSuppliersUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SuppliersViewModel(
    private val getSuppliers: GetSuppliersUseCase,
    private val createSupplier: CreateSupplierUseCase,
    private val deleteSupplier: DeleteSupplierUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Supplier>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Supplier>>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getSuppliers())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            try {
                deleteSupplier(id)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка удаления")
            }
        }
    }

    fun create(name: String, phone: String, email: String?, address: String?) {
        viewModelScope.launch {
            try {
                createSupplier(name, phone, email, address)
                load()
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка создания")
            }
        }
    }
}