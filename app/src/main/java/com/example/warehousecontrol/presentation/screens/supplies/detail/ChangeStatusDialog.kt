package com.example.warehousecontrol.presentation.screens.supplies.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.domain.model.SupplyStatus
import com.example.warehousecontrol.presentation.theme.label

@Composable
fun ChangeStatusDialog(
    currentStatus: SupplyStatus,
    onDismiss: () -> Unit,
    onConfirm: (SupplyStatus) -> Unit
) {
    var selected by remember { mutableStateOf(currentStatus) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Изменить статус") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                SupplyStatus.entries.forEach { status ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selected == status,
                            onClick = { selected = status }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(status.label(), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(selected) }) { Text("Применить") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        },
        containerColor = MaterialTheme.colorScheme.surface
    )
}