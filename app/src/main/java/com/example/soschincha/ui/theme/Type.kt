package com.example.soschincha.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with


import androidx.compose.ui.text.font.Font
import com.example.soschincha.R

// 1. Declaramos la familia de fuentes Poppins enlazando tus archivos .ttf
val PoppinsFontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_bold, FontWeight.Bold),
    Font(R.font.poppins_black, FontWeight.Black)
)

// 2. Configuramos el sistema tipográfico de Material 3 para que use Poppins
val Typography = Typography(

    // Estilo para los títulos más grandes (ej: "EMPIEZA A SER PARTE DE...")
    headlineLarge = TextStyle(
        fontFamily = PoppinsFontFamily,
        fontWeight = FontWeight.Black,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),

    // Estilo para títulos medianos (ej: "INICIAR SESIÓN", "MIS DATOS PERSONALES")
    titleMedium = TextStyle(
        fontFamily = PoppinsFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        letterSpacing = 0.5.sp
    ),

    // Estilo para el cuerpo de texto general de la app (cajas de texto, descripciones)
    bodyLarge = TextStyle(
        fontFamily = PoppinsFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.5.sp
    ),

    // Estilo secundario más pequeño (ej: "He leído y acepto los términos...")
    bodySmall = TextStyle(
        fontFamily = PoppinsFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)