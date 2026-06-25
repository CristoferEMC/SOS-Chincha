package com.example.soschincha.ui.features.home.detalleincidencia

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Image // 👈 Icono para evidencia de foto
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayCircleOutline // 👈 Icono para evidencia de video
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soschincha.ui.theme.PoppinsFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleIncidenciaScreen(
    incidenciaId: Int,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()
    val azulHeader = Color(0xFF0D47A1)

    // Simulación de datos fijos basados en tu diseño de Canva [cite: 317]
    val titulo = "Robo de celular en vía pública"
    val categoria = "Robo / Hurto"
    val ticketId = "INC-2025-000123"
    val descripcion = "Me robaron el celular mientras caminaba por la avenida principal. El delincuente estaba en una moto negra."
    val ubicacion = "Av. Arequipa 1234, Lima, Perú"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de incidencia", color = Color.White, fontFamily = PoppinsFontFamily, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Compartir */ }) {
                        Icon(Icons.Default.Share, contentDescription = "Compartir", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = azulHeader)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(24.dp)
        ) {
            // --- 1. CABECERA ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier =  Modifier.size(32.dp),
                    color = Color(0xFFFFE0B2),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "Filtrar por Estado",
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = titulo, fontFamily = PoppinsFontFamily, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(text = "$categoria • ID: $ticketId", fontFamily = PoppinsFontFamily, fontSize = 12.sp, color = Color.Gray)

                    Text(
                        text = "En atención",
                        color = Color(0xFFE65100),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = PoppinsFontFamily,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

            // --- 2. DESCRIPCIÓN ---
            Text(text = "Descripción", fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(text = descripcion, fontFamily = PoppinsFontFamily, fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))

            Spacer(modifier = Modifier.height(16.dp))

            // --- 3. UBICACIÓN ---
            Text(text = "Ubicación", fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Row(modifier = Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = azulHeader, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = ubicacion, fontFamily = PoppinsFontFamily, fontSize = 13.sp, color = Color.DarkGray)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

            // --- 4. SEGUIMIENTO (LÍNEA DE TIEMPO) ---
            Text(text = "Seguimiento del caso", fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
            NodoSeguimiento(fechaHora = "12 may. 2025 • 09:15 a. m.", estado = "Registrada", detalle = "", esActivo = false, esUltimo = false)
            NodoSeguimiento(fechaHora = "12 may. 2025 • 10:02 a. m.", estado = "En atención", detalle = "Unidad asignada investiga el caso.", esActivo = true, esUltimo = false)
            NodoSeguimiento(fechaHora = "Pendiente", estado = "Cerrada", detalle = "", esActivo = false, esUltimo = true)

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

            // --- 5. UNIDAD ASIGNADA ---
            Text(text = "Unidad asignada", fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(text = "Comisaría Miraflores", fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(text = "Tel: (01) 241 1234", fontFamily = PoppinsFontFamily, fontSize = 12.sp, color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { /* Simular llamada */ }, modifier = Modifier.background(Color(0xFFE3F2FD), CircleShape)) {
                        Icon(Icons.Default.Phone, contentDescription = "Llamar", tint = azulHeader)
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

            // --- 6. NUEVA SECCIÓN DE EVIDENCIAS (Iconos tal como solicitaste de Canva) [cite: 338] ---
            Text(
                text = "Evidencias (2)",
                fontFamily = PoppinsFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Icono de Evidencia 1: Foto
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = "Evidencia Foto",
                        tint = Color(0xFF757575),
                        modifier = Modifier.size(32.dp)
                    )
                }

                // Icono de Evidencia 2: Video
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayCircleOutline,
                        contentDescription = "Evidencia Video",
                        tint = Color(0xFF757575),
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun NodoSeguimiento(
    fechaHora: String,
    estado: String,
    detalle: String,
    esActivo: Boolean,
    esUltimo: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxHeight()) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = if (esActivo) Color(0xFF0091EA) else Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
            if (!esUltimo) {
                VerticalDivider(
                    modifier = Modifier.width(2.dp).weight(1f).padding(vertical = 4.dp),
                    color = Color.LightGray
                )
            }
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(text = estado, fontFamily = PoppinsFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (esActivo) Color(0xFF0091EA) else Color.Black)
            Text(text = fechaHora, fontFamily = PoppinsFontFamily, fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
            if (detalle.isNotEmpty()) {
                Text(text = detalle, fontFamily = PoppinsFontFamily, fontSize = 12.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 2.dp))
            }
        }
    }
}