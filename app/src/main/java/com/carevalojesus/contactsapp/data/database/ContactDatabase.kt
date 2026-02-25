package com.carevalojesus.contactsapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.carevalojesus.contactsapp.data.dao.EquipoDao
import com.carevalojesus.contactsapp.data.dao.JugadorDao
import com.carevalojesus.contactsapp.data.model.Equipo
import com.carevalojesus.contactsapp.data.model.Jugador

@Database(entities = [Equipo::class, Jugador::class], version = 5, exportSchema = false)
abstract class ContactDatabase : RoomDatabase() {

    abstract fun equipoDao(): EquipoDao
    abstract fun jugadorDao(): JugadorDao

    companion object {
        @Volatile
        private var INSTANCE: ContactDatabase? = null

        fun getDatabase(context: Context): ContactDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ContactDatabase::class.java,
                    "equipos_database" // Renamed database file
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
