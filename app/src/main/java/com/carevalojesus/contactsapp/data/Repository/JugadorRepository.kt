package com.carevalojesus.contactsapp.data.Repository

import com.carevalojesus.contactsapp.data.dao.JugadorDao
import com.carevalojesus.contactsapp.data.model.Jugador
import kotlinx.coroutines.flow.Flow

class JugadorRepository(private val dao: JugadorDao) {
    fun getAll(): Flow<List<Jugador>> = dao.getAll()
    fun getByEquipo(equipoId: Int): Flow<List<Jugador>> = dao.getByEquipo(equipoId)
    suspend fun insert(jugador: Jugador) = dao.insert(jugador)
    suspend fun update(jugador: Jugador) = dao.update(jugador)
    suspend fun delete(jugador: Jugador) = dao.delete(jugador)
}