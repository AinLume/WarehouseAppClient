package com.example.warehousecontrol.presentation.screens.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.stats.PrimaryStatCard
import com.example.warehousecontrol.presentation.components.stats.StatCard
import com.example.warehousecontrol.presentation.components.stats.StatusProgressRow
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(viewModel: StatsViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsState()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.load()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    Scaffold(
        topBar = { AppTopBar(title = "Статистика") },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (val s = state) {
            is UiState.Loading -> LoadingIndicator()
            is UiState.Error -> ErrorMessage(s.message, onRetry = { viewModel.load() })
            is UiState.Success -> {
                val stats = s.data
                val totalSupplies = stats.suppliesByStatus.values.sum().takeIf { it > 0 } ?: 1

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            StatCard(
                                label = "Складов",
                                value = stats.totalWarehouses.toString(),
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                label = "Товаров",
                                value = stats.totalQuantity.toString(),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item {
                        PrimaryStatCard(
                            label = "Общая стоимость",
                            value = "${stats.totalPrice} ₽"
                        )
                    }

                    item {
                        Text(
                            text = "Поставки по статусам",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                SupplyStatus.entries.forEach { status ->
                                    val count = stats.suppliesByStatus[status.name] ?: 0
                                    val fraction = count.toFloat() / totalSupplies

                                    StatusProgressRow(
                                        status = status,
                                        count = count,
                                        fraction = fraction
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
