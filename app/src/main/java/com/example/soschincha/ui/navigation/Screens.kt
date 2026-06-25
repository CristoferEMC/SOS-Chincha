package com.example.soschincha.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Login : Screen()

    @Serializable
    data object Register : Screen()
    @Serializable
    data object Sos : Screen()


    @Serializable
    data class DetalleIncidencia(val id: Int) : Screen() // 👈 Registra la ruta segura con id
    @Serializable
    data object Home : Screen() // 👈 Añadido de forma idéntica para limpiar el error de la línea 44
}
