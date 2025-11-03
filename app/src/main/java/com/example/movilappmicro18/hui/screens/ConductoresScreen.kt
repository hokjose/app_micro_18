package com.example.movilappmicro18.hui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Conductor(
    val nombre: String,
    val edad: Int,
    val licencia: String,
    val experiencia: Int,
    val ruta: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConductoresScreen() {
    val conductores = listOf(
        Conductor("Carlos Gómez", 35, "A-IIIB", 10, "Lima - Callao"),
        Conductor("Luis Fernández", 42, "A-IIB", 15, "Miraflores - Surco"),
        Conductor("José Ramírez", 29, "A-IIA", 6, "Comas - San Isidro"),
        Conductor("Pedro Salazar", 38, "A-IIIB", 12, "Chorrillos - La Molina"),
        Conductor("Juan Rojas", 45, "A-III", 18, "San Martín - Ate"),
        Conductor("Ricardo Torres", 33, "A-IIA", 8, "Lima - San Miguel"),
        Conductor("Hugo Chávez", 40, "A-IIIB", 14, "Los Olivos - Centro"),
        Conductor("Marco López", 28, "A-IIB", 5, "Villa El Salvador - San Borja"),
        Conductor("Fernando Díaz", 36, "A-IIIB", 11, "Surquillo - Lince"),
        Conductor("Daniel Quispe", 32, "A-IIA", 9, "Barranco - Miraflores"),
        Conductor("Miguel Castro", 47, "A-III", 20, "Rímac - San Martín"),
        Conductor("Sergio Vargas", 31, "A-IIA", 8, "La Victoria - San Luis"),
        Conductor("Jorge Herrera", 30, "A-IIA", 7, "Pueblo Libre - Magdalena"),
        Conductor("David Huamán", 39, "A-IIIB", 13, "Carabayllo - Cercado"),
        Conductor("Andrés Paredes", 34, "A-IIA", 9, "Breña - Jesús María"),
        Conductor("César Navarro", 41, "A-III", 16, "Independencia - Los Olivos"),
        Conductor("Rafael Ccanto", 29, "A-IIB", 6, "Surco - San Juan"),
        Conductor("Roberto León", 44, "A-III", 17, "Villa María - Chorrillos"),
        Conductor("Pablo Torres", 37, "A-IIIB", 10, "San Miguel - Callao"),
        Conductor("Óscar Vilca", 35, "A-IIA", 9, "Lima - Miraflores")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("🚌 Gestión de Flota", style = MaterialTheme.typography.headlineSmall) }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(conductores) { conductor ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = conductor.nombre,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Edad: ${conductor.edad} años")
                        Text("Licencia: ${conductor.licencia}")
                        Text("Experiencia: ${conductor.experiencia} años")
                        Text("Ruta: ${conductor.ruta}")
                    }
                }
            }
        }
    }
}