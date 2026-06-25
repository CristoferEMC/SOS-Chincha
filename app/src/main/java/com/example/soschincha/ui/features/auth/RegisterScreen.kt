package com.example.soschincha.ui.features.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soschincha.ui.theme.ROscuro
import com.example.soschincha.ui.theme.SOSChinchaTheme

// --- 1. VIEWMODEL PARA REGISTRO ---
class RegisterViewModel : ViewModel() {
    var dni by mutableStateOf("")
    var names by mutableStateOf("")
    var phone by mutableStateOf("")
    var email by mutableStateOf("")
    var termsAccepted by mutableStateOf(false)
    var privacyAccepted by mutableStateOf(false)

    var password by mutableStateOf("") // 👈 AGREGA ESTO

}

// --- 2. COMPOSABLE PRINCIPAL ---
@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    viewModel: RegisterViewModel = viewModel()

) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Cabecera Roja con Texto de Canva
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .background(
                    color = Color(0xFFC60222),
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(top = 80.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Text(
                text = "EMPIEZA A SER PARTE DE\nLA SEGURIDAD CHINCHANA!",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 26.sp
            )
        }

        // Formulario (Ajustado con Scroll por si la pantalla es pequeña)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 180.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Contenedor Blanco del Formulario
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                shadowElevation = 4.dp // Da un sutil efecto de tarjeta flotante
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "MIS DATOS PERSONALES",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = ROscuro,
                        modifier = Modifier.padding(bottom = 20.dp)
                    )

                    // Campos de texto dinámicos
                    OutlinedTextField(
                        value = viewModel.dni,
                        onValueChange = { newValue ->
                            viewModel.dni = newValue
                                .filter { it.isDigit() }
                                .take(8)
                        },
                        label = { Text("DNI") },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Badge,
                                contentDescription = "Icono DNI"
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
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
                        value = viewModel.names,
                        onValueChange = { viewModel.names = it },
                        label = { Text("Nombres y Apellidos") },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = "Icono DatosPersonales"
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text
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
                        value = viewModel.phone,
                        onValueChange = { newvalue -> viewModel.phone = newvalue.filter { it.isDigit() }.take(9) },
                        label = { Text("Celular") },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Phone,
                                contentDescription = "Icono Celular"
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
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
                        value = viewModel.email,
                        onValueChange = { viewModel.email = it },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Email,
                                contentDescription = "Icono Correo"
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

                    var passwordVisible by remember { mutableStateOf(false) }

                    OutlinedTextField(
                        value = viewModel.password,
                        onValueChange = { viewModel.password = it },
                        label = { Text("Contraseña") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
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

                    // Checkbox de Términos y Condiciones
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = viewModel.termsAccepted,
                            onCheckedChange = { viewModel.termsAccepted = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = ROscuro,    // Rojo guinda cuando está marcado
                                uncheckedColor = Color(0xFF7E7E7E),  // Gris cuando está desmarcado
                                checkmarkColor = Color.White         // Color del aspa interna
                            ),
                        )
                        Text(
                            text = "Acepto los términos y condiciones.", fontSize = 12.sp,
                            color = Color.Black
                        )
                    }

                    // Checkbox de Privacidad
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = viewModel.privacyAccepted,
                            onCheckedChange = { viewModel.privacyAccepted = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = ROscuro,    // Rojo guinda cuando está marcado
                                uncheckedColor = Color(0xFF7E7E7E),  // Gris cuando está desmarcado
                                checkmarkColor = Color.White         // Color del aspa interna
                            ),
                        )
                        Text(
                            text = "Acepto la política de privacidad de datos.", fontSize = 12.sp,
                            color = Color.Black)
                    }

                    // Botón REGISTRARME
                    Button(
                        onClick = onRegisterSuccess,
                        // Se habilita solo si ambos términos legales obligatorios están marcados
                        enabled = viewModel.termsAccepted && viewModel.privacyAccepted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ROscuro, // Tu color guinda oscuro de Canva
                            disabledContainerColor = Color.LightGray
                        ),
                        modifier = Modifier
                            .width(220.dp)
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "REGISTRARME", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(92.dp))
        }
    }
}

// --- 3. PREVIEW ---
@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun RegisterPreview() {
    SOSChinchaTheme {
        val fakeViewModel = remember { RegisterViewModel() }
        RegisterScreen(onRegisterSuccess = {}, viewModel = fakeViewModel)
    }
}