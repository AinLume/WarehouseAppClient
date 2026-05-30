package com.example.warehousecontrol.presentation.screens.warehouses.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.warehouses.WarehouseCard
import com.example.warehousecontrol.presentation.theme.Primary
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
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                NavigationChip(
                    label = "Товары",
                    icon = Icons.Filled.Inventory2,
                    onClick = onProductsClick,
                    modifier = Modifier.weight(1f)
                )
                NavigationChip(
                    label = "Поставщики",
                    icon = Icons.Filled.Business,
                    onClick = onSuppliersClick,
                    modifier = Modifier.weight(1f)
                )
                NavigationChip(
                    label = "Категории",
                    icon = Icons.Filled.Category,
                    onClick = onCategoriesClick,
                    modifier = Modifier.weight(1f)
                )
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

@Composable
private fun NavigationChip(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = Primary
        ),
        border = BorderStroke(1.dp, Primary.copy(alpha = 0.5f)),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}