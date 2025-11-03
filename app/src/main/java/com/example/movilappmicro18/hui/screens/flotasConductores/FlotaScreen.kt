package com.example.movilappmicro18.hui.screens.flotasConductores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

data class Vehiculo(
    val id: Int,
    val placa: String,
    val modelo: String,
    val conductor: String,
    val estado: String,

)

class FlotaViewModel : androidx.lifecycle.ViewModel() {
    var vehiculos = mutableStateListOf<Vehiculo>()
        private set

    fun agregarVehiculo(placa: String, modelo: String, conductor: String, estado: String ) {
        val nuevo = Vehiculo(
            id = if (vehiculos.isEmpty()) 1 else vehiculos.maxOf { it.id } + 1,
            placa = placa,
            modelo = modelo,
            conductor = conductor,
            estado = estado,
        )
        vehiculos.add(nuevo)
    }

    fun eliminarVehiculo(id: Int) {
        vehiculos.removeAll { it.id == id }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlotaScreen(viewModel: FlotaViewModel = viewModel()) {
    var placa by remember { mutableStateOf("") }
    var modelo by remember { mutableStateOf("") }
    var conductor by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("Activo") }


    val azulPrimario = Color(0xFF0099FF)
    val azulOscuro = Color(0xFF003366)
    val fondoClaro = Color(0xFFF4F7FB)

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(
                        Brush.horizontalGradient(listOf(azulPrimario, azulOscuro))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Registro de Unidades",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .background(fondoClaro)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // 🚍 Formulario
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Agregar nueva unidad", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = azulOscuro)

                    OutlinedTextField(value = placa, onValueChange = { placa = it }, label = { Text("Placa") })
                    OutlinedTextField(value = modelo, onValueChange = { modelo = it }, label = { Text("Modelo") })
                    OutlinedTextField(value = conductor, onValueChange = { conductor = it }, label = { Text("Conductor") })

                    // Estado y ubicación
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ExposedDropdownMenuBox(
                            expanded = false,
                            onExpandedChange = {}
                        ) {
                            OutlinedTextField(
                                value = estado,
                                onValueChange = { estado = it },
                                label = { Text("Estado") },
                                modifier = Modifier.weight(1f)
                            )
                        }


                    }

                    Button(
                        onClick = {
                            if (placa.isNotBlank() && modelo.isNotBlank() && conductor.isNotBlank()) {
                                viewModel.agregarVehiculo(placa, modelo, conductor, estado )
                                placa = ""
                                modelo = ""
                                conductor = ""
                                estado = "Activo"

                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = azulPrimario)
                    ) {
                        Icon(Icons.Default.DirectionsBus, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Guardar Unidad", color = Color.White)
                    }
                }
            }

            Divider(thickness = 1.dp, color = Color(0xFFCCCCCC))

            // 📋 Lista dinámica
            Text(
                "Unidades registradas (${viewModel.vehiculos.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = azulOscuro
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = viewModel.vehiculos,
                    key = { it.id } // 🔹 asegura estabilidad del estado
                ) { vehiculo ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(3.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "🚌 ${vehiculo.modelo}",
                                    fontWeight = FontWeight.Bold,
                                    color = azulPrimario
                                )
                                Text("Placa: ${vehiculo.placa}", color = Color.DarkGray, fontSize = MaterialTheme.typography.bodyMedium.fontSize)
                                Text("Conductor: ${vehiculo.conductor}", color = Color.DarkGray)
                                Text(
                                    "Estado: ${vehiculo.estado}",
                                    color = if (vehiculo.estado == "Activo") Color(0xFF00C896) else Color.Red,
                                    fontWeight = FontWeight.SemiBold
                                )

                            }

                            IconButton(
                                onClick = { viewModel.eliminarVehiculo(vehiculo.id) },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = Color.Red
                                )
                            }
                        }
                    }
                }
            }


        }
    }
}