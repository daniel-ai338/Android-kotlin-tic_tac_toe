package com.tictactoe.app.ui.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tictactoe.app.ui.auth.LoginScreen
import com.tictactoe.app.ui.auth.RegisterScreen
import com.tictactoe.app.ui.game.GameScreen
import com.tictactoe.app.ui.lobby.LobbyScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Lobby : Screen("lobby/{username}") {
        fun createRoute(username: String) = "lobby/$username"
    }
    object Game : Screen("game/{roomId}/{username}") {
        fun createRoute(roomId: Int, username: String) = "game/$roomId/$username"
    }
}

@Composable
fun TicTacToeNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Login.route) {

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { username ->
                    navController.navigate(Screen.Lobby.createRoute(username)) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = { username ->
                    navController.navigate(Screen.Lobby.createRoute(username)) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Lobby.route,
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: ""
            LobbyScreen(
                username = username,
                onNavigateToGame = { roomId ->
                    navController.navigate(Screen.Game.createRoute(roomId, username))
                }
            )
        }

        composable(
            route = Screen.Game.route,
            arguments = listOf(
                navArgument("roomId") { type = NavType.IntType },
                navArgument("username") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            GameScreen(
                roomId = backStackEntry.arguments!!.getInt("roomId"),
                username = backStackEntry.arguments!!.getString("username") ?: "",
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
