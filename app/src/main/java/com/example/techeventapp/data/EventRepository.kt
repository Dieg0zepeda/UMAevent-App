package com.example.techeventapp.data

class EventRepository(private val eventDao: EventDao) {

    // Obtener todos los eventos desde Room
    suspend fun getEventsFromDb(): List<EventEntity> {
        return eventDao.getAllEvents()
    }

    // Insertar un evento nuevo
    suspend fun insertEvent(event: EventEntity) {
        eventDao.insertEvent(event)
    }

    // Guardar los cambios de un evento (La de tu Favorito)
    suspend fun updateEvent(event: EventEntity) {
        eventDao.updateEvent(event)
    }
}