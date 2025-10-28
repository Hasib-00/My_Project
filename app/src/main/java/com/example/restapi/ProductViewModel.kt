package com.example.restapi
import Product
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    init { fetchProducts() }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                val result = ApiClient.apiService.getProducts()
                _products.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
                _products.postValue(emptyList())
            }
        }
    }
}
