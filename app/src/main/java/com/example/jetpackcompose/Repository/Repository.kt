package com.example.jetpackcompose.Repository

import com.example.jetpackcompose.Network.ApiService
import com.example.jetpackcompose.Screens.product_cache.model.ProductModel
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class Repository @Inject constructor(private val api: ApiService) {

    suspend fun productCache(): Response<List<ProductModel>> {
        return api.getAllProduct()
    }
}