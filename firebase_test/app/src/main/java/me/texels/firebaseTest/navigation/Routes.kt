package me.texels.firebaseTest.navigation

sealed class Routes(
    val route: String
) {

    data object Login : Routes("login")

    data object Register : Routes("register")

    data object Museum : Routes("museum")

    data object Profile : Routes("profile")
}