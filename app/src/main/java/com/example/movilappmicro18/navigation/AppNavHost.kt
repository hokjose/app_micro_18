package com.example.movilappmicro18.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movilappmicro18.hui.screens.*
import com.example.movilappmicro18.hui.screens.flotasConductores.FlotaScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController() // ✅ permite usar externo o interno
) {
    NavHost(
        navController = navController,
        startDestination = "login" // ✅ primera pantalla
    ) {
        // 🔐 Pantalla de inicio de sesión y main
        composable("login") {
            LoginScreen(navController)
        }
        composable("main") {
            MainScreen(navController) // ✅ le pasamos el controlador
        }



        // 🚍 Gestión de Flota
        composable(AppRoutes.Flota) {
            FlotaScreen()
        }
        // 🧾 CRUD de flota




    }}
