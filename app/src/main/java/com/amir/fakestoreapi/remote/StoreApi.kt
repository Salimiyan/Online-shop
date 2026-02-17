package com.amir.fakestoreapi.remote

import com.amir.fakestoreapi.model.LoginResponse
import com.amir.fakestoreapi.model.Product
import com.amir.fakestoreapi.model.UserPass
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface StoreApi {
    @GET("products")
    suspend fun getAllProduct(): List<Product>

    @GET("products/categories")
    suspend fun getAllCategories(): List<String>

    @POST("auth/login")
    suspend fun login(@Body userPass: UserPass): LoginResponse

    @GET("products/category/{cat}")
    suspend fun getInCategory(@Path("cat") cat: String): List<Product>?

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: String): Product
}