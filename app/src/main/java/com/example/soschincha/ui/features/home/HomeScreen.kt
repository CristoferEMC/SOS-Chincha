package com.example.soschincha.ui.features.home

import androidx.compose.foundation.background
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController // 👈 IMPORTANTE: Asegura esta importación
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soschincha.ui.navigation.Screen
import com.example.soschincha.ui.theme.ROscuro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, // 👈 SOLUCIÓN: Agregado a la firma del Composable principal
               viewModel: HomeViewModel = viewModel()) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SOS CHINCHA", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { /* Abrir Drawer de opciones */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = ROscuro)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = ROscuro, // Tu fondo guinda oscuro heredado del tema
                tonalElevation = 8.dp
            ) {
                // Configuramos la paleta de estados de los elementos para fondo oscuro
                val itemColors = NavigationBarItemDefaults.colors(
                    // 1. 👈 COLOR DE LA BURBUJA (Fondo circular del ícono seleccionado)
                    selectedIconColor = ROscuro,                 // El dibujo del ícono activo será guinda
                    indicatorColor = Color.White,               // La burbuja circular detrás del ícono activo será Blanca

                    // 2. Colores del Texto (Labels)
                    selectedTextColor = Color.White,            // Texto blanco para el ícono activo
                    unselectedTextColor = Color.White.copy(alpha = 0.6f), // Texto blanco semi-transparente para inactivos

                    // 3. Colores de los Íconos inactivos
                    unselectedIconColor = Color.White.copy(alpha = 0.6f)  // Dibujo del ícono inactivo
                )

                NavigationBarItem(
                    selected = viewModel.currentTab == 0,
                    onClick = { viewModel.selectTab(0) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio", fontWeight = if (viewModel.currentTab == 0) FontWeight.Bold else FontWeight.Normal) },
                    colors = itemColors // APLICADO
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == 1,
                    onClick = { viewModel.selectTab(1) },
                    icon = { Icon(Icons.Default.Warning, contentDescription = "Reportar") },
                    label = { Text("Reportar", fontWeight = if (viewModel.currentTab == 1) FontWeight.Bold else FontWeight.Normal) },
                    colors = itemColors // APLICADO
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == 2,
                    onClick = { viewModel.selectTab(2) },
                    icon = { Icon(Icons.Default.History, contentDescription = "Historial") },
                    label = { Text("Historial", fontWeight = if (viewModel.currentTab == 2) FontWeight.Bold else FontWeight.Normal) },
                    colors = itemColors // APLICADO
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == 3,
                    onClick = { viewModel.selectTab(3) },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Mi Perfil") },
                    label = { Text("Mi perfil", fontWeight = if (viewModel.currentTab == 3) FontWeight.Bold else FontWeight.Normal) },
                    colors = itemColors // APLICADO
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
        ) {
            when (viewModel.currentTab) {
                0 -> InicioTabContent(
                    onSosClick = { navController.navigate(Screen.Sos) }
                )
                1 -> ReportarTabContent()
                2 -> HistorialTabContent(
                    onIncidenciaClick = { id -> navController.navigate(Screen.DetalleIncidencia(id)) } // 👈 CONECTADO
                )
                3 -> MiPerfilTabContent()
            }
        }
    }
}