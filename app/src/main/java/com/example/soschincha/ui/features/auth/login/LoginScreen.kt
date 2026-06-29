package com.example.soschincha.ui.features.auth.login


import androidx.compose.material3.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CrisisAlert
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soschincha.ui.theme.PoppinsFontFamily
import com.example.soschincha.ui.theme.SOSChinchaTheme
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import com.example.soschincha.ui.theme.Blanco
import com.example.soschincha.ui.theme.ROscuro

// --- 1. VIEWMODEL (Mínimo para el Estado) ---
class LoginViewModel : ViewModel() {
    var dni by mutableStateOf("")
    var password by mutableStateOf("")
}

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ROscuro)
            .statusBarsPadding()
    ) {
        // --- HEADER CON PESO ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.3f), // Ocupa el 30% del espacio disponible
            contentAlignment = Alignment.Center
        ) {
            HeaderSection()
        }

        // --- FORMULARIO CON PESO ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.7f) // Ocupa el 70% del espacio disponible
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
                )
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            FormSection(
                dniValue = viewModel.dni,
                onDniChange = { viewModel.dni = it },
                passwordValue = viewModel.password,
                onPasswordChange = { viewModel.password = it },
                onLoginClick = onLoginSuccess,
                onRegisterClick = onNavigateToRegister
            )
        }
    }
}
// --- 3. COMPONENTES INTERNOS ---

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AvatarSection()
    }
}

@Composable
fun AvatarSection(
) {
    Box(
        modifier = Modifier
            .size(160.dp)
            .background(color = ROscuro, CircleShape)
            .padding(10.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Blanco, CircleShape)
                .padding(5.dp),
            contentAlignment = Alignment.Center,

            ) {
            // Ícono de usuario gris
            Icon(
                imageVector = Icons.Default.CrisisAlert,
                contentDescription = "Avatar de Usuario",
                modifier = Modifier.size(120.dp),
                tint = ROscuro
            )
        }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "SOS Chincha",
            color = Blanco,
            fontWeight = FontWeight.SemiBold,
            fontFamily = PoppinsFontFamily,
            fontSize = 32.sp
        )
    }
}

@Composable
fun FormSection(
    dniValue: String,
    onDniChange: (String) -> Unit,
    passwordValue: String,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit // 👈 Nuevo parámetro

) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Iniciar Sesión",
            color = ROscuro,
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFontFamily,
            fontSize = 26.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        var passwordVisible by remember { mutableStateOf(false) }

        // Campo DNI
        OutlinedTextField(
            value = dniValue,
            onValueChange = onDniChange,
            label = { Text("Correo o DNI", fontWeight = FontWeight.Medium) },
            placeholder = { Text("") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = {
                Icon(
                    Icons.Default.Email,
                    contentDescription = "Icono contraseña"
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ROscuro,
                focusedLabelColor = ROscuro,
                unfocusedLabelColor = Color.Gray,
                cursorColor = ROscuro,
                focusedLeadingIconColor = ROscuro,
                unfocusedLeadingIconColor = Color.Gray,
            ),
            singleLine = true
        )

        OutlinedTextField(
            value = passwordValue,
            onValueChange = onPasswordChange,
            label = { Text("Contraseña", fontWeight = FontWeight.Medium) },
            placeholder = { Text("") },
            leadingIcon = {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = "Icono contraseña"
                )
            },

            visualTransformation =
                if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Filled.Visibility
                        else
                            Icons.Filled.VisibilityOff,
                        contentDescription = null,
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),

            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ROscuro,
                focusedLabelColor = ROscuro,
                unfocusedLabelColor = Color.Gray,
                cursorColor = ROscuro,
                focusedLeadingIconColor = ROscuro,
                unfocusedLeadingIconColor = Color.Gray,
                focusedTrailingIconColor = ROscuro,
                unfocusedTrailingIconColor = Color.Gray,
            ),
            singleLine = true
        )
        // 1. 👈 AGREGA ESTA VARIABLE DE ESTADO AL INICIO DE TU FORMSECTION O LOGINSCREEN
        var isRememberChecked by remember { mutableStateOf(false) }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically // Mantiene el Checkbox y los textos alineados a la misma altura
        ) {
            // Sub-Row para agrupar el Checkbox y la palabra "Recordar" en el extremo izquierdo
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    isRememberChecked = !isRememberChecked
                } // 👈 Hace que pulsar el texto también marque la casilla
            ) {
                Checkbox(
                    checked = isRememberChecked,
                    onCheckedChange = { isRememberChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = ROscuro,    // Rojo guinda cuando está marcado
                        uncheckedColor = Color(0xFF7E7E7E),  // Gris cuando está desmarcado
                        checkmarkColor = Color.White         // Color del aspa interna
                    ),
                    modifier = Modifier.size(24.dp) // Tamaño estándar compacto para no deformar la fila
                )

                Spacer(modifier = Modifier.width(4.dp)) // Separación sutil entre el cuadrito y la palabra

                Text(
                    text = "Recordar",
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    fontFamily = PoppinsFontFamily,
                    fontSize = 14.sp
                )
            }

            // Texto de Recuperación en el extremo derecho
            Text(
                text = "Recuperar Contraseña",
                color = ROscuro,
                fontWeight = FontWeight.Medium,
                fontFamily = PoppinsFontFamily,
                fontSize = 14.sp,
                modifier = Modifier.clickable { /* Lógica para recuperar contraseña */ }
            )
        }
        Spacer(Modifier.height(30.dp))

        Button(
            onClick = onLoginClick,
            colors = ButtonDefaults.buttonColors(containerColor = ROscuro),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Ingresar",
                color = Color.White,
                fontWeight = FontWeight.Medium,
                fontFamily = PoppinsFontFamily,
                fontSize = 16.sp
            )
        }
        Spacer(Modifier.height(20.dp))
        TextButton(
            onClick = { onRegisterClick() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "¿No tienes una cuenta? ",
                color = Color.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = PoppinsFontFamily,
            )
            Text(
                text = "Registrate",
                color = ROscuro,
                fontWeight = FontWeight.Medium,
                fontFamily = PoppinsFontFamily,// Un poco más de peso destaca mejor
                fontSize = 14.sp,
            )
        }
/*
        Spacer(Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // --- Botón de Soporte ---
            Surface(
                onClick = { /* Tu lógica de soporte */ },
                shape = RoundedCornerShape(12.dp),
                color = Color.Transparent, // O un color muy claro si quieres fondo
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.SupportAgent,
                        contentDescription = "Soporte",
                        modifier = Modifier.size(40.dp),
                        tint = ROscuro
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Soporte",
                        color = ROscuro,
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                }
            }

            // --- Botón de Llamar ---
            Surface(
                onClick = { /* Tu lógica de llamar */ },
                color = Color.Transparent,
                modifier = Modifier.clip(RoundedCornerShape(12.dp))
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Llamar",
                        modifier = Modifier.size(40.dp),
                        tint = ROscuro
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Llamar",
                        color = ROscuro,
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                }
            }
        }
 */
    }
}
//@Preview(showBackground = true, device = "id:pixel_3", showSystemUi = true, fontScale = 1.1f)

// --- 4. PREVIEW (Para ver el diseño en el editor) ---
@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun LoginPreview() {
    SOSChinchaTheme {
        val fakeViewModel = remember { LoginViewModel() }
        LoginScreen(
            onLoginSuccess = {},
            onNavigateToRegister = {}
        )
    }
}