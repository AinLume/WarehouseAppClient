package com.example.warehousecontrol.domain.repository

import com.example.warehousecontrol.domain.model.GlobalStats

interface StatsRepository {
    suspend fun getGlobalStats(): GlobalStats
}