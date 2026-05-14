package com.example.warehousecontrol.presentation.theme

import androidx.compose.ui.graphics.Color
import com.example.warehousecontrol.domain.model.SupplyStatus

fun SupplyStatus.color(): Color = when (this) {
    SupplyStatus.CREATED -> StatusCreated
    SupplyStatus.PENDING -> StatusPending
    SupplyStatus.CONFIRMED -> StatusConfirmed
    SupplyStatus.SHIPPED -> StatusShipped
    SupplyStatus.DELIVERED -> StatusDelivered
    SupplyStatus.COMPLETED -> StatusCompleted
    SupplyStatus.CANCELLED -> StatusCancelled
}

fun SupplyStatus.label(): String = when (this) {
    SupplyStatus.CREATED -> "Создана"
    SupplyStatus.PENDING -> "Ожидание"
    SupplyStatus.CONFIRMED -> "Подтверждена"
    SupplyStatus.SHIPPED -> "В пути"
    SupplyStatus.DELIVERED -> "Доставлена"
    SupplyStatus.COMPLETED -> "Завершена"
    SupplyStatus.CANCELLED -> "Отменена"
}