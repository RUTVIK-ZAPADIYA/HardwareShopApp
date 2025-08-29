package com.hardwareshop.app.network

import com.hardwareshop.app.models.Product
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    @GET("products")
    suspend fun getProducts(): Response<ApiResponse<List<Product>>>
    
    @POST("products")
    suspend fun addProduct(@Body product: ProductRequest): Response<ApiResponse<Product>>
    
    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body product: ProductRequest
    ): Response<ApiResponse<Product>>
    
    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): Response<ApiResponse<String>>
    
    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") query: String? = null,
        @Query("category") category: String? = null
    ): Response<ApiResponse<List<Product>>>
    
    @GET("stats")
    suspend fun getStats(): Response<ApiResponse<StatsResponse>>
}

// Data classes for API requests and responses
data class ProductRequest(
    val name: String,
    val description: String = "",
    val price: Double,
    val quantity: Int = 0,
    val category: String = "General"
)

data class ApiResponse<T>(
    val success: Boolean,
    val message: String? = null,
    val products: T? = null,
    val product: T? = null,
    val stats: T? = null,
    val error: String? = null
)

data class StatsResponse(
    val total_products: Int,
    val total_inventory_value: Double,
    val categories: List<CategoryCount>
)

data class CategoryCount(
    val name: String,
    val count: Int
)
