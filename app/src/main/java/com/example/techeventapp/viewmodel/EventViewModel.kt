package com.example.techeventapp.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.techeventapp.data.EventEntity
import com.example.techeventapp.data.EventRepository
import com.example.techeventapp.data.TechEventDatabase
import com.example.techeventapp.data.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EventViewModel(application: Application) : AndroidViewModel(application) {

    private val userPreferences = UserPreferences(application)

    // Convertimos los flujos de DataStore en StateFlows válidos para el ViewModel
    val isDarkTheme = userPreferences.isDarkModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val isOfflineMode = userPreferences.isOfflineModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    // Variable para recordar qué evento tocamos
    var selectedEvent by mutableStateOf<EventEntity?>(null)

    private val db = TechEventDatabase.getDatabase(application)
    private val repository = EventRepository(db.eventDao())

    // Tu lista observable para las pantallas
    var eventsList = mutableStateListOf<EventEntity>()
        private set

    init {
        // Al arrancar, carga los datos desde Room
        fetchEvents()
    }

    // Funciones para guardar cambios en DataStore de forma asíncrona
    fun toggleTheme() {
        viewModelScope.launch {
            userPreferences.saveDarkMode(!isDarkTheme.value)
        }
    }

    fun toggleOfflineMode() {
        viewModelScope.launch {
            userPreferences.saveOfflineMode(!isOfflineMode.value)
        }
    }

    fun fetchEvents() {
        viewModelScope.launch {
            val dbEvents = repository.getEventsFromDb()
            if (dbEvents.isEmpty()) {
                val initialEvents = listOf(
                    EventEntity(
                        title = "Congreso Internacional de Inteligencia Artificial",
                        date = "23 - 24 septiembre 2026",
                        location = "Guadalajara, México",
                        imageUrl = "https://i.pinimg.com/1200x/9e/87/5b/9e875bd853736d2bd6ce8f9fdba0c17f.jpg",
                        isFavorite = false
                    ),
                    EventEntity(
                        title = "Cloud & DevOps Summit 2025",
                        date = "12 Junio 2026",
                        location = "Monterrey, México",
                        imageUrl = "https://i.pinimg.com/736x/44/93/77/449377fa38ce96cb739d3951c0fb7c38.jpg",
                        isFavorite = false
                    ),
                    EventEntity(
                        title = "Kotlin Conf México 2025",
                        date = "5 Julio 2026",
                        location = "Ciudad de México",
                        imageUrl = "https://i.pinimg.com/236x/8a/cb/a6/8acba6aae69f763d62475dc4b72d3187.jpg",
                        isFavorite = true
                    ),
                    EventEntity(
                        title = "CyberSecurity Latam 2025",
                        date = "18 - 19 Julio 2026",
                        location = "Bogotá, Colombia",
                        imageUrl = "https://i.pinimg.com/736x/68/6b/3c/686b3c9027690f898167fc21db361e81.jpg",
                        isFavorite = false
                    ),
                    EventEntity(
                        title = "Workshop: Android Compose Avanzado",
                        date = "2 Agosto 2026",
                        location = "Online",
                        imageUrl = "https://i.pinimg.com/736x/9c/7b/63/9c7b639a76ff775b1d0b89aceb8cebc2.jpg",
                        isFavorite = false
                    ),
                    EventEntity(
                        title = "Taller de Redes y Linux", // <- Le quité "UMA" para dejarlo como lo tenías tú
                        date = "15 Octubre 2026",
                        location = "Santa Ana, El Salvador",
                        imageUrl = "https://i.pinimg.com/736x/47/51/80/4751804a41f9b2dbb33fbdc0fbe7abaa.jpg",
                        isFavorite = false
                    )
                )

                // Guardamos en Room
                initialEvents.forEach { repository.insertEvent(it) }
                eventsList.addAll(initialEvents)
            } else {
                // Si ya existen, limpiamos la lista e introducimos los datos actualizados de Room
                eventsList.clear()
                eventsList.addAll(dbEvents)
            }
        }
    }

    fun toggleFavorite(event: EventEntity) {
        // 1. Invertimos el estado de favorito
        val updatedEvent = event.copy(isFavorite = !event.isFavorite)

        // 2. Modificamos la lista visual al instante
        val index = eventsList.indexOf(event)
        if (index != -1) {
            eventsList[index] = updatedEvent
        }

        // 3. Sincronizamos el cambio en Room en segundo plano
        viewModelScope.launch {
            try {
                repository.updateEvent(updatedEvent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}