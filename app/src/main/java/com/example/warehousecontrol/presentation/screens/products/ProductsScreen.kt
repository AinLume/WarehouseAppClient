package com.example.warehousecontrol.presentation.screens.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.example.warehousecontrol.data.preferences.SearchHistoryManager
import com.example.warehousecontrol.presentation.UiState
import com.example.warehousecontrol.presentation.components.*
import com.example.warehousecontrol.presentation.components.products.ProductListItemCard
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(
    onBack: () -> Unit,
    viewModel: ProductsViewModel = koinViewModel(),
    searchHistoryManager: SearchHistoryManager = koinInject()
) {
    val state by viewModel.state.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val isSearching by viewModel.isSearching.collectAsState()
    val currentSearchQuery by viewModel.searchQuery.collectAsState()
    val searchHistory by searchHistoryManager.history.collectAsState()

    var showAddDialog by remember { mutableStateOf(false) }
    var searchQueryText by rememberSaveable { mutableStateOf("") }
    var showSearchHistory by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    LaunchedEffect(searchQueryText) {
        if (searchQueryText.isNotBlank()) {

            delay(500)
            viewModel.search(searchQueryText)

            delay(500)
            searchHistoryManager.addToHistory(searchQueryText)

        } else if (currentSearchQuery != null) {
            viewModel.clearSearch()
        }
    }

    Scaffold(
        topBar = {
            Column {
                AppTopBar(
                    title = "Товары",
                    onBack = onBack,
                    onAdd = { showAddDialog = true }
                )
                SearchBarSection(
                    query = searchQueryText,
                    history = searchHistory,
                    showHistory = showSearchHistory,
                    onQueryChange = {
                        searchQueryText = it
                    },
                    onSearch = { query ->
                        showSearchHistory = false
                    },
                    onFocus = {
                        if (searchHistory.isNotEmpty()) {
                            showSearchHistory = true
                        }
                    },
                    onHistoryItemSelected = { query ->
                        searchQueryText = query
                        showSearchHistory = false

                        viewModel.search(query)
                    },
                    onClearHistory = {
                        searchHistoryManager.clearHistory()
                        showSearchHistory = false
                    },
                    onClose = {
                        showSearchHistory = false
                        keyboardController?.hide()
                    }
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        // Обёртка для клика вне поля поиска
        Box(
            modifier = Modifier
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {
                    focusManager.clearFocus()
                    showSearchHistory = false
                }
        ) {
        Box(modifier = Modifier.padding(padding)) {
            when (val s = state) {
                is UiState.Loading -> LoadingIndicator()
                is UiState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        ErrorMessage(message = s.message, onRetry = {
                            if (currentSearchQuery != null) {
                                viewModel.search(searchQueryText)
                            } else {
                                viewModel.load()
                            }
                        })
                    }
                }
                is UiState.Success -> {
                    if (s.data.isEmpty()) {
                        if (currentSearchQuery != null) {
                            EmptySearchResult(onClear = {
                                searchQueryText = ""
                                viewModel.clearSearch()
                            })
                        } else {
                            EmptyState("Нет товаров")
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(s.data, key = { it.productId }) { product ->
                                ProductListItemCard(
                                    product = product,
                                    onDelete = {
                                        viewModel.delete(product.productId)
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (isSearching) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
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

@Composable
private fun SearchBarSection(
    query: String,
    history: List<String>,
    showHistory: Boolean,
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onFocus: () -> Unit,
    onHistoryItemSelected: (String) -> Unit,
    onClearHistory: () -> Unit,
    onClose: () -> Unit
) {
    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Column {
            SearchBar(
                query = query,
                onQueryChange = onQueryChange,
                onClear = {
                    onQueryChange("")
                    onClose()
                },
                placeholder = "Поиск товаров...",
                modifier = Modifier.fillMaxWidth(),
                onFocus = onFocus,
                onSearch = onSearch
            )

            if (showHistory) {
                Spacer(modifier = Modifier.height(8.dp))
                SearchHistory(
                    history = history,
                    onQuerySelected = { selectedQuery ->
                        onHistoryItemSelected(selectedQuery)
                    },
                    onClearHistory = onClearHistory,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun EmptySearchResult(onClear: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Ничего не найдено",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onClear) {
            Text("Очистить поиск")
        }
    }
}
