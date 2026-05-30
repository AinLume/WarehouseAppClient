package com.example.warehousecontrol.data.api.config

import com.example.warehousecontrol.data.api.AuthApi
import com.example.warehousecontrol.data.api.CategoryApi
import com.example.warehousecontrol.data.api.ProductApi
import com.example.warehousecontrol.data.api.StatsApi
import com.example.warehousecontrol.data.api.SupplierApi
import com.example.warehousecontrol.data.api.SupplyApi
import com.example.warehousecontrol.data.api.WarehouseApi
import com.example.warehousecontrol.data.auth.AuthInterceptor
import com.example.warehousecontrol.data.auth.TokenManager
import com.example.warehousecontrol.domain.usecase.auth.RefreshTokenUseCase
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

val networkModule = module {

    single { Json { ignoreUnknownKeys = true; isLenient = true } }
    single { TokenManager(get()) }

    // Base HTTP client without AuthInterceptor
    single(named("baseClient")) {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .build()
    }

    // Base Retrofit for AuthApi (login, register, refresh, me)
    single(named("baseRetrofit")) {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(get(named("baseClient")))
            .addConverterFactory(get<Json>().asConverterFactory("application/json".toMediaType()))
            .build()
    }

    single { get<Retrofit>(named("baseRetrofit")).create(AuthApi::class.java) }
    single { RefreshTokenUseCase(get()) }
    single { AuthInterceptor(get(), get()) }

    // Main HTTP client with AuthInterceptor
    single(named("mainClient")) {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .build()
    }

    // Main Retrofit for other APIs
    single(named("mainRetrofit")) {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(get(named("mainClient")))
            .addConverterFactory(get<Json>().asConverterFactory("application/json".toMediaType()))
            .build()
    }

    // Other APIs use mainRetrofit
    single { get<Retrofit>(named("mainRetrofit")).create(WarehouseApi::class.java) }
    single { get<Retrofit>(named("mainRetrofit")).create(SupplyApi::class.java) }
    single { get<Retrofit>(named("mainRetrofit")).create(StatsApi::class.java) }
    single { get<Retrofit>(named("mainRetrofit")).create(CategoryApi::class.java) }
    single { get<Retrofit>(named("mainRetrofit")).create(SupplierApi::class.java) }
    single { get<Retrofit>(named("mainRetrofit")).create(ProductApi::class.java) }
}
