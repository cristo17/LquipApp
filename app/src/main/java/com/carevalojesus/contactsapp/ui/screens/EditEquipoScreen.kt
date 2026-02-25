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
import com.carevalojesus.contactsapp.data.model.Equipo
import com.carevalojesus.contactsapp.ui.viewmodel.EquipoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditEquipoScreen(
    viewModel: EquipoViewModel,
    navController: NavController,
    equipoId: Int
) {
    var nombre by remember { mutableStateOf("") }
    val equipos by viewModel.equipos.collectAsState()

    // Busca el equipo actual y establece el nombre inicial en el campo de texto.
    LaunchedEffect(equipos) {
        val equipo = equipos.find { it.id == equipoId }
        if (nombre.isEmpty()) { // Solo se establece una vez para no sobrescribir la edición del usuario.
            equipo?.let {
                nombre = it.nombre
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Editar Equipo") })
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
                label = { Text("Nombre del Equipo") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        val equipoActualizado = Equipo(id = equipoId, nombre = nombre)
                        viewModel.update(equipoActualizado)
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