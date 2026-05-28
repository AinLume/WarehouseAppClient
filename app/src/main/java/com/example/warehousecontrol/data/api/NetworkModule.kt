package com.example.warehousecontrol.data.api

import com.example.warehousecontrol.data.auth.AuthInterceptor
import com.example.warehousecontrol.data.auth.TokenManager
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.create
import java.util.concurrent.TimeUnit

val networkModule = module {

    single { Json { ignoreUnknownKeys = true; isLenient = true } }

    single { TokenManager(get()) }

    single { AuthInterceptor(get()) }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(get())
            .addConverterFactory(
                get<Json>().asConverterFactory("application/json".toMediaType())
            )
            .build()
    }

    single { get<Retrofit>().create(WarehouseApi::class.java) }
    single { get<Retrofit>().create(SupplyApi::class.java) }
    single { get<Retrofit>().create(StatsApi::class.java) }
    single { get<Retrofit>().create(CategoryApi::class.java) }
    single { get<Retrofit>().create(SupplierApi::class.java) }
    single { get<Retrofit>().create(ProductApi::class.java) }
    single { get<Retrofit>().create(AuthApi::class.java) }
}
