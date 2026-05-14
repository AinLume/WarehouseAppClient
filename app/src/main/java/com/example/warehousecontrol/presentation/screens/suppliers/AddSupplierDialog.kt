package com.example.warehousecontrol.presentation.screens.suppliers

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
fun AddSupplierDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String?, String?) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    val isFormValid = name.isNotBlank() && phone.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(
                text = "Новый поставщик",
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
                    value = name,
                    onValueChange = { name = it },
                    label = "Имя *"
                )

                AppTextField(
                    value = phone,
                    onValueChange = {
                        // Оставляем только цифры и знак плюса (для +7)
                        phone = it.filter { char -> char.isDigit() || char == '+' }
                    },
                    label = "Телефон *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )

                AppTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email (необязательно)",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )

                AppTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = "Адрес (необязательно)"
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isBlank() || phone.isBlank()) return@Button
                    onConfirm(
                        name,
                        phone,
                        email.takeIf { it.isNotBlank() },
                        address.takeIf { it.isNotBlank() }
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