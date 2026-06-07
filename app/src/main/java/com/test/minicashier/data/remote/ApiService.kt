package com.test.minicashier.data.remote

import com.test.minicashier.model.LoginRequest
import com.test.minicashier.model.LoginResponse
import com.test.minicashier.model.Product
import com.test.minicashier.model.User
import retrofit2.http.*

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/categories")
    suspend fun getCategories(): List<String>

    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): List<Product>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product

    @GET("users")
    suspend fun getAllUsers(): List<User>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}
