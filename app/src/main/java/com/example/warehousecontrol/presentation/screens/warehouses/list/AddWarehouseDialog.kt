package com.example.warehousecontrol.presentation.screens.warehouses.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.warehousecontrol.presentation.components.AppTextField

@Composable
fun AddWarehouseDialog(
    onDismiss: () -> Unit,
    onConfirm: (String?, String, Int?, Long, Long, Long) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var length by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    val isFormValid = address.isNotBlank() &&
            width.isNotBlank() &&
            length.isNotBlank() &&
            height.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(
                text = "Новый склад",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AppTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = "Название (необязательно)"
                )

                AppTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = "Адрес *"
                )

                AppTextField(
                    value = capacity,
                    onValueChange = { capacity = it },
                    label = "Вместимость (необязательно)",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppTextField(
                        value = width,
                        onValueChange = { width = it },
                        label = "Ширина *",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    AppTextField(
                        value = length,
                        onValueChange = { length = it },
                        label = "Длина *",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    AppTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = "Высота *",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val w = width.toLongOrNull() ?: return@Button
                    val l = length.toLongOrNull() ?: return@Button
                    val h = height.toLongOrNull() ?: return@Button
                    if (address.isBlank()) return@Button

                    onConfirm(
                        title.ifBlank { null },
                        address,
                        capacity.toIntOrNull(),
                        w, l, h
                    )
                },
                enabled = isFormValid
            ) {
                Text("Создать")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    )
}