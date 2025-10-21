package com.example.jetpackcompose.AppLevelInstance

import android.app.Application
import android.util.Log
import com.example.jetpackcompose.Repository.Repository
import com.example.jetpackcompose.Room.Queries
import com.example.jetpackcompose.Screens.product_cache.model.ProductModel

import com.example.jetpackcompose.Room.ProductCacheModel

import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

@HiltAndroidApp
class App : Application() {
    @Inject
    lateinit var repository: Repository

    @Inject
    lateinit var dao: Queries

    private val TAG = "ERROR"
    override fun onCreate() {
        super.onCreate()
        CoroutineScope(Dispatchers.IO).launch {
            val response = repository.productCache()
            callApi(response)
        }

    }

    private fun callApi(response: Response<List<ProductModel>>) {
        dao.clearData()
        if (response.isSuccessful) {
            if (response.body() != null && response.code() == 200) {
                val result: List<ProductModel> = response.body()!!
                val finalProductList = mutableListOf<ProductCacheModel>()
                for (element in result) {
                    val productCacheModel = ProductCacheModel(
                        productId = element.id,
                        title = element.title,
                        price = element.price.toFloat(),
                        description = element.description,
                        category = element.category,
                        imageURI = element.image,
                        ratingCount = Math.round(element.rating.rate).toFloat(),
                        totalQuantity = element.rating.count
                    )
                    finalProductList.add(productCacheModel)
                }
                dao.insertProducts(finalProductList)
            } else {
                Log.d(TAG, response.message())
            }
        } else {
            Log.d(TAG, response.message())
        }
    }
}