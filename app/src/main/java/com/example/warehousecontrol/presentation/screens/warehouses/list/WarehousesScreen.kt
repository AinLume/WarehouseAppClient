package com.example.warehousecontrol.presentation.screens.warehouses.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.warehouses.WarehouseCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun WarehousesScreen(
    onWarehouseClick: (Int) -> Unit,
    onProductsClick: () -> Unit,
    onSuppliersClick: () -> Unit,
    onCategoriesClick: () -> Unit,
    viewModel: WarehousesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Склады",
                onAdd = { showAddDialog = true }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onProductsClick,
                    modifier = Modifier.weight(1f)
                ) { Text("Товары", style = MaterialTheme.typography.labelMedium) }
                OutlinedButton(
                    onClick = onSuppliersClick,
                    modifier = Modifier.weight(1f)
                ) { Text("Поставщики", style = MaterialTheme.typography.labelMedium) }
                OutlinedButton(
                    onClick = onCategoriesClick,
                    modifier = Modifier.weight(1f)
                ) { Text("Категории", style = MaterialTheme.typography.labelMedium) }
            }

            when (val s = state) {
                is UiState.Loading -> LoadingIndicator()
                is UiState.Error -> ErrorMessage(s.message, onRetry = { viewModel.load() })
                is UiState.Success -> {
                    if (s.data.isEmpty()) {
                        EmptyState("Нет складов. Добавьте первый!")
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(s.data, key = { it.warehouseId }) { warehouse ->
                                WarehouseCard(
                                    warehouse = warehouse,
                                    onClick = { onWarehouseClick(warehouse.warehouseId) },
                                    onDelete = { viewModel.delete(warehouse.warehouseId) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddWarehouseDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, address, capacity, width, length, height ->
                viewModel.create(title, address, capacity, width, length, height)
                showAddDialog = false
            }
        )
    }
}