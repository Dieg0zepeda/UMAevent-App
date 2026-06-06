package com.example.techeventapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.techeventapp.ui.screens.CatalogScreen
import com.example.techeventapp.ui.screens.DetailScreen
import com.example.techeventapp.ui.screens.FavoritesScreen
import com.example.techeventapp.ui.screens.SettingsScreen
import com.example.techeventapp.viewmodel.EventViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun AppNavigation(viewModel: EventViewModel) {
    val navController = rememberNavController()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    NavHost(navController = navController, startDestination = "catalog") {

        // Ruta 1: El Catálogo
        composable("catalog") {
            CatalogScreen(
                events = viewModel.eventsList,
                isDarkTheme = isDarkTheme,
                onThemeToggle = { viewModel.toggleTheme() },
                onEventClick = { event ->
                    viewModel.selectedEvent = event // <--- Guardamos el evento
                    navController.navigate("detail") // <--- Y viajamos
                },
                onFavoriteToggle = { event -> viewModel.toggleFavorite(event) },
                onNavigateToFavorites = { navController.navigate("favorites")
                },
                onNavigateToSettings = { navController.navigate("settings") }
            )
        }


        // Ruta 2: Mis Favoritos
        composable("favorites") {
            FavoritesScreen(
                events = viewModel.eventsList,
                onBackClick = { navController.popBackStack() },
                onEventClick = { event ->
                    viewModel.selectedEvent = event
                    navController.navigate("detail")
                },
                onFavoriteToggle = { event -> viewModel.toggleFavorite(event) },
                // 👇 AQUÍ CONECTAMOS LOS NUEVOS BOTONES 👇
                onNavigateToCatalog = { navController.navigate("catalog") },
                onNavigateToSettings = { navController.navigate("settings") }
            )
        }

        // Ruta 3: El Detalle
        composable("detail") {
            // Revisamos que haya un evento seleccionado antes de mostrar la pantalla
            viewModel.selectedEvent?.let { event ->
                DetailScreen(
                    event = event, // <--- Le pasamos el evento a la pantalla
                    onBackClick = {
                        navController.popBackStack()
                        viewModel.selectedEvent = null

                    }
                )
            }
        }
        // Ruta 4: La Configuración
        composable("settings") {
            SettingsScreen(
                isDarkTheme = isDarkTheme,
                onThemeToggle = { viewModel.toggleTheme() },
                onNavigateToCatalog = {
                    // Navegamos al catálogo
                    navController.navigate("catalog") {
                        popUpTo("catalog") { inclusive = true }
                    }
                },
                onNavigateToFavorites = {
                    // Navegamos a favoritos
                    navController.navigate("favorites") {
                        popUpTo("catalog") { inclusive = false }
                    }
                }
            )
        }
    }
}