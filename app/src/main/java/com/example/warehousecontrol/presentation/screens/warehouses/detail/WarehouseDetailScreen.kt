package com.example.warehousecontrol.presentation.screens.warehouses.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.warehouses.WarehouseProductCard
import com.example.warehousecontrol.presentation.components.warehouses.WarehouseSummaryDetailCard
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WarehouseDetailScreen(
    warehouseId: Int,
    onBack: () -> Unit,
    viewModel: WarehouseDetailViewModel = koinViewModel()
) {
    val warehouseState by viewModel.warehouse.collectAsState()
    val productsState by viewModel.products.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val occupancy by viewModel.occupancy.collectAsState()

    LaunchedEffect(warehouseId) { viewModel.load(warehouseId) }

    val title = remember(warehouseState) {
        if (warehouseState is UiState.Success) {
            val data = (warehouseState as UiState.Success).data
            data.title?.takeIf { it.isNotBlank() } ?: "Склад #$warehouseId"
        } else {
            "Детали склада"
        }
    }

    Scaffold(
        topBar = { AppTopBar(title = title, onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (val ws = warehouseState) {
            is UiState.Loading -> LoadingIndicator()
            is UiState.Error -> ErrorMessage(ws.message, onRetry = { viewModel.load(warehouseId) })
            is UiState.Success -> {
                val warehouse = ws.data

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        WarehouseSummaryDetailCard(
                            warehouse = warehouse,
                            occupancy = occupancy
                        )
                    }

                    item {
                        Text(
                            text = "Товары на складе",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                        )

                        if (productsState is UiState.Success) {
                            val categories = (productsState as UiState.Success).data
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                item {
                                    FilterChip(
                                        selected = selectedCategory == null,
                                        onClick = { viewModel.selectCategory(null) },
                                        label = { Text("Все") },
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                }
                                items(categories) { group ->
                                    FilterChip(
                                        selected = selectedCategory == group.categoryId,
                                        onClick = { viewModel.selectCategory(group.categoryId) },
                                        label = { Text(group.categoryTitle) },
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                }
                            }
                        }
                    }

                    when (val ps = productsState) {
                        is UiState.Loading -> item { LoadingIndicator() }
                        is UiState.Error -> item { ErrorMessage(ps.message) }
                        is UiState.Success -> {
                            val filtered = if (selectedCategory == null) ps.data
                            else ps.data.filter { it.categoryId == selectedCategory }

                            if (filtered.isEmpty()) {
                                item { EmptyState("В выбранной категории нет товаров") }
                            } else {
                                filtered.forEach { group ->
                                    item {
                                        Text(
                                            text = group.categoryTitle,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                                        )
                                    }

                                    items(group.products) { detail ->
                                        WarehouseProductCard(detail = detail)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}