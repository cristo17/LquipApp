package com.carevalojesus.contactsapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carevalojesus.contactsapp.data.Repository.JugadorRepository
import com.carevalojesus.contactsapp.data.model.Jugador
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JugadorViewModel(private val repository: JugadorRepository) : ViewModel() {

    private val _jugadores = MutableStateFlow<List<Jugador>>(emptyList())
    val jugadores: StateFlow<List<Jugador>> = _jugadores.asStateFlow()

    fun loadJugadores(equipoId: Int) {
        viewModelScope.launch {
            repository.getByEquipo(equipoId).collect {
                _jugadores.value = it
            }
        }
    }

    fun insert(jugador: Jugador) = viewModelScope.launch {
        repository.insert(jugador)
    }

    fun update(jugador: Jugador) = viewModelScope.launch {
        repository.update(jugador)
    }

    fun delete(jugador: Jugador) = viewModelScope.launch {
        repository.delete(jugador)
    }
}