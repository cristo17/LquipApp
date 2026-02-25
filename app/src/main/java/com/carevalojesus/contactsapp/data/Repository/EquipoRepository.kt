package com.carevalojesus.contactsapp.data.Repository

import com.carevalojesus.contactsapp.data.dao.EquipoDao
import com.carevalojesus.contactsapp.data.model.Equipo
import kotlinx.coroutines.flow.Flow

class EquipoRepository(private val dao: EquipoDao) {
    fun getAll(): Flow<List<Equipo>> = dao.getAll()
    suspend fun insert(equipo: Equipo) = dao.insert(equipo)
    suspend fun update(equipo: Equipo) = dao.update(equipo)
    suspend fun delete(equipo: Equipo) = dao.delete(equipo)
}