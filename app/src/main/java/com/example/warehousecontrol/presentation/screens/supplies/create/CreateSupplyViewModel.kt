package com.example.warehousecontrol.presentation.screens.supplies.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.Product
import com.example.warehousecontrol.domain.model.Supplier
import com.example.warehousecontrol.domain.model.SupplyProductEntry
import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.domain.usecase.product.GetProductsUseCase
import com.example.warehousecontrol.domain.usecase.supplier.GetSuppliersUseCase
import com.example.warehousecontrol.domain.usecase.supply.AddSupplyProductUseCase
import com.example.warehousecontrol.domain.usecase.supply.CreateSupplyUseCase
import com.example.warehousecontrol.domain.usecase.warehouse.GetWarehousesUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class CreateSupplyViewModel(
    private val getSuppliers: GetSuppliersUseCase,
    private val getWarehouses: GetWarehousesUseCase,
    private val getProducts: GetProductsUseCase,
    private val createSupply: CreateSupplyUseCase,
    private val addSupplyProduct: AddSupplyProductUseCase
) : ViewModel() {

    private val _suppliers = MutableStateFlow<UiState<List<Supplier>>>(UiState.Loading)
    val suppliers: StateFlow<UiState<List<Supplier>>> = _suppliers

    private val _warehouses = MutableStateFlow<UiState<List<Warehouse>>>(UiState.Loading)
    val warehouses: StateFlow<UiState<List<Warehouse>>> = _warehouses

    private val _products = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val products: StateFlow<UiState<List<Product>>> = _products

    private val _selectedSupplier = MutableStateFlow<Supplier?>(null)
    val selectedSupplier: StateFlow<Supplier?> = _selectedSupplier

    private val _selectedWarehouse = MutableStateFlow<Warehouse?>(null)
    val selectedWarehouse: StateFlow<Warehouse?> = _selectedWarehouse

    private val _productEntries = MutableStateFlow<List<SupplyProductEntry>>(emptyList())
    val productEntries: StateFlow<List<SupplyProductEntry>> = _productEntries

    private val _createState = MutableStateFlow<UiState<Long>?>(null)
    val createState: StateFlow<UiState<Long>?> = _createState

    init {
        loadAll()
    }

    private fun loadAll() {
        viewModelScope.launch {
            try {
                _suppliers.value = UiState.Success(getSuppliers())
            } catch (e: Exception) {
                _suppliers.value = UiState.Error(e.message ?: "Ошибка загрузки поставщиков")
            }
        }
        viewModelScope.launch {
            try {
                _warehouses.value = UiState.Success(getWarehouses())
            } catch (e: Exception) {
                _warehouses.value = UiState.Error(e.message ?: "Ошибка загрузки складов")
            }
        }
        viewModelScope.launch {
            try {
                _products.value = UiState.Success(getProducts(categoryId = null))
            } catch (e: Exception) {
                _products.value = UiState.Error(e.message ?: "Ошибка загрузки товаров")
            }
        }
    }

    fun selectSupplier(supplier: Supplier) { _selectedSupplier.value = supplier }
    fun selectWarehouse(warehouse: Warehouse) { _selectedWarehouse.value = warehouse }

    fun addProductEntry(product: Product, quantity: Int, unitPrice: Long) {
        val existing = _productEntries.value.toMutableList()
        val idx = existing.indexOfFirst { it.product.productId == product.productId }
        if (idx >= 0) {
            existing[idx] = existing[idx].copy(quantity = quantity, unitPrice = unitPrice)
        } else {
            existing.add(SupplyProductEntry(product, quantity, unitPrice))
        }
        _productEntries.value = existing
    }

    fun removeProductEntry(productId: Long) {
        _productEntries.value = _productEntries.value.filter { it.product.productId != productId }
    }

    fun createSupplyWithProducts() {
        val supplier = _selectedSupplier.value ?: return
        val warehouse = _selectedWarehouse.value ?: return
        if (_productEntries.value.isEmpty()) return

        viewModelScope.launch {
            _createState.value = UiState.Loading
            try {
                val supply = createSupply(
                    supplier.supplierId,
                    warehouse.warehouseId
                )
                _productEntries.value.forEach { entry ->
                    addSupplyProduct(
                        supply.supplyId,
                        entry.product.productId,
                        entry.quantity,
                        entry.unitPrice
                    )
                }
                _createState.value = UiState.Success(supply.supplyId)
            } catch (e: Exception) {
                _createState.value = UiState.Error(e.message ?: "Ошибка создания поставки")
            }
        }
    }
}