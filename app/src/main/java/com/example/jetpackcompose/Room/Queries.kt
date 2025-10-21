package com.example.jetpackcompose.Room

import androidx.room.Dao
import androidx.room.*

@Dao
interface Queries {

    @Query("DELETE FROM product_cache")
    fun clearData()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProducts(products: List<ProductCacheModel>)


}