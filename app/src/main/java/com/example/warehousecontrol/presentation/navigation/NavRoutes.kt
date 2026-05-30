package com.example.warehousecontrol.presentation.navigation

object NavRoutes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val WAREHOUSES = "warehouses"
    const val WAREHOUSE_DETAIL = "warehouse/{warehouseId}"
    const val SUPPLIES = "supplies"
    const val SUPPLY_DETAIL = "supply/{supplyId}"
    const val CREATE_SUPPLY = "supply/create"
    const val STATS = "stats"
    const val PROFILE = "profile"
    const val PRODUCTS = "products"
    const val SUPPLIERS = "suppliers"
    const val CATEGORIES = "categories"

    fun warehouseDetail(id: Int) = "warehouse/$id"
    fun supplyDetail(id: Long) = "supply/$id"
}