package com.example.warehousecontrol.domain.model

data class Supply(
    val supplyId: Long,
    val supplierId: Int,
    val supplierName: String,
    val warehouseId: Int,
    val warehouseTitle: String?,
    val status: SupplyStatus,
    val totalPrice: Long,
    val createdAt: String,
    val updatedAt: String
)

data class SupplyDetail(
    val supplyId: Long,
    val supplierId: Int,
    val supplierName: String,
    val warehouseId: Int,
    val warehouseTitle: String?,
    val status: SupplyStatus,
    val totalPrice: Long,
    val createdAt: String,
    val updatedAt: String,
    val products: List<SupplyProductDetail>
)

data class SupplyProductDetail(
    val supplyProductId: Long,
    val quantity: Int,
    val unitPrice: Long,
    val product: Product
)

enum class SupplyStatus {
    CREATED, PENDING, CONFIRMED, SHIPPED, DELIVERED, COMPLETED, CANCELLED
}

data class SupplyProduct(
    val supplyId: Long,
    val productId: Long,
    val quantity: Int,
    val unitPrice: Long,
    val totalPrice: Long
)

data class SupplyProductEntry(
    val product: Product,
    val quantity: Int,
    val unitPrice: Long
)