package com.example.warehousecontrol.presentation.screens.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.products.ProductListItemCard
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(
    onBack: () -> Unit,
    viewModel: ProductsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    val categories by viewModel.categories.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Товары",
                onBack = onBack,
                onAdd = { showAddDialog = true }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (val s = state) {
            is UiState.Loading -> LoadingIndicator()
            is UiState.Error -> ErrorMessage(s.message, onRetry = { viewModel.load() })
            is UiState.Success -> {
                if (s.data.isEmpty()) {
                    EmptyState("Нет товаров")
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(s.data, key = { it.productId }) { product ->
                            ProductListItemCard(
                                product = product,
                                onDelete = { viewModel.delete(product.productId) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddProductDialog(
            categories = categories,
            onDismiss = { showAddDialog = false },
            onConfirm = { categoryId, title, description, width, length, height ->
                viewModel.create(categoryId, title, description, width, length, height)
                showAddDialog = false
            }
        )
    }
}