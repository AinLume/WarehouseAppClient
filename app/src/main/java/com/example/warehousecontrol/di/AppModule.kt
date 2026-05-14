package com.example.warehousecontrol.di

import com.example.warehousecontrol.data.api.NetworkModule
import com.example.warehousecontrol.data.repository.*
import com.example.warehousecontrol.domain.repository.*
import org.koin.dsl.module

val appModule = module {

    single { NetworkModule.warehouseApi }
    single { NetworkModule.supplyApi }
    single { NetworkModule.statsApi }
    single { NetworkModule.categoryApi }
    single { NetworkModule.supplierApi }
    single { NetworkModule.productApi }

    single<WarehouseRepository> { WarehouseRepositoryImpl(get()) }
    single<SupplyRepository> { SupplyRepositoryImpl(get()) }
    single<StatsRepository> { StatsRepositoryImpl(get()) }
    single<CategoryRepository> { CategoryRepositoryImpl(get()) }
    single<SupplierRepository> { SupplierRepositoryImpl(get()) }
    single<ProductRepository> { ProductRepositoryImpl(get()) }
}
