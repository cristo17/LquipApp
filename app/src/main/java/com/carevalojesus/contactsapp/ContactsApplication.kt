package com.carevalojesus.contactsapp

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.carevalojesus.contactsapp.data.Repository.EquipoRepository
import com.carevalojesus.contactsapp.data.Repository.JugadorRepository
import com.carevalojesus.contactsapp.data.database.ContactDatabase
import com.carevalojesus.contactsapp.ui.viewmodel.EquipoViewModel
import com.carevalojesus.contactsapp.ui.viewmodel.JugadorViewModel

class ContactsApplication : Application() {
    val database: ContactDatabase by lazy { ContactDatabase.getDatabase(this) }
}

object AppViewModelProvider {
    val Factory: ViewModelProvider.Factory = viewModelFactory {
        initializer {
            val application = this.contactsApplication()
            val equipoRepository = EquipoRepository(application.database.equipoDao())
            EquipoViewModel(equipoRepository)
        }

        initializer {
            val application = this.contactsApplication()
            val jugadorRepository = JugadorRepository(application.database.jugadorDao())
            JugadorViewModel(jugadorRepository)
        }
    }
}

fun CreationExtras.contactsApplication(): ContactsApplication = 
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ContactsApplication)