package com.example.prova1

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "tela-inicial"
    ) {
        // O Compose liga o nome da rota à função que está no outro arquivo
        composable("tela-inicial") {
            MainInterface(navController = navController)
        }
//        composable("tela1") {
//            Tela1(navController = navController)
//        }
//        composable("tela2") {
//            Tela2(navController = navController)
//        }
    }
}