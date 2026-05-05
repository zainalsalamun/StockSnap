package com.stocksnap.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ProductEntity::class, ScanHistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class StockSnapDatabase : RoomDatabase() {
    abstract fun inventoryDao(): InventoryDao

    companion object {
        @Volatile
        private var instance: StockSnapDatabase? = null

        fun getInstance(context: Context): StockSnapDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    StockSnapDatabase::class.java,
                    "stocksnap.db"
                ).build().also { instance = it }
            }
        }
    }
}
