package com.example.warehousecontrol.di

import com.example.warehousecontrol.data.api.config.networkModule
import com.example.warehousecontrol.data.auth.AuthManager
import com.example.warehousecontrol.data.auth.TokenManager
import com.example.warehousecontrol.data.preferences.SearchHistoryManager
import com.example.warehousecontrol.data.preferences.ThemeManager
import com.example.warehousecontrol.data.repository.*
import com.example.warehousecontrol.domain.repository.*
import org.koin.dsl.module

val appModule = module {

    includes(networkModule)

    single<WarehouseRepository> { WarehouseRepositoryImpl(get()) }
    single<SupplyRepository> { SupplyRepositoryImpl(get()) }
    single<StatsRepository> { StatsRepositoryImpl(get()) }
    single<CategoryRepository> { CategoryRepositoryImpl(get()) }
    single<SupplierRepository> { SupplierRepositoryImpl(get()) }
    single<ProductRepository> { ProductRepositoryImpl(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single { AuthManager(get<TokenManager>()) }
    single { ThemeManager(get()) }
    single { SearchHistoryManager(get()) }
}
