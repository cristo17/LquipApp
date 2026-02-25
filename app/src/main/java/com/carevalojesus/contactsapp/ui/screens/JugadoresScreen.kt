package com.carevalojesus.contactsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.carevalojesus.contactsapp.ui.viewmodel.JugadorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JugadoresScreen(
    viewModel: JugadorViewModel,
    equipoId: Int,
    onAddJugadorClick: () -> Unit,
    onEditJugadorClick: (Int) -> Unit // Callback para navegar a la pantalla de editar jugador
) {
    LaunchedEffect(equipoId) {
        viewModel.loadJugadores(equipoId)
    }

    val jugadores by viewModel.jugadores.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Jugadores") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddJugadorClick) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Jugador")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(jugadores) { jugador ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = jugador.nombre, modifier = Modifier.weight(1f))
                    IconButton(onClick = { onEditJugadorClick(jugador.id) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Editar Jugador")
                    }
                    IconButton(onClick = { viewModel.delete(jugador) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Borrar Jugador")
                    }
                }
                HorizontalDivider()
            }
        }
    }
}