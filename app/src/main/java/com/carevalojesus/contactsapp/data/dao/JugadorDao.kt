package com.carevalojesus.contactsapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.carevalojesus.contactsapp.data.model.Jugador
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDao {

    @Query("SELECT * FROM Jugador")
    fun getAll(): Flow<List<Jugador>>

    @Query("SELECT * FROM Jugador WHERE equipoId = :equipoId")
    fun getByEquipo(equipoId: Int): Flow<List<Jugador>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(jugador: Jugador)

    @Update
    suspend fun update(jugador: Jugador)

    @Delete
    suspend fun delete(jugador: Jugador)
}