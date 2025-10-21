package com.example.jetpackcompose.Network

import com.example.jetpackcompose.Screens.product_cache.model.ProductModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getAllProduct(): Response<List<ProductModel>>
}