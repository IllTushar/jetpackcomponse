package com.example.jetpackcompose.uipackage.Home.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcompose.repository.Repository
import com.example.jetpackcompose.uipackage.Home.model.product_model
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class product_view_model @Inject constructor(private val repository: Repository) : ViewModel() {
    val _productList = MutableLiveData<product_model>()
    val productList: LiveData<product_model> = _productList

    val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun productData() {
        viewModelScope.launch {
            val response = repository.productRepo()
            if (response.isSuccessful) {
                if (response.code() == 200) {
                    _productList.postValue(response.body())
                } else {
                    _error.postValue(response.message())
                }
            } else {
                _error.postValue(response.message())
            }
        }
    }


}