package com.example.soschincha.ui.features.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soschincha.ui.theme.PoppinsFontFamily
import com.example.soschincha.ui.theme.ROscuro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiPerfilTabContent() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        // --- CONTENIDO SCROLLEABLE INTEGRAL ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // --- 2. ÁREA DE FOTO DE PERFIL Y ESTADO VERIFICADO ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // Avatar circular gris con sombra/borde sutil
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(Color(0xFFE0E0E0), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Avatar",
                        tint = Color.Black,
                        modifier = Modifier.size(40.dp)
                    )

                    // Pequeño check celeste de validación superpuesto en la esquina inferior derecha
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Verificado",
                        tint = Color(0xFF099B6C), // Color verde/celeste de verificación exitosa
                        modifier = Modifier
                            .size(22.dp)
                            .align(Alignment.BottomEnd)
                            .background(Color.White, CircleShape)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Nombre completo y subtítulo de validación
                Column {
                    Text(
                        text = "Cristofer Estiben ert ere ert Moreno Cortez",
                        fontFamily = PoppinsFontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "Ciudadana registrada",
                        fontFamily = PoppinsFontFamily,
                        fontSize = 13.sp,
                        color = Color(0xFF099B6C),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // --- 3. LISTADO LINEAL DE DATOS EXACTOS DE TU MAQUETA ---
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ItemFilaPerfil(icono = Icons.Default.Badge, nombreCampo = "DNI", valorCampo = "76302064")
                ItemFilaPerfil(icono = Icons.Default.Call, nombreCampo = "Teléfono", valorCampo = "933832602")
                ItemFilaPerfil(icono = Icons.Default.Email, nombreCampo = "Correo", valorCampo = "fundomana@gmail.com")
                ItemFilaPerfil(icono = Icons.Default.LocationOn, nombreCampo = "Dirección", valorCampo = "Jr. Jorgue Chavez 1101, Chincha Alta")
                ItemFilaPerfil(icono = Icons.Default.ContactPhone, nombreCampo = "Contacto de emergencia", valorCampo = "Daniel Moreno (Padre)")
                ItemFilaPerfil(icono = Icons.Default.Phone, nombreCampo = "Teléfono de emergencia", valorCampo = "934743633")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 4. BOTÓN RECTANGULAR BLANCO/CELESTE "EDITAR MIS DATOS" ---
            OutlinedButton(
                onClick = { /* Lógica para abrir el editor de campos formulario */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp), // Esquinas apenas redondeadas como la imagen
                border =  BorderStroke(1.dp, ROscuro),
                colors = ButtonDefaults.buttonColors(containerColor = ROscuro),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar Lapiz",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Editar mis datos",
                        fontFamily = PoppinsFontFamily,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp)) // Espacio final
        }
    }
}

// --- COMPONENTE MINI-FILA REUTILIZABLE (Alineación Horizontal de la Maqueta) ---
@Composable
fun ItemFilaPerfil(
    icono: ImageVector,
    nombreCampo: String,
    valorCampo: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono sutil a la izquierda en color gris oscuro
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = Color(0xFF616161),
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Nombre de la etiqueta (DNI, Teléfono, etc.)
            Text(
                text = nombreCampo,
                fontFamily = PoppinsFontFamily,
                fontSize = 13.sp,
                color = Color(0xFF616161),
                fontWeight = FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )

            // Valor del dato del ciudadano alineado a la derecha
            Text(
                text = valorCampo,
                fontFamily = PoppinsFontFamily,
                fontSize = 13.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.End,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1.5f) // Le damos un poco más de peso para que entren direcciones largas
            )
        }

        // Línea divisoria muy delgada inferior entre campos
        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp),
            thickness = 0.8.dp,
            color = Color(0xFFEEEEEE)
        )
    }
}