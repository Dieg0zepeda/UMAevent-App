package com.example.techeventapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.techeventapp.data.EventEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    events: List<EventEntity>,
    onBackClick: () -> Unit,
    onEventClick: (EventEntity) -> Unit,
    onFavoriteToggle: (EventEntity) -> Unit,
    onNavigateToCatalog: () -> Unit,      // <--- Agrega esto
    onNavigateToSettings: () -> Unit     // <--- Agrega esto
) {
    // Filtramos solo los que son favoritos
    val favoriteEvents = events.filter { it.isFavorite }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                // Botón Eventos
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToCatalog,
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Eventos") },
                    label = { Text("Eventos") }
                )
                // Botón Favoritos
                NavigationBarItem(
                    selected = true, // Estamos en favoritos
                    onClick = { /* Ya estamos aquí */ },
                    icon = { Icon(Icons.Default.FavoriteBorder, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") }
                )
                // Botón Configuración
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToSettings,
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Configuración") },
                    label = { Text("Configuración") }
                )
            }
        }
    ) { paddingValues ->
        // Aquí adentro va tu LazyColumn que muestra la lista de favoritos
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues), // ¡Esto es clave para que no se oculte tras la barra!
            contentPadding = PaddingValues(16.dp)
        ) {
            items(favoriteEvents) { event ->
                EventCard(
                    event = event,
                    onClick = { onEventClick(event) },
                    onFavoriteClick = { onFavoriteToggle(event) }
                )
            }
        }
    }
}