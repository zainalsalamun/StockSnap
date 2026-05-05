package com.stocksnap.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryDao {
    @Query("SELECT * FROM products ORDER BY updatedAt DESC")
    fun observeProductsNewest(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products ORDER BY name COLLATE NOCASE ASC")
    fun observeProductsByName(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    fun observeProduct(id: Long): Flow<ProductEntity?>

    @Query("SELECT * FROM products WHERE barcode = :barcode LIMIT 1")
    suspend fun getProductByBarcode(barcode: String): ProductEntity?

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM products")
    fun observeTotalItems(): Flow<Int>

    @Query("SELECT COUNT(*) FROM products")
    fun observeTotalProducts(): Flow<Int>

    @Query("SELECT * FROM scan_history WHERE productId = :productId ORDER BY scannedAt DESC")
    fun observeHistory(productId: Long): Flow<List<ScanHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertProduct(product: ProductEntity): Long

    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Insert
    suspend fun insertHistory(history: ScanHistoryEntity)
}
