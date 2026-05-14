package com.example.warehousecontrol.presentation.screens.supplies.create

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.products.ProductEntryCard
import com.example.warehousecontrol.presentation.components.supplies.PickerDialog
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateSupplyScreen(
    onBack: () -> Unit,
    onCreated: (Long) -> Unit,
    viewModel: CreateSupplyViewModel = koinViewModel()
) {
    val suppliersState by viewModel.suppliers.collectAsState()
    val warehousesState by viewModel.warehouses.collectAsState()
    val productsState by viewModel.products.collectAsState()
    val selectedSupplier by viewModel.selectedSupplier.collectAsState()
    val selectedWarehouse by viewModel.selectedWarehouse.collectAsState()
    val productEntries by viewModel.productEntries.collectAsState()
    val createState by viewModel.createState.collectAsState()

    LaunchedEffect(createState) {
        if (createState is UiState.Success) {
            onCreated((createState as UiState.Success<Long>).data)
        }
    }

    var showSupplierPicker by remember { mutableStateOf(false) }
    var showWarehousePicker by remember { mutableStateOf(false) }
    var showProductPicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новая поставка") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        },
        floatingActionButton = {
            val canCreate = selectedSupplier != null
                    && selectedWarehouse != null
                    && productEntries.isNotEmpty()
            if (canCreate) {
                ExtendedFloatingActionButton(
                    onClick = { viewModel.createSupplyWithProducts() },
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    text = { Text("Создать поставку") }
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { Spacer(Modifier.height(8.dp)) }

            item {
                Text("Поставщик", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(4.dp))
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showSupplierPicker = true }
                ) {
                    Text(
                        text = selectedSupplier?.name ?: "Выбрать поставщика...",
                        modifier = Modifier.padding(16.dp),
                        color = if (selectedSupplier == null)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            item {
                Text("Склад", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(4.dp))
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showWarehousePicker = true }
                ) {
                    Text(
                        text = selectedWarehouse?.let { it.title ?: it.address } ?: "Выбрать склад...",
                        modifier = Modifier.padding(16.dp),
                        color = if (selectedWarehouse == null)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Товары", style = MaterialTheme.typography.labelLarge)
                    TextButton(onClick = { showProductPicker = true }) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text("Добавить")
                    }
                }
            }

            if (productEntries.isEmpty()) {
                item {
                    Text(
                        "Нет добавленных товаров",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                }
            }

            items(productEntries, key = { it.product.productId }) { entry ->
                ProductEntryCard(
                    entry = entry,
                    onRemove = { viewModel.removeProductEntry(entry.product.productId) }
                )
            }

            if (createState is UiState.Error) {
                item {
                    Text(
                        text = (createState as UiState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            if (createState is UiState.Loading) {
                item { LinearProgressIndicator(modifier = Modifier.fillMaxWidth()) }
            }

            item { Spacer(Modifier.height(80.dp)) }
        }
    }

    if (showSupplierPicker) {
        PickerDialog(
            title = "Выберите поставщика",
            state = suppliersState,
            itemLabel = { it.name },
            onSelect = { viewModel.selectSupplier(it); showSupplierPicker = false },
            onDismiss = { showSupplierPicker = false }
        )
    }

    if (showWarehousePicker) {
        PickerDialog(
            title = "Выберите склад",
            state = warehousesState,
            itemLabel = { it.title ?: it.address },
            onSelect = { viewModel.selectWarehouse(it); showWarehousePicker = false },
            onDismiss = { showWarehousePicker = false }
        )
    }

    if (showProductPicker && productsState is UiState.Success) {
        AddProductDialog(
            products = (productsState as UiState.Success).data,
            onAdd = { product, qty, price ->
                viewModel.addProductEntry(product, qty, price)
                showProductPicker = false
            },
            onDismiss = { showProductPicker = false }
        )
    }
}