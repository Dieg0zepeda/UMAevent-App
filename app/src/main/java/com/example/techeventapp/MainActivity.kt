package com.example.techeventapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

// Si TechEventAppTheme o TechEventApp te salen en rojo después de pegar esto,
// pon el cursor sobre ellos y presiona Alt + Enter -> Import
import com.example.techeventapp.ui.theme.TechEventAppTheme

// import com.example.techeventapp.ui.TechEventApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: com.example.techeventapp.viewmodel.EventViewModel = androidx.lifecycle.viewmodel.compose.viewModel()

            val isDarkTheme by viewModel.isDarkTheme.collectAsState()

            TechEventAppTheme(darkTheme = isDarkTheme) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    com.example.techeventapp.ui.navigation.AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}

