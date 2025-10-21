package com.example.jetpackcompose.Room

import android.app.Application
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ProductCacheModel::class], version = 1, exportSchema = true)
abstract class RoomDB : RoomDatabase() {
    abstract fun quires(): Queries

    companion object {
        @Volatile
        private var INSTANCE: RoomDB? = null


        // ✅ AFTER (CORRECT)
        fun provideDataBase(app: Application): RoomDB {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    app.applicationContext,
                    RoomDB::class.java,
                    "product_cache"
                ).build()
            }
        }
    }
}