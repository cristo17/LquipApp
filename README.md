# Equipos y Jugadores App

Esta es una aplicación para Android que permite gestionar una lista de equipos y los jugadores de cada uno. El proyecto se desarrolló para practicar los conceptos de desarrollo moderno en Android.

---

## Funcionalidades

*   **CRUD de Equipos:**
    *   Puedes **crear** nuevos equipos desde la pantalla principal.
    *   Puedes **ver** todos los equipos en una lista.
    *   Puedes **actualizar** el nombre de un equipo existente.
    *   Puedes **borrar** un equipo de la lista.

*   **CRUD de Jugadores:**
    *   Al pulsar en un equipo, puedes **ver** la lista de sus jugadores.
    *   Puedes **crear** nuevos jugadores para ese equipo.
    *   Puedes **actualizar** el nombre de un jugador.
    *   Puedes **borrar** un jugador de su equipo.

---

## Estructura del Proyecto

La aplicación está organizada siguiendo una arquitectura MVVM simple:

```
app/src/main/java/com/carevalojesus/contactsapp/
|
|-- MainActivity.kt                  # Punto de entrada de la app
|-- ContactsApplication.kt           # Clase Application y Fábrica de ViewModels
|
|-- data/
|   |-- model/
|   |   |-- Equipo.kt               # Entidad Equipo (tabla de la BD)
|   |   |-- Jugador.kt              # Entidad Jugador (tabla de la BD)
|   |-- dao/
|   |   |-- EquipoDao.kt            # Operaciones para la tabla Equipos
|   |   |-- JugadorDao.kt           # Operaciones para la tabla Jugadores
|   |-- database/
|   |   |-- ContactDatabase.kt      # Configuración de la base de datos
|   |-- Repository/
|       |-- EquipoRepository.kt     # Repositorio para los datos de Equipos
|       |-- JugadorRepository.kt    # Repositorio para los datos de Jugadores
|
|-- ui/
    |-- navigation/
    |   |-- AppNavigation.kt        # Define las rutas y la navegación de la app
    |-- screens/
    |   |-- EquiposScreen.kt        # Pantalla que muestra la lista de equipos
    |   |-- JugadoresScreen.kt      # Pantalla que muestra la lista de jugadores de un equipo
    |   |-- AddEquipoScreen.kt      # Pantalla para agregar un nuevo equipo
    |   |-- EditEquipoScreen.kt     # Pantalla para editar un equipo
    |   |-- AddJugadorScreen.kt     # Pantalla para agregar un nuevo jugador
    |   |-- EditJugadorScreen.kt    # Pantalla para editar un jugador
    |-- viewmodel/
        |-- EquipoViewModel.kt      # Lógica para las pantallas de Equipos
        |-- JugadorViewModel.kt     # Lógica para las pantallas de Jugadores
```

---

## Cómo Probarla

1.  Abre el proyecto en Android Studio.
2.  Espera a que se sincronicen las dependencias de Gradle.
3.  Pulsa el botón de **Run** (▶️) para instalar la app en tu teléfono o emulador.
