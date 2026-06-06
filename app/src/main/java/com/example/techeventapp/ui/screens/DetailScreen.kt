package com.example.techeventapp.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.techeventapp.R
import com.example.techeventapp.data.EventEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    event: EventEntity,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    // Mapeamos el nombre del lugar según el evento
    val venueName = when (event.title) {
        "Congreso Internacional de Inteligencia Artificial" -> "Expo Guadalajara"
        "Cloud & DevOps Summit 2025" -> "Cintermex"
        "Kotlin Conf México 2025" -> "Centro Citibanamex"
        "CyberSecurity Latam 2025" -> "Ágora Bogotá"
        "Workshop: Android Compose Avanzado" -> "Plataforma Virtual"
        else -> "Centro de Convenciones"
    }

    // Mapeamos la calle y código postal exactos
    val detailedAddress = when (event.title) {
        "Congreso Internacional de Inteligencia Artificial" -> "Av. Mariano Otero 1499,\nVerde Valle, 44550\nGuadalajara, Jal., México"
        "Cloud & DevOps Summit 2025" -> "Av. Fundidora 501,\nObrera, 64010\nMonterrey, N.L., México"
        "Kotlin Conf México 2025" -> "Av. del Conscripto 311,\nLomas de Sotelo, 11200\nCiudad de México, México"
        "CyberSecurity Latam 2025" -> "Cl. 24 #38-47,\nTeusaquillo, 111321\nBogotá, Colombia"
        "Workshop: Android Compose Avanzado" -> "El enlace de acceso se enviará a tu correo."
        else -> event.location
    }

    // Usamos Box para poder poner la tarjeta blanca "encima" de la imagen de fondo
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // 1. LA IMAGEN DE FONDO EN LA PARTE SUPERIOR (Banner gigante)
        AsyncImage(
            model = event.imageUrl,
            contentDescription = "Fondo del evento",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        )

        // 2. LOS BOTONES DE ARRIBA (Atrás, Compartir, Corazón)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp, start = 8.dp, end = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Atrás", tint = Color.White)
            }
            Row {
                // 👇 BOTÓN DE COMPARTIR FUNCIONAL 👇
                IconButton(onClick = {
                    val shareText = "¡Checa este evento técnico! ${event.title} - Fecha: ${event.date}"
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, shareText)
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, null)
                    context.startActivity(shareIntent)
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Compartir", tint = Color.White)
                }

                IconButton(onClick = { /* Acción Favorito */ }) {
                    Icon(Icons.Default.Favorite, contentDescription = "Favorito", tint = Color.Red)
                }
            }
        }
        // 3. LA TARJETA CON EL CONTENIDO (Scrollable)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 240.dp) // Empujamos la tarjeta hacia abajo para que se vea la imagen
                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)) // Bordes redondeados superiores
                .background(MaterialTheme.colorScheme.surface)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Título Principal
            Text(
                text = event.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 30.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Fecha y Ubicación
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.DateRange,
                    contentDescription = "Fecha",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Gray
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = event.date, fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.width(16.dp))

                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Ubicación",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Gray
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = event.location, fontSize = 14.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Chip de "Cupos Disponibles"
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFE8F5E9) // Fondo verde clarito
            ) {
                Text(
                    text = "Cupos Disponibles",
                    color = Color(0xFF2E7D32), // Texto verde oscuro
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // SECCIÓN: DESCRIPCIÓN
            SectionTitle("Descripción")

            // Creamos un mapa dinámico según el evento
            val descriptionText = when (event.title) {
                "Congreso Internacional de Inteligencia Artificial" ->
                    "Explora los avances más recientes en IA generativa y redes neuronales. Un espacio para conectar con expertos de Google y NVIDIA sobre el futuro del aprendizaje automático."
                "Cloud & DevOps Summit 2025" ->
                    "Domina la nube con talleres prácticos sobre Kubernetes, Docker y CI/CD. Aprende a escalar infraestructuras modernas de manera segura y eficiente."
                "Kotlin Conf México 2025" ->
                    "El encuentro oficial para desarrolladores Kotlin. Ven a descubrir lo último en Jetpack Compose, desarrollo Multiplatform y trucos para optimizar tu código Android."
                "CyberSecurity Latam 2025" ->
                    "Sumérgete en el mundo del hacking ético y la defensa digital. Analizaremos las vulnerabilidades más críticas de 2025 y cómo proteger infraestructuras críticas."
                "Workshop: Android Compose Avanzado" ->
                    "Taller intensivo 100% práctico. Aprende a crear animaciones complejas, estados personalizados y arquitecturas robustas usando lo último de Jetpack Compose."
                "Taller de Redes y Linux UMA" ->
                    "Aprende desde cero la configuración de servidores Linux y la administración de redes locales. Ideal para fortalecer tus bases en sistemas operativos y conectividad."
                else -> "Evento exclusivo enfocado en la innovación tecnológica y el desarrollo profesional."
            }

            Text(
                text = descriptionText,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // SECCIÓN: PONENTES
            SectionTitle("Ponentes")
            SpeakerRow(
                "https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?w=150",
                "Dra. Ana Torres",
                "Investigadora en IA, Google"
            )
            Spacer(modifier = Modifier.height(12.dp))
            SpeakerRow(
                "https://images.unsplash.com/photo-1560250097-0b93528c311a?w=150",
                "Dr. Luis Hernández",
                "CTO en NeuralSoft"
            )
            Spacer(modifier = Modifier.height(12.dp))
            SpeakerRow(
                "https://images.unsplash.com/photo-1580489944761-15a19d654956?w=150",
                "Mtra. Sofía Ramírez",
                "Data Scientist, NVIDIA"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // SECCIÓN: AGENDA
            SectionTitle("Agenda")
            AgendaItem("09:00", "Registro y bienvenida")
            AgendaItem("10:00", "IA Generativa: El futuro es ahora – Dra. Ana Torres")
            AgendaItem("11:30", "Coffee Break")
            AgendaItem("12:00", "Ética y regulación en IA – Dr. Luis Hernández")
            AgendaItem("13:30", "Networking Lunch")

            Text(
                text = "Ver agenda completa",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )

            // SECCIÓN: LUGAR (Súper Dinámico con imágenes locales protegidas)
            if (venueName != "Plataforma Virtual") {
                SectionTitle("Lugar")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            RoundedCornerShape(12.dp)
                        )
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            try {
                                // Intento 1: Abrir aplicación de Mapas
                                val uri = Uri.parse("geo:0,0?q=${Uri.encode(event.location)}")
                                val intent = Intent(Intent.ACTION_VIEW, uri)
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                try {
                                    // Intento 2: Abrir navegador con URL oficial de Maps
                                    val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(event.location)}")
                                    val webIntent = Intent(Intent.ACTION_VIEW, webUri)
                                    webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    context.startActivity(webIntent)
                                } catch (e2: Exception) {
                                    // Si no hay navegador ni mapas, evitamos que crashee
                                }
                            }
                        }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Seleccionamos la imagen correcta según el evento
                    val mapImageRes = when (event.title) {
                        "Congreso Internacional de Inteligencia Artificial" -> R.drawable.mapa_guadalajara
                        "Cloud & DevOps Summit 2025" -> R.drawable.mapa_monterrey
                        "Kotlin Conf México 2025" -> R.drawable.mapa_cdmx
                        "CyberSecurity Latam 2025" -> R.drawable.mapa_bogota
                        "Taller de Redes y Linux" -> R.drawable.mapa_santaana
                        else -> R.drawable.mapa_santaana// Por defecto
                    }

                    // 👇 Usamos AsyncImage de Coil para evitar OutOfMemory Errors 👇
                    AsyncImage(
                        model = mapImageRes,
                        contentDescription = "Mapa de ${event.location}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = venueName,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = detailedAddress,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Toca para ver en Maps 📍",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                // Diseño alternativo si el evento es Online
                SectionTitle("Lugar")
                Text(
                    text = "💻 Evento 100% Online.\n$detailedAddress",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ==========================================
// COMPONENTES AUXILIARES (Ya ordenados afuera de la función principal)
// ==========================================

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = MaterialTheme.colorScheme.primary,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun SpeakerRow(imageUrl: String, name: String, role: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        AsyncImage(
            model = imageUrl,
            contentDescription = name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(text = role, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun AgendaItem(time: String, description: String) {
    Row(
        modifier = Modifier.padding(bottom = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = time,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.width(50.dp)
        )
        Text(
            text = description,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}