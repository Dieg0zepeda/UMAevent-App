package com.example.techeventapp.network

import com.example.techeventapp.data.EventEntity // Asegúrate de que el import coincida con la ruta de tu entidad
import retrofit2.http.GET

interface ApiService {
    // Aquí definimos el endpoint del cual se descargará el JSON.
    // Usaremos uno de prueba mientras conectamos tu base de datos real.
    @GET("eventos")
    suspend fun getEvents(): List<EventEntity>
}