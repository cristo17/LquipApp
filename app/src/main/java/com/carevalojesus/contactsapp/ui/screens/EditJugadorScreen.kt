package com.carevalojesus.contactsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.carevalojesus.contactsapp.data.model.Jugador
import com.carevalojesus.contactsapp.ui.viewmodel.JugadorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditJugadorScreen(
    viewModel: JugadorViewModel,
    navController: NavController,
    jugadorId: Int,
    equipoId: Int
) {
    var nombre by remember { mutableStateOf("") }
    val jugadores by viewModel.jugadores.collectAsState()

    // Busca el jugador actual y establece el nombre inicial en el campo de texto.
    LaunchedEffect(jugadores) {
        val jugador = jugadores.find { it.id == jugadorId }
        if (nombre.isEmpty()) { // Solo se establece una vez para no sobrescribir la edición del usuario.
            jugador?.let {
                nombre = it.nombre
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Editar Jugador") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del Jugador") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        val jugadorActualizado = Jugador(id = jugadorId, nombre = nombre, equipoId = equipoId)
                        viewModel.update(jugadorActualizado)
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Cambios")
            }
        }
    }
}