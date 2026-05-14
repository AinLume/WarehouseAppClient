package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.dto.GlobalStatsResponseDto
import retrofit2.http.GET

interface StatsApi {

    @GET("api/v1/warehouses/stats")
    suspend fun getGlobalStats(): GlobalStatsResponseDto
}