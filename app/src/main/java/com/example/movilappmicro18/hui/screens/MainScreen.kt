package com.example.movilappmicro18.hui.screens



import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector

data class ScreenItem(
    val title: String,
    val icon: ImageVector,
    val content: @Composable () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedIndex by remember { mutableStateOf(0) }

    val screens = listOf(
        ScreenItem("Flota", Icons.Filled.DirectionsBus) { FlotaScreen() },
        ScreenItem("Conductores", Icons.Filled.AccountCircle) { ConductoresScreen() },
        ScreenItem("Rutas", Icons.Filled.Map) { RutasScreen() },
        ScreenItem("Finanzas", Icons.Filled.AttachMoney) { FinanzasScreen() },
        ScreenItem("Dashboard", Icons.Filled.BarChart) { DashboardScreen() }
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(screens[selectedIndex].title) }
            )
        },
        bottomBar = {
            NavigationBar {
                screens.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) }
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            screens[selectedIndex].content()
        }
    }
}