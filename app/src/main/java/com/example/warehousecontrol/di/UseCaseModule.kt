package com.example.warehousecontrol.di

import com.example.warehousecontrol.domain.usecase.auth.*
import com.example.warehousecontrol.domain.usecase.category.*
import com.example.warehousecontrol.domain.usecase.product.*
import com.example.warehousecontrol.domain.usecase.stats.*
import com.example.warehousecontrol.domain.usecase.supplier.*
import com.example.warehousecontrol.domain.usecase.supply.*
import com.example.warehousecontrol.domain.usecase.warehouse.*
import com.example.warehousecontrol.presentation.screens.auth.LoginViewModel
import com.example.warehousecontrol.presentation.screens.auth.RegisterViewModel
import com.example.warehousecontrol.presentation.screens.categories.CategoriesViewModel
import com.example.warehousecontrol.presentation.screens.products.ProductsViewModel
import com.example.warehousecontrol.presentation.screens.stats.StatsViewModel
import com.example.warehousecontrol.presentation.screens.suppliers.SuppliersViewModel
import com.example.warehousecontrol.presentation.screens.supplies.create.CreateSupplyViewModel
import com.example.warehousecontrol.presentation.screens.supplies.detail.SupplyDetailViewModel
import com.example.warehousecontrol.presentation.screens.supplies.list.SuppliesViewModel
import com.example.warehousecontrol.presentation.screens.warehouses.detail.WarehouseDetailViewModel
import com.example.warehousecontrol.presentation.screens.warehouses.list.WarehousesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val useCaseModule = module {

    // Auth use cases
    factory { LoginUseCase(get()) }
    factory { RegisterUseCase(get()) }
    factory { GetCurrentUserUseCase(get()) }
    factory { RefreshTokenUseCase(get()) }

    // Warehouse use cases
    factory { GetWarehousesUseCase(get()) }
    factory { GetWarehouseDetailUseCase(get()) }
    factory { GetWarehouseProductsUseCase(get()) }
    factory { CreateWarehouseUseCase(get()) }
    factory { DeleteWarehouseUseCase(get()) }

    // Supply use cases
    factory { GetSuppliesUseCase(get()) }
    factory { GetSupplyDetailUseCase(get()) }
    factory { UpdateSupplyStatusUseCase(get()) }
    factory { CreateSupplyUseCase(get()) }
    factory { AddSupplyProductUseCase(get()) }

    // Stats use case
    factory { GetGlobalStatsUseCase(get()) }

    // Category use cases
    factory { GetCategoriesUseCase(get()) }
    factory { CreateCategoryUseCase(get()) }
    factory { DeleteCategoryUseCase(get()) }

    // Supplier use cases
    factory { GetSuppliersUseCase(get()) }
    factory { CreateSupplierUseCase(get()) }
    factory { DeleteSupplierUseCase(get()) }

    // Product use cases
    factory { GetProductsUseCase(get()) }
    factory { CreateProductUseCase(get()) }
    factory { DeleteProductUseCase(get()) }

    // ViewModels
    viewModel { WarehousesViewModel(get(), get(), get()) }
    viewModel { WarehouseDetailViewModel(get(), get()) }
    viewModel { SuppliesViewModel(get()) }
    viewModel { SupplyDetailViewModel(get(), get()) }
    viewModel { CreateSupplyViewModel(get(), get(), get(), get(), get()) }
    viewModel { StatsViewModel(get()) }
    viewModel { ProductsViewModel(get(), get(), get(), get()) }
    viewModel { SuppliersViewModel(get(), get(), get()) }
    viewModel { CategoriesViewModel(get(), get(), get()) }
    viewModel { LoginViewModel(get(), get()) }
    viewModel { RegisterViewModel(get(), get()) }
}
