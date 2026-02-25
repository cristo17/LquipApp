package com.carevalojesus.contactsapp.ui.screens

import androidx.compose.foundation.clickable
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
import com.carevalojesus.contactsapp.data.model.Equipo
import com.carevalojesus.contactsapp.ui.viewmodel.EquipoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EquiposScreen(
    viewModel: EquipoViewModel,
    onEquipoClick: (Int) -> Unit, // Callback para navegar a jugadores
    onAddEquipoClick: () -> Unit, // Callback para navegar a la pantalla de añadir
    onEditEquipoClick: (Int) -> Unit // Callback para navegar a la pantalla de editar
) {
    val equipos by viewModel.equipos.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Equipos") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddEquipoClick) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Equipo")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(equipos) { equipo ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEquipoClick(equipo.id) }
                        .padding(vertical = 8.dp, horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = equipo.nombre, modifier = Modifier.weight(1f))
                    IconButton(onClick = { onEditEquipoClick(equipo.id) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Editar Equipo")
                    }
                    IconButton(onClick = { viewModel.delete(equipo) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Borrar Equipo")
                    }
                }
                HorizontalDivider()
            }
        }
    }
}