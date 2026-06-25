package com.example.soschincha.ui.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soschincha.ui.theme.PoppinsFontFamily
import com.example.soschincha.ui.theme.ROscuro

@Composable
fun InicioTabContent(
    onSosClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    // 1. LA COLUMNA PADRE: Ocupa el 100% de la pantalla y el scroll llega hasta los bordes físicos reales
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF5F5F5)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Encabezado de bienvenida personalizado
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("Hola ", fontSize = 24.sp, color = Color.Black, fontFamily = PoppinsFontFamily)
                Text("Usuario!", fontSize = 24.sp, color = Color(0xFFFFB300), fontWeight = FontWeight.Bold, fontFamily = PoppinsFontFamily)
            }
            Text(
                text = "¿En qué podemos ayudarte hoy?",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                fontFamily = PoppinsFontFamily,
                color = ROscuro
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Gran Botón de Pánico SOS Circular con Sombra Eficiente
            Button(
                onClick = onSosClick,
                colors = ButtonDefaults.buttonColors(containerColor = ROscuro),
                shape = CircleShape,
                modifier = Modifier.size(170.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 20.dp)
            ) {
                Text(
                    text = "SOS",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 48.sp
                )
            }

            Spacer(modifier = Modifier.height(35.dp))

            // Sección Mi ubicación
            Text("Mi ubicación", modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp), fontWeight = FontWeight.Bold, fontFamily = PoppinsFontFamily)
            Box(
                modifier = Modifier
                    .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp))
                    .fillMaxWidth()
                    .background(Color(0xFFFFFFFF), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                // 👈 TODO ESTO SE AGREGA ADENTRO DEL BOX:
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Columna Izquierda: Bloque de textos informativos
                    Column(
                        modifier = Modifier
                            .weight(1.2f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = Color(0xFF0D47A1),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Estado en tu zona",
                                fontFamily = PoppinsFontFamily,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                        Text(
                            text = "Todo tranquilo",
                            fontFamily = PoppinsFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32),
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                        Text(
                            text = "Sin incidencias críticas reportadas",
                            fontFamily = PoppinsFontFamily,
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                        Text(
                            text = "Última actualización: 09:25",
                            fontFamily = PoppinsFontFamily,
                            fontSize = 10.sp,
                            color = Color.LightGray,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Tu Box original ahora actúa como el contenedor del mapa a la derecha
                    Box(
                        modifier = Modifier
                            .weight(0.8f)
                            .fillMaxHeight()
                            .background(Color(0xFFE0F2F1), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📍 Mapa",
                            color = Color(0xFF004D40),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = PoppinsFontFamily
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección Panel de Notificaciones Push Locales
            Text("Notificaciones", modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp), fontWeight = FontWeight.Bold, color = Color(0xFFC60222), fontFamily = PoppinsFontFamily)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically // Alinea el icono y el texto al centro vertical
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddAlert,
                                contentDescription = "Alerta",
                                tint = Color.Black,
                                modifier = Modifier.size(20.dp) // Controlamos el tamaño estable del icono
                            )

                            Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal

                            Text(
                                text = "14/06/2026 - Plaza de Armas de Chincha cerrada",
                                fontSize = 13.sp,
                                color = Color.Black,
                                fontFamily = PoppinsFontFamily,
                                modifier = Modifier.weight(1f) // Permite que el texto ocupe todo el espacio sobrante de forma responsiva
                            )
                        }
                    Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically // Alinea el icono y el texto al centro vertical
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddAlert,
                                contentDescription = "Alerta",
                                tint = Color.Black,
                                modifier = Modifier.size(20.dp) // Controlamos el tamaño estable del icono
                            )

                            Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal

                            Text(
                                text = "14/06/2026 - Plaza de Armas de Chincha cerrada",
                                fontSize = 13.sp,
                                color = Color.Black,
                                fontFamily = PoppinsFontFamily,
                                modifier = Modifier.weight(1f) // Permite que el texto ocupe todo el espacio sobrante de forma responsiva
                            )
                        }
                    Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically // Alinea el icono y el texto al centro vertical
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddAlert,
                                contentDescription = "Alerta",
                                tint = Color.Black,
                                modifier = Modifier.size(20.dp) // Controlamos el tamaño estable del icono
                            )
                            Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal
                            Text(
                                text = "12/06/2026 - Accidente en Calle Pedro Moreno",
                                fontSize = 13.sp,
                                color = Color.Black,
                                fontFamily = PoppinsFontFamily,
                                modifier = Modifier.weight(1f) // Permite que el texto ocupe todo el espacio sobrante de forma responsiva
                            )
                        }
                    Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically // Alinea el icono y el texto al centro vertical
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddAlert,
                                contentDescription = "Alerta",
                                tint = Color.Black,
                                modifier = Modifier.size(20.dp) // Controlamos el tamaño estable del icono
                            )

                            Spacer(modifier = Modifier.width(20.dp)) // Espaciado horizontal
                            Text(
                                text = "12/06/2026 - Accidente en la Principal",
                                fontSize = 13.sp,
                                color = Color.Black,
                                fontFamily = PoppinsFontFamily,
                                modifier = Modifier.weight(1f)
                            )
                        }
                }
            }

            Spacer(modifier = Modifier.height(24.dp)) // Colchón de espacio inferior dentro del margen
        }
    }
}