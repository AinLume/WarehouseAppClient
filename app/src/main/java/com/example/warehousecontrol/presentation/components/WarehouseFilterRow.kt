package com.example.warehousecontrol.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.domain.model.Warehouse

@Composable
fun WarehouseFilterRow(
    warehouses: List<Warehouse>,
    selectedWarehouseId: Int?,
    onWarehouseSelected: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.height(40.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        item {
            FilterChip(
                selected = selectedWarehouseId == null,
                onClick = { onWarehouseSelected(null) },
                label = { Text("Все") }
            )
        }
        items(warehouses) { warehouse ->
            FilterChip(
                selected = selectedWarehouseId == warehouse.warehouseId,
                onClick = { onWarehouseSelected(warehouse.warehouseId) },
                label = { Text(warehouse.title ?: "Склад #${warehouse.warehouseId}") }
            )
        }
    }
}
