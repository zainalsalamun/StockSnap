package com.stocksnap.app.data.repository

import com.stocksnap.app.data.local.InventoryDao
import com.stocksnap.app.data.local.ProductEntity
import com.stocksnap.app.data.local.ScanHistoryEntity
import kotlinx.coroutines.flow.Flow

class InventoryRepository(
    private val inventoryDao: InventoryDao
) {
    fun observeProducts(sortByName: Boolean): Flow<List<ProductEntity>> {
        return if (sortByName) {
            inventoryDao.observeProductsByName()
        } else {
            inventoryDao.observeProductsNewest()
        }
    }

    fun observeProduct(id: Long): Flow<ProductEntity?> = inventoryDao.observeProduct(id)

    fun observeHistory(productId: Long): Flow<List<ScanHistoryEntity>> {
        return inventoryDao.observeHistory(productId)
    }

    fun observeTotalItems(): Flow<Int> = inventoryDao.observeTotalItems()

    fun observeTotalProducts(): Flow<Int> = inventoryDao.observeTotalProducts()

    suspend fun saveScan(
        barcode: String,
        name: String,
        quantityAdded: Int
    ): Long {
        val now = System.currentTimeMillis()
        val cleanName = name.trim()
        val existingProduct = inventoryDao.getProductByBarcode(barcode)

        val productId = if (existingProduct == null) {
            inventoryDao.insertProduct(
                ProductEntity(
                    name = cleanName,
                    barcode = barcode,
                    quantity = quantityAdded,
                    createdAt = now,
                    updatedAt = now
                )
            )
        } else {
            inventoryDao.updateProduct(
                existingProduct.copy(
                    name = cleanName.ifBlank { existingProduct.name },
                    quantity = existingProduct.quantity + quantityAdded,
                    updatedAt = now
                )
            )
            existingProduct.id
        }

        inventoryDao.insertHistory(
            ScanHistoryEntity(
                productId = productId,
                scannedAt = now,
                quantityAdded = quantityAdded
            )
        )
        return productId
    }

    suspend fun updateProduct(product: ProductEntity, name: String, quantity: Int) {
        inventoryDao.updateProduct(
            product.copy(
                name = name.trim(),
                quantity = quantity,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteProduct(product: ProductEntity) {
        inventoryDao.deleteProduct(product)
    }
}
