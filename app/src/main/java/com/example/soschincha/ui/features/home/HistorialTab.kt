package com.example.soschincha.ui.features.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable // 👈 IMPORTADO PARA EL CLIC DE LA CELDA
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soschincha.ui.theme.PoppinsFontFamily

// --- 1. MODELO DE DATOS PARA LAS INCIDENCIAS ---
data class Incidencia(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val fecha: String,
    val hora: String,
    val estado: String,
    val icono: ImageVector,
    val colorIcono: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialTabContent(
    onIncidenciaClick: (Int) -> Unit // 👈 NUEVO PARÁMETRO INTEGRADO PERFECTAMENTE
) {
    // --- ESTADOS DE CONTROL DE FILTROS ---
    var searchQuery by remember { mutableStateOf("") }
    var selectedEstadoFilter by remember { mutableStateOf("Hoy") }
    var isMenuExpanded by remember { mutableStateOf(false) }

    // Base de datos Mock fija
    val listaIncidenciasOriginal = remember {
        listOf(
            Incidencia(1, "Robo de celular en vía pública", "Robo / Hurto", "22/06/2026", "09:15 a. m.", "En Atención", Icons.Default.Warning, Color(0xFFE65100)),
            Incidencia(2, "Alumbrado público dañado", "Servicios Públicos", "22/06/2026", "06:40 p. m.", "Registrada", Icons.Default.Build, Color(0xFF0D47A1)),
            Incidencia(3, "Basura acumulada en parque", "Limpieza / Residuos", "04/05/2026", "11:22 a. m.", "Cerrada", Icons.Default.Star, Color(0xFF1B5E20)),
            Incidencia(4, "Ruidos molestos en la noche", "Convivencia Ciudadana", "30/04/2026", "10:05 p. m.", "En Atención", Icons.Default.MusicNote, Color(0xFFE65100))
        )
    }

    // --- LÓGICA DE FILTRADO INTELIGENTE ---
    val listaIncidenciasFiltrada = remember(searchQuery, selectedEstadoFilter) {
        fun simplificarTexto(texto: String): String {
            val textoNormalizado = java.text.Normalizer.normalize(texto, java.text.Normalizer.Form.NFD)
            return textoNormalizado.replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "").lowercase()
        }

        val queryLimpia = simplificarTexto(searchQuery)

        listaIncidenciasOriginal.filter { incidencia ->
            val tituloLimpio = simplificarTexto(incidencia.titulo)
            val categoriaLimpia = simplificarTexto(incidencia.categoria)
            val fechaLimpio = simplificarTexto(incidencia.fecha)
            val horaLimpia = simplificarTexto(incidencia.hora)

            val coincideBusqueda = queryLimpia.isEmpty() ||
                    tituloLimpio.contains(queryLimpia) ||
                    categoriaLimpia.contains(queryLimpia) ||
                    fechaLimpio.contains(queryLimpia) ||
                    horaLimpia.contains(queryLimpia)

            val coincideEstado = when (selectedEstadoFilter) {
                "Hoy" -> incidencia.fecha == "22/06/2026"
                "Todos" -> true
                else -> incidencia.estado == selectedEstadoFilter
            }

            coincideBusqueda && coincideEstado
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Buscador por texto
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(text = "Buscar incidencias", fontFamily = PoppinsFontFamily, fontSize = 14.sp, maxLines = 1)
                    },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(imageVector = Icons.Default.Clear, contentDescription = "Limpiar", tint = Color.Gray)
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color(0xFFC60222),
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        disabledBorderColor = Color.Transparent
                    ),
                    singleLine = true
                )

                // --- BOTÓN DE FILTRO ADAPTATIVO ---
                Box {
                    Card(
                        modifier = Modifier
                            .height(56.dp)
                            .widthIn(min = 56.dp, max = 135.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(
                            width = if (selectedEstadoFilter == "Hoy") 1.dp else 2.dp,
                            color = if (selectedEstadoFilter == "Hoy") Color(0xFFE0E0E0) else Color(0xFFC60222)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                        onClick = { isMenuExpanded = true }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(horizontal = 18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            if (selectedEstadoFilter == "Hoy") {
                                Icon(
                                    imageVector = Icons.Default.FilterList,
                                    contentDescription = "Filtrar por Estado",
                                    tint = Color.Black,
                                    modifier = Modifier.size(20.dp)
                                )
                            } else {
                                Text(
                                    text = selectedEstadoFilter,
                                    fontFamily = PoppinsFontFamily,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF000000),
                                    maxLines = 1,
                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = "Opciones",
                                    tint = Color(0xFF000000),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }

                    DropdownMenu(
                        expanded = isMenuExpanded,
                        onDismissRequest = { isMenuExpanded = false },
                        modifier = Modifier.background(Color.White)
                    ) {
                        val estados = listOf("Hoy", "Todos", "Registrada", "En Atención", "Cerrada")
                        estados.forEach { estado ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = estado,
                                        fontFamily = PoppinsFontFamily,
                                        fontSize = 14.sp,
                                        fontWeight = if (selectedEstadoFilter == estado) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                onClick = {
                                    selectedEstadoFilter = estado
                                    isMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // Listado o aviso de feed vacío
        if (listaIncidenciasFiltrada.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(top = 40.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = if (selectedEstadoFilter == "Hoy") "No tienes incidencias reportadas hoy." else "No se encontraron incidencias.",
                        fontFamily = PoppinsFontFamily,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
        } else {
            // 👈 AQUÍ SE INTEGRÓ EL CLIC CON LA NAVEGACIÓN SEGURA HACIA EL DETALLE
            items(listaIncidenciasFiltrada) { incidencia ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onIncidenciaClick(incidencia.id) }, // Pasa el ID único de la incidencia pulsada
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent) // Mantiene limpia la celda base
                ) {
                    ItemIncidenciaCard(incidencia = incidencia)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

// --- 3. COMPONENTE CELDA REUTILIZABLE ---
@Composable
fun ItemIncidenciaCard(incidencia: Incidencia) {
    val (bgColor, textColor) = when (incidencia.estado) {
        "En Atención" -> Color(0xFFFFE0B2) to Color(0xFFE65100)
        "Registrada" -> Color(0xFFE3F2FD) to Color(0xFF0D47A1)
        "Cerrada" -> Color(0xFFE8F5E9) to Color(0xFF1B5E20)
        else -> Color.LightGray to Color.DarkGray
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(incidencia.colorIcono.copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = incidencia.icono,
                    contentDescription = null,
                    tint = incidencia.colorIcono,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = incidencia.titulo,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = PoppinsFontFamily,
                        color = Color.Black,
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    )
                    Surface(
                        color = bgColor,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.wrapContentSize()
                    ) {
                        Text(
                            text = incidencia.estado,
                            color = textColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = PoppinsFontFamily,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                Text(
                    text = incidencia.categoria,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = PoppinsFontFamily,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = "${incidencia.fecha} • ${incidencia.hora}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = PoppinsFontFamily,
                    color = Color.LightGray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}