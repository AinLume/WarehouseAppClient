package com.example.warehousecontrol.presentation.components.supplies

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warehouse
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.domain.model.Warehouse
import com.example.warehousecontrol.presentation.theme.Primary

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
            WarehouseFilterChip(
                label = "Все",
                selected = selectedWarehouseId == null,
                onClick = { onWarehouseSelected(null) },
                color = Primary
            )
        }
        items(warehouses) { warehouse ->
            WarehouseFilterChip(
                label = warehouse.title ?: "Склад #${warehouse.warehouseId}",
                selected = selectedWarehouseId == warehouse.warehouseId,
                onClick = { onWarehouseSelected(warehouse.warehouseId) },
                color = Primary
            )
        }
    }
}

@Composable
private fun WarehouseFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    color: Color
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Warehouse,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        },
        shape = RoundedCornerShape(12.dp),
        border = if (!selected) {
            BorderStroke(1.dp, color.copy(alpha = 0.5f))
        } else null,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = color,
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
        )
    )
}
