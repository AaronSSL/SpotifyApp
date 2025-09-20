package dev.aaron.appue.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.aaron.appue.presentation.auth.LoginScreen
import dev.aaron.appue.presentation.auth.RegisterScreen
import dev.aaron.appue.presentation.home.HomeScreen

@Composable
fun AppNavGraph(){

    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "register"){

        composable(route = "register")
        {RegisterScreen(navController)}
        composable(route = "login")
        {LoginScreen(navController) }
        composable(route = "home")
        {HomeScreen(navController) }
    }

}