package me.texels.firebaseTest.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import me.texels.firebaseTest.presentation.auth.AuthViewModel
import me.texels.firebaseTest.presentation.auth.LoginScreen
import me.texels.firebaseTest.presentation.auth.RegisterScreen
import me.texels.firebaseTest.presentation.museum.CircuitDetailScreen
import me.texels.firebaseTest.presentation.museum.MuseumScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {

        // LOGIN
        composable(
            route = Routes.Login.route
        ) {

            LoginScreen(
                viewModel = authViewModel,

                onLoginSuccess = {

                    navController.navigate(
                        Routes.Museum.route
                    ) {

                        popUpTo(
                            Routes.Login.route
                        ) {
                            inclusive = true
                        }
                    }
                },

                onRegisterClick = {

                    navController.navigate(
                        Routes.Register.route
                    )
                }
            )
        }

        // REGISTRO
        composable(
            route = Routes.Register.route
        ) {

            RegisterScreen(
                viewModel = authViewModel,

                onRegisterSuccess = {

                    navController.navigate(
                        Routes.Museum.route
                    ) {

                        popUpTo(
                            Routes.Register.route
                        ) {
                            inclusive = true
                        }
                    }
                },

                onLoginClick = {

                    navController.popBackStack()
                }
            )
        }

        // MUSEU

        composable(
            route = Routes.Museum.route
        ) {

            MuseumScreen(
                onCircuitClick = { circuitId ->

                    navController.navigate(
                        "circuit/$circuitId"
                    )
                }
            )
        }

        composable(
            route = "circuit/{circuitId}"
        ) { backStackEntry ->

            val circuitId =
                backStackEntry
                    .arguments
                    ?.getString("circuitId")
                    ?.toIntOrNull()

            if (circuitId != null) {

                CircuitDetailScreen(
                    circuitId = circuitId,

                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }



    }
}