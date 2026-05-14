package com.example.warehousecontrol.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.presentation.theme.label

@Composable
fun StatusFilterRow(
    selectedStatus: SupplyStatus?,
    onStatusSelected: (SupplyStatus?) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        item {
            FilterChip(
                selected = selectedStatus == null,
                onClick = { onStatusSelected(null) },
                label = { Text("Все") }
            )
        }
        items(SupplyStatus.entries) { status ->
            FilterChip(
                selected = selectedStatus == status,
                onClick = { onStatusSelected(status) },
                label = { Text(status.label()) }
            )
        }
    }
}