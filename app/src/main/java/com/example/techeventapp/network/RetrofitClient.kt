package com.example.techeventapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Esta es la URL principal (la cambiaremos por la de tu servidor real después)
    private const val BASE_URL = "https://api.miproyectotechevent.com/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Convierte el JSON a código Kotlin
            .build()
            .create(ApiService::class.java)
    }
}