package com.example.warehousecontrol.presentation.screens.supplies.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.supplies.ProductItemCard
import com.example.warehousecontrol.presentation.components.supplies.SupplySummaryCard
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplyDetailScreen(
    supplyId: Long,
    onBack: () -> Unit,
    viewModel: SupplyDetailViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showStatusDialog by remember { mutableStateOf(false) }

    LaunchedEffect(supplyId) { viewModel.load(supplyId) }

    Scaffold(
        topBar = { AppTopBar(title = "Детали поставки", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (val s = state) {
            is UiState.Loading -> LoadingIndicator()
            is UiState.Error -> ErrorMessage(s.message, onRetry = { viewModel.load(supplyId) })
            is UiState.Success -> {
                val supply = s.data

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        SupplySummaryCard(
                            supply = supply,
                            onChangeStatusClick = { showStatusDialog = true }
                        )
                    }

                    item {
                        Text(
                            text = "Товары (${supply.products.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                        )
                    }

                    items(supply.products) { detail ->
                        ProductItemCard(detail = detail)
                    }
                }

                if (showStatusDialog) {
                    ChangeStatusDialog(
                        currentStatus = supply.status,
                        onDismiss = { showStatusDialog = false },
                        onConfirm = { newStatus ->
                            viewModel.updateStatus(supplyId, newStatus)
                            showStatusDialog = false
                        }
                    )
                }
            }
        }
    }
}