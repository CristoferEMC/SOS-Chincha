package com.example.soschincha.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.soschincha.ui.features.auth.login.LoginScreen
import com.example.soschincha.ui.features.auth.register.RegisterScreen
import com.example.soschincha.ui.features.home.HomeScreen
import com.example.soschincha.ui.features.home.detalleincidencia.DetalleIncidenciaScreen
import com.example.soschincha.ui.features.home.sos.SosScreen // 👈 Importación correcta del módulo SOS

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login
    ) {
        // 1. PANTALLA DE INICIO DE SESIÓN
        composable<Screen.Login> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home) {
                        popUpTo<Screen.Login> { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register)
                }
            )
        }

        // 2. PANTALLA DE REGISTRO CIUDADANO
        composable<Screen.Register> {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }

        // 3. PANTALLA CONTENEDORA HOME (Pasando controlador corregido)
        composable<Screen.Home> {
            HomeScreen(
                navController = navController // Enlace nativo correcto del timón de navegación
            )
        }

        // 4. 👈 NUEVA RUTA INTEGRADA: Pantalla crítica del Botón de Pánico
        composable<Screen.Sos> {
            SosScreen(
                onBackClick = {
                    navController.popBackStack() // Permite regresar de forma segura al cancelar
                }
            )
        }
        composable<Screen.DetalleIncidencia> { backStackEntry ->
            val arguments = backStackEntry.toRoute<Screen.DetalleIncidencia>()
            DetalleIncidenciaScreen(
                incidenciaId = arguments.id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
