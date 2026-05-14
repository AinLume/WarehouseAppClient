package com.example.warehousecontrol.data.repository

import com.example.warehousecontrol.data.api.StatsApi
import com.example.warehousecontrol.data.mapper.toDomain
import com.example.warehousecontrol.domain.repository.StatsRepository

class StatsRepositoryImpl(
    private val api: StatsApi
) : StatsRepository {

    override suspend fun getGlobalStats() =
        api.getGlobalStats().toDomain()
}