package com.example.warehousecontrol.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class GlobalStatsResponseDto(
    val totalWarehouses: Int,
    val totalQuantity: Int,
    val totalPrice: Long,
    val suppliesByStatus: Map<String, Int>
)