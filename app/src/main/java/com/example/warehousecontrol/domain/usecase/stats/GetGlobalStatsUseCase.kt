package com.example.warehousecontrol.domain.usecase.stats

import com.example.warehousecontrol.domain.repository.StatsRepository

class GetGlobalStatsUseCase(private val repository: StatsRepository) {
    suspend operator fun invoke() = repository.getGlobalStats()
}