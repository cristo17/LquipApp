package com.carevalojesus.contactsapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.carevalojesus.contactsapp.AppViewModelProvider
import com.carevalojesus.contactsapp.ui.screens.*
import com.carevalojesus.contactsapp.ui.viewmodel.EquipoViewModel
import com.carevalojesus.contactsapp.ui.viewmodel.JugadorViewModel

sealed class Screen(val route: String) {
    object Equipos : Screen("equipos")
    object AddEquipo : Screen("add_equipo")
    object EditEquipo : Screen("edit_equipo/{equipoId}") {
        fun createRoute(equipoId: Int) = "edit_equipo/$equipoId"
    }
    object Jugadores : Screen("jugadores/{equipoId}") {
        fun createRoute(equipoId: Int) = "jugadores/$equipoId"
    }
    object AddJugador : Screen("add_jugador/{equipoId}") {
        fun createRoute(equipoId: Int) = "add_jugador/$equipoId"
    }
    object EditJugador : Screen("edit_jugador/{jugadorId}/{equipoId}") {
        fun createRoute(jugadorId: Int, equipoId: Int) = "edit_jugador/$jugadorId/$equipoId"
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Equipos.route) {
        composable(Screen.Equipos.route) {
            val equipoViewModel: EquipoViewModel = viewModel(factory = AppViewModelProvider.Factory)
            EquiposScreen(
                viewModel = equipoViewModel,
                onEquipoClick = { equipoId -> navController.navigate(Screen.Jugadores.createRoute(equipoId)) },
                onAddEquipoClick = { navController.navigate(Screen.AddEquipo.route) },
                onEditEquipoClick = { equipoId -> navController.navigate(Screen.EditEquipo.createRoute(equipoId)) }
            )
        }
        composable(Screen.AddEquipo.route) {
            val equipoViewModel: EquipoViewModel = viewModel(factory = AppViewModelProvider.Factory)
            AddEquipoScreen(viewModel = equipoViewModel, navController = navController)
        }
        composable(
            route = Screen.EditEquipo.route,
            arguments = listOf(navArgument("equipoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val equipoId = backStackEntry.arguments?.getInt("equipoId") ?: 0
            val equipoViewModel: EquipoViewModel = viewModel(factory = AppViewModelProvider.Factory)
            EditEquipoScreen(viewModel = equipoViewModel, navController = navController, equipoId = equipoId)
        }
        composable(
            route = Screen.Jugadores.route,
            arguments = listOf(navArgument("equipoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val equipoId = backStackEntry.arguments?.getInt("equipoId") ?: 0
            val jugadorViewModel: JugadorViewModel = viewModel(factory = AppViewModelProvider.Factory)
            JugadoresScreen(
                viewModel = jugadorViewModel,
                equipoId = equipoId,
                onAddJugadorClick = { navController.navigate(Screen.AddJugador.createRoute(equipoId)) },
                onEditJugadorClick = { jugadorId -> navController.navigate(Screen.EditJugador.createRoute(jugadorId, equipoId)) }
            )
        }
        composable(
            route = Screen.AddJugador.route,
            arguments = listOf(navArgument("equipoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val equipoId = backStackEntry.arguments?.getInt("equipoId") ?: 0
            val jugadorViewModel: JugadorViewModel = viewModel(factory = AppViewModelProvider.Factory)
            AddJugadorScreen(viewModel = jugadorViewModel, navController = navController, equipoId = equipoId)
        }
        composable(
            route = Screen.EditJugador.route,
            arguments = listOf(
                navArgument("jugadorId") { type = NavType.IntType },
                navArgument("equipoId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val jugadorId = backStackEntry.arguments?.getInt("jugadorId") ?: 0
            val equipoId = backStackEntry.arguments?.getInt("equipoId") ?: 0
            val jugadorViewModel: JugadorViewModel = viewModel(factory = AppViewModelProvider.Factory)
            EditJugadorScreen(
                viewModel = jugadorViewModel,
                navController = navController,
                jugadorId = jugadorId,
                equipoId = equipoId
            )
        }
    }
}