package com.example.jetpackcompose.repository

import com.example.jetpackcompose.Retrofit.ApiServices
import com.example.jetpackcompose.uipackage.Home.model.product_model
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Repository @Inject constructor(private val apiServices: ApiServices) {
    suspend fun productRepo(): Response<product_model> {
        return apiServices.products()
    }
}