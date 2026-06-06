package com.example.techeventapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface EventDao {
    // Buscar todos los eventos
    @Query("SELECT * FROM events")
    suspend fun getAllEvents(): List<EventEntity>

    // Insertar un evento
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: EventEntity)

    // Actualizar un evento (Esta es la que usamos para el Favorito)
    @Update
    suspend fun updateEvent(event: EventEntity)

    // Borrar todo (si la tenías)
    @Query("DELETE FROM events")
    suspend fun deleteAllEvents()
}