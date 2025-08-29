package com.hardwareshop.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hardwareshop.app.models.Product
import com.hardwareshop.app.network.ApiService
import com.hardwareshop.app.network.NetworkManager
import com.hardwareshop.app.network.ProductRequest
import com.hardwareshop.app.network.StatsResponse
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    
    private val networkManager = NetworkManager()
    
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    private val _stats = MutableLiveData<StatsResponse?>()
    val stats: LiveData<StatsResponse?> = _stats
    
    fun loadProducts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val response = networkManager.getProducts()
                if (response.isSuccessful && response.body()?.success == true) {
                    _products.value = response.body()?.products ?: emptyList()
                    loadStats()
                } else {
                    _error.value = response.body()?.error ?: "Failed to load products"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun addProduct(name: String, description: String, price: Double, quantity: Int, category: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val productRequest = ProductRequest(name, description, price, quantity, category)
                val response = networkManager.addProduct(productRequest)
                
                if (response.isSuccessful && response.body()?.success == true) {
                    // Reload products after successful addition
                    loadProducts()
                } else {
                    _error.value = response.body()?.error ?: "Failed to add product"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun updateProduct(id: Int, name: String, description: String, price: Double, quantity: Int, category: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val productRequest = ProductRequest(name, description, price, quantity, category)
                val response = networkManager.updateProduct(id, productRequest)
                
                if (response.isSuccessful && response.body()?.success == true) {
                    // Reload products after successful update
                    loadProducts()
                } else {
                    _error.value = response.body()?.error ?: "Failed to update product"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val response = networkManager.deleteProduct(id)
                
                if (response.isSuccessful && response.body()?.success == true) {
                    // Reload products after successful deletion
                    loadProducts()
                } else {
                    _error.value = response.body()?.error ?: "Failed to delete product"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun searchProducts(query: String, category: String? = null) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val response = networkManager.searchProducts(query, category)
                if (response.isSuccessful && response.body()?.success == true) {
                    _products.value = response.body()?.products ?: emptyList()
                } else {
                    _error.value = response.body()?.error ?: "Failed to search products"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    private fun loadStats() {
        viewModelScope.launch {
            try {
                val response = networkManager.getStats()
                if (response.isSuccessful && response.body()?.success == true) {
                    _stats.value = response.body()?.stats
                }
            } catch (e: Exception) {
                // Stats loading failure shouldn't block the main flow
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}
