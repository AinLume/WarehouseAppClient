package com.example.warehousecontrol.presentation.components.supplies

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.presentation.theme.*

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
            StatusFilterChip(
                label = "Все",
                icon = Icons.Filled.GridView,
                selected = selectedStatus == null,
                onClick = { onStatusSelected(null) },
                color = Primary
            )
        }
        items(SupplyStatus.entries) { status ->
            StatusFilterChip(
                label = status.label(),
                icon = status.icon(),
                selected = selectedStatus == status,
                onClick = { onStatusSelected(status) },
                color = status.color()
            )
        }
    }
}

@Composable
private fun StatusFilterChip(
    label: String,
    icon: ImageVector,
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
                imageVector = icon,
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
        ),
        modifier = Modifier.height(36.dp)
    )
}

private fun SupplyStatus.icon(): ImageVector = when (this) {
    SupplyStatus.CREATED -> Icons.Filled.AddCircle
    SupplyStatus.PENDING -> Icons.Filled.Schedule
    SupplyStatus.CONFIRMED -> Icons.Filled.CheckCircle
    SupplyStatus.SHIPPED -> Icons.Filled.LocalShipping
    SupplyStatus.DELIVERED -> Icons.Filled.MarkunreadMailbox
    SupplyStatus.COMPLETED -> Icons.Filled.DoneAll
    SupplyStatus.CANCELLED -> Icons.Filled.Cancel
}