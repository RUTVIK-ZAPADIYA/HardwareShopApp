package com.hardwareshop.app.network

import com.hardwareshop.app.network.ProductRequest
import com.hardwareshop.app.network.StatsResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class NetworkManager {
    
    private val apiService: ApiService
    
    init {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(NetworkConfig.CONNECTION_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .build()
        
        val retrofit = Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        apiService = retrofit.create(ApiService::class.java)
    }
    
    suspend fun getProducts(): Response<ApiResponse<List<com.hardwareshop.app.models.Product>>> {
        return apiService.getProducts()
    }
    
    suspend fun addProduct(product: ProductRequest): Response<ApiResponse<com.hardwareshop.app.models.Product>> {
        return apiService.addProduct(product)
    }
    
    suspend fun updateProduct(id: Int, product: ProductRequest): Response<ApiResponse<com.hardwareshop.app.models.Product>> {
        return apiService.updateProduct(id, product)
    }
    
    suspend fun deleteProduct(id: Int): Response<ApiResponse<String>> {
        return apiService.deleteProduct(id)
    }
    
    suspend fun searchProducts(query: String, category: String?): Response<ApiResponse<List<com.hardwareshop.app.models.Product>>> {
        return apiService.searchProducts(query, category)
    }
    
    suspend fun getStats(): Response<ApiResponse<StatsResponse>> {
        return apiService.getStats()
    }
    
    companion object {
        @Volatile
        private var INSTANCE: NetworkManager? = null
        
        fun getInstance(): NetworkManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: NetworkManager().also { INSTANCE = it }
            }
        }
    }
}
