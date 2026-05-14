package com.example.warehousecontrol.data.mapper

import com.example.warehousecontrol.data.dto.GlobalStatsResponseDto
import com.example.warehousecontrol.domain.model.GlobalStats

fun GlobalStatsResponseDto.toDomain() = GlobalStats(
    totalWarehouses = totalWarehouses,
    totalQuantity = totalQuantity,
    totalPrice = totalPrice,
    suppliesByStatus = suppliesByStatus
)