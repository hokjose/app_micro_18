package com.example.movilappmicro18.hui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.movilappmicro18.hui.screens.flotasConductores.FlotaScreen

data class ScreenItem(
    val title: String,
    val icon: ImageVector,
    val content: @Composable () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    var selectedIndex by remember { mutableStateOf(0) }

    // 🎨 Paleta moderna (azul tech)
    val azulPrimario = Color(0xFF0099FF)
    val azulOscuro = Color(0xFF003366)
    val fondoClaro = Color(0xFFF4F7FB)

    // 🧭 Lista de pantallas
    val screens = listOf(
        ScreenItem("Flota", Icons.Filled.DirectionsBus) { FlotaScreen() },
        ScreenItem("Conductores", Icons.Filled.AccountCircle) { ConductoresScreen() },
        ScreenItem("Rutas", Icons.Filled.Map) { RutasScreen() },
        ScreenItem("Finanzas", Icons.Filled.AttachMoney) { FinanzasScreen() },
        ScreenItem("Dashboard", Icons.Filled.BarChart) { DashboardScreen() }
    )

    Scaffold(
        // 🔷 Barra superior con degradado azul
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(azulPrimario, azulOscuro)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = screens[selectedIndex].title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },

        // ⚙️ Barra inferior estilizada
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier.shadow(4.dp)
            ) {
                screens.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = {
                            Icon(
                                item.icon,
                                contentDescription = item.title,
                                tint = if (selectedIndex == index) azulPrimario else Color.Gray
                            )
                        },
                        label = {
                            Text(
                                item.title,
                                color = if (selectedIndex == index) azulPrimario else Color.Gray,
                                fontWeight = if (selectedIndex == index) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }
        }
    ) { padding ->
        // 🧱 Fondo con color suave
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(fondoClaro),
            contentAlignment = Alignment.Center
        ) {
            screens[selectedIndex].content()
        }
    }
}