package com.example.warehousecontrol.domain.model

data class GlobalStats(
    val totalWarehouses: Int,
    val totalQuantity: Int,
    val totalPrice: Long,
    val suppliesByStatus: Map<String, Int>
)