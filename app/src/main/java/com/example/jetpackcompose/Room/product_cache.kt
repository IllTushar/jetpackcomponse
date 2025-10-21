package com.example.jetpackcompose.Room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "product_cache")
data class ProductCacheModel(
    @PrimaryKey
    val productId: Int = 0,
    val title: String = "",
    val price: Float = 0.0F,
    val description: String = "",
    val category: String = "",
    val imageURI: String = "",
    val ratingCount: Float = 0.0F,
    val totalQuantity: Int = 0,
)

