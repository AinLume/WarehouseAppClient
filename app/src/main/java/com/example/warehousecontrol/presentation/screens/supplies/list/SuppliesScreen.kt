package com.example.warehousecontrol.presentation.screens.supplies.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.supplies.StatusFilterRow
import com.example.warehousecontrol.presentation.components.supplies.SupplyCard
import com.example.warehousecontrol.presentation.components.supplies.WarehouseFilterRow
import org.koin.androidx.compose.koinViewModel

@Composable
fun SuppliesScreen(
    onSupplyClick: (Long) -> Unit,
    onCreateClick: () -> Unit,
    viewModel: SuppliesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    val selectedStatus by viewModel.selectedStatus.collectAsState()
    val warehouses by viewModel.warehouses.collectAsState()
    val selectedWarehouseId by viewModel.selectedWarehouseId.collectAsState()

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) viewModel.load()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    Scaffold(
        topBar = { AppTopBar(title = "Поставки") },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateClick) {
                Icon(Icons.Default.Add, contentDescription = "Создать поставку")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Spacer(modifier = Modifier.height(8.dp))
            StatusFilterRow(
                selectedStatus = selectedStatus,
                onStatusSelected = { viewModel.selectStatus(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))
            WarehouseFilterRow(
                warehouses = warehouses,
                selectedWarehouseId = selectedWarehouseId,
                onWarehouseSelected = { viewModel.selectWarehouse(it) }
            )

            when (val s = state) {
                is UiState.Loading -> LoadingIndicator()
                is UiState.Error -> ErrorMessage(s.message, onRetry = { viewModel.load() })
                is UiState.Success -> {
                    if (s.data.isEmpty()) {
                        EmptyState("Нет поставок")
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(s.data, key = { it.supplyId }) { supply ->
                                SupplyCard(
                                    supply = supply,
                                    onClick = { onSupplyClick(supply.supplyId) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}