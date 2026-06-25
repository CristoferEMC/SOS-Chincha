package com.example.soschincha.ui.features.home.sos

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GpsFixed // 👈 Icono de mira GPS de tu imagen
import androidx.compose.material.icons.filled.LocationOn // 👈 Icono de pin de ubicación
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soschincha.ui.theme.PoppinsFontFamily // Aseguramos tu tipografía limpia

@Composable
fun SosScreen(
    onBackClick: () -> Unit,
    viewModel: SosViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Animación de color de fondo según el estado del SOS
    val backgroundColor by animateColorAsState(
        targetValue = when (uiState) {
            is SosState.Countdown -> Color(0xFFE57373) // Rojo intermedio / Advertencia
            is SosState.Transmitting -> Color(0xFFC60222) // 👈 Cambiado al Rojo Guinda oficial al estar activo
            is SosState.Cancelled -> Color(0xFF26A69A) // Verde menta seguro al cancelar
        },
        animationSpec = tween(durationMillis = 300),
        label = "BgColorAnimation"
    )

    // Animación infinita de radar para simular el streaming GPS/Audio activo
    val infiniteTransition = rememberInfiniteTransition(label = "RadarTransition")
    val radarScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 2.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "RadarScale"
    )
    val radarAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "RadarAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        when (val state = uiState) {
            is SosState.Countdown -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Alerta",
                        tint = Color.White,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Enviando señal de auxilio en...",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Text(
                        text = state.secondsLeft.toString(),
                        color = Color.White,
                        fontSize = 110.sp,
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.height(48.dp))
                    Button(
                        onClick = { viewModel.cancelSos() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(50.dp),
                        contentPadding = PaddingValues(horizontal = 32.dp, vertical = 16.dp)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = Color(0xFFB71C1C))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "CANCELAR ALERTA",
                            color = Color(0xFFB71C1C),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }

            is SosState.Transmitting -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center, // Distribuye proporcionalmente arriba y abajo
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                ) {
                    Spacer(modifier = Modifier.height(10.dp))

                    // --- 1. RADAR CENTRAL PULSANTE ---
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(200.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .scale(radarScale)
                                    .background(Color.White.copy(alpha = radarAlpha), CircleShape)
                            )
                            Box(
                                modifier = Modifier
                                    .size(140.dp)
                                    .background(Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "VIVO",
                                    color = Color(0xFFC60222),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 38.sp,
                                    fontFamily = PoppinsFontFamily
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "EMERGENCIA ACTIVADA",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = PoppinsFontFamily,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    // --- 2. TARJETA BLANCA DE UBICACIÓN REAL DE CANVA ---
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "GPS",
                                    tint = Color(0xFF0D47A1), // Azul de tu mockup
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Tu ubicación actual",
                                        fontFamily = PoppinsFontFamily,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0D47A1)
                                    )
                                    Text(
                                        text = "Av. Arequipa 1234, Lima, Perú", // Simulado de tu captura
                                        fontFamily = PoppinsFontFamily,
                                        fontSize = 12.sp,
                                        color = Color.DarkGray,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                    Text(
                                        text = "Lat: -12.043056, Long: -77.028241",
                                        fontFamily = PoppinsFontFamily,
                                        fontSize = 10.sp,
                                        color = Color.Gray,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.GpsFixed,
                                    contentDescription = "Fijado",
                                    tint = Color(0xFF0D47A1),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Texto descriptivo inferior oficial de Canva
                        Text(
                            text = "Al activar el pánico, se enviará una alerta inmediata a las autoridades",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 12.sp,
                            fontFamily = PoppinsFontFamily,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                    }

                    // --- 3. BOTÓN DE FINALIZACIÓN POST-ATENCIÓN ---
                    OutlinedButton(
                        onClick = onBackClick,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text("Finalizar Reporte", fontWeight = FontWeight.Bold, fontSize = 15.sp, fontFamily = PoppinsFontFamily)
                    }
                }
            }

            is SosState.Cancelled -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "Alerta Cancelada",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No se envió ninguna señal al servidor de Serenazgo.",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onBackClick,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Volver al Inicio", color = Color(0xFF26A69A), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}