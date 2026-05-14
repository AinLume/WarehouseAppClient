package com.example.warehousecontrol.data.api

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

object NetworkModule {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
        .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(NetworkConfig.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    val warehouseApi: WarehouseApi = retrofit.create(WarehouseApi::class.java)
    val supplyApi: SupplyApi = retrofit.create(SupplyApi::class.java)
    val statsApi: StatsApi = retrofit.create(StatsApi::class.java)
    val categoryApi: CategoryApi = retrofit.create(CategoryApi::class.java)
    val supplierApi: SupplierApi = retrofit.create(SupplierApi::class.java)
    val productApi: ProductApi   = retrofit.create(ProductApi::class.java)
}