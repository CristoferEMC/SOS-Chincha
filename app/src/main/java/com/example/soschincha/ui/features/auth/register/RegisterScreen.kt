package com.example.soschincha.ui.features.auth.register

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soschincha.ui.theme.ROscuro
import com.example.soschincha.ui.theme.SOSChinchaTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import com.example.soschincha.BuildConfig
import com.example.soschincha.ui.theme.PoppinsFontFamily
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically


// Data class para manejar el caché
data class DniInfo(
    val names: String,
    val department: String,
    val province: String,
    val district: String,
    val address: String,
    val birthDate: String
)

class RegisterViewModel : ViewModel() {
    // --- PASO 1: Datos Personales ---
    var dni by mutableStateOf("")
    var names by mutableStateOf("")
    var department by mutableStateOf("")
    var province by mutableStateOf("")
    var district by mutableStateOf("")
    var birthDate by mutableStateOf("")
    var address by mutableStateOf("")

    // --- PASO 2: Datos de Cuenta ---
    var step by mutableIntStateOf(1) // Controla qué vista mostrar
    var phone by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")

    var isAccepted by mutableStateOf(false)

    var isLoading by mutableStateOf(false)
    private val dniCache = mutableMapOf<String, DniInfo>()

    var dataLoaded by mutableStateOf(false)

    fun updateDni(newDni: String) {
        dni = newDni.filter { it.isDigit() }.take(8)
        if (dni.length < 8) {
            names = ""; department = ""; province = ""; district = ""; address = ""; birthDate = ""
            dataLoaded = false
        }
    }

    fun fetchDniData() {
        if (dni.length != 8) return
        if (dniCache.containsKey(dni)) {
            val cached = dniCache[dni]!!
            names = cached.names; department = cached.department; province = cached.province
            district = cached.district; address = cached.address; birthDate = cached.birthDate
            dataLoaded = true
            return
        }

        isLoading = true
        val client = OkHttpClient()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                var tempNames = "";
                var tempDept = "";
                var tempProv = "";
                var tempDist = "";
                var tempAddr = ""
                Log.d("TOKEN", BuildConfig.FACTILIZA_TOKEN)

                val request1 = Request.Builder()

                    .url("https://api.factiliza.com/v1/dni/info/$dni")


                    .addHeader(
                        "Authorization",
                        BuildConfig.FACTILIZA_TOKEN
                    )
                    .build()

                val response1 = client.newCall(request1).execute()
                if (response1.isSuccessful) {
                    val data = JSONObject(response1.body?.string() ?: "").optJSONObject("data")
                    tempNames = data?.optString("nombre_completo") ?: ""
                    tempDept = data?.optString("departamento") ?: ""
                    tempProv = data?.optString("provincia") ?: ""
                    tempDist = data?.optString("distrito") ?: ""
                    tempAddr = data?.optString("direccion") ?: ""
                }
                val fecha = fetchFromSegundaApi(dni)
                withContext(Dispatchers.Main) {
                    names = tempNames; department = tempDept; province = tempProv
                    district = tempDist; address = tempAddr; birthDate = fecha
                    dniCache[dni] =
                        DniInfo(names, department, province, district, address, birthDate)
                    dataLoaded = true
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", e.message ?: "Error")
            } finally {
                withContext(Dispatchers.Main) { isLoading = false }
            }
        }
    }

    private fun fetchFromSegundaApi(dni: String): String {
        val client = OkHttpClient()
        Log.d("KEY", BuildConfig.PERUDEVS_KEY)
        val request = Request.Builder()
            .url(
                "https://api.perudevs.com/api/v1/dni/complete?document=$dni&key=${BuildConfig.PERUDEVS_KEY}"
            )
            .build()
        return try {
            val response = client.newCall(request).execute()
            if (response.isSuccessful) {
                JSONObject(response.body?.string() ?: "").optJSONObject("resultado")
                    ?.optString("fecha_nacimiento") ?: ""
            } else ""
        } catch (e: Exception) {
            ""
        }
    }
}

@Composable
fun RegisterScreen(onRegisterSuccess: () -> Unit, viewModel: RegisterViewModel = viewModel()) {
    // Manejar el botón "Atrás" del celular para regresar al paso 1 si está en el 2
    BackHandler(enabled = viewModel.step == 2) {
        viewModel.step = 1
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ROscuro)
            .statusBarsPadding()
    ) {
        // Cabecera
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.20f), contentAlignment = Alignment.Center
        ) {
            Text(
                "EMPIEZA A SER PARTE DE\nLA SEGURIDAD CHINCHANA!",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
        }

        // Contenedor Blanco
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.80f)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
                )
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Animación suave entre pasos
            Crossfade(targetState = viewModel.step, label = "") { currentStep ->
                if (currentStep == 1) {
                    StepPersonalData(viewModel)
                } else {
                    StepAccountData(viewModel, onRegisterSuccess)
                }
            }
        }
    }
}

@Composable
fun StepPersonalData(viewModel: RegisterViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            "Mis Datos",
            color = ROscuro,
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFontFamily,
            fontSize = 26.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Campo de búsqueda DNI
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = viewModel.dni,
                onValueChange = { viewModel.updateDni(it) },
                placeholder = { Text("Ingresa tu DNI", fontWeight = FontWeight.Medium) },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(0.8f)
                    .fillMaxHeight(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ROscuro,
                    focusedLabelColor = ROscuro,
                    unfocusedLabelColor = Color.Gray,
                    cursorColor = ROscuro,
                    focusedLeadingIconColor = ROscuro,
                    unfocusedLeadingIconColor = Color.Gray,
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = { viewModel.fetchDniData() },
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(0.2f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (viewModel.isLoading) Color.Transparent else ROscuro),
                enabled = !viewModel.isLoading
            ) {
                if (viewModel.isLoading) CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = ROscuro
                )
                else Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        // Contenedor animado para los datos cargados
        AnimatedVisibility(
            visible = viewModel.dataLoaded,
            enter = fadeIn() + expandVertically(expandFrom = Alignment.Top) + slideInVertically()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.height(16.dp))

                CampoTextoSimple(viewModel.names, {}, "Nombre Completo", true)

                Row {
                    Box(Modifier.weight(1f)) {
                        CampoTextoSimple(viewModel.birthDate, {}, "Nacimiento", true)
                    }
                    Spacer(Modifier.width(8.dp))
                    Box(Modifier.weight(1f)) {
                        CampoTextoSimple(viewModel.department, {}, "Departamento", true)
                    }
                }

                Row {
                    Box(Modifier.weight(1f)) {
                        CampoTextoSimple(viewModel.province, {}, "Provincia", true)
                    }
                    Spacer(Modifier.width(8.dp))
                    Box(Modifier.weight(1f)) {
                        CampoTextoSimple(viewModel.district, {}, "Distrito", true)
                    }
                }

                CampoTextoSimple(viewModel.address, {}, "Dirección", true)

                Spacer(modifier = Modifier.height(16.dp))

                // Botón Siguiente
                Button(
                    onClick = { viewModel.step = 2 },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ROscuro),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Siguiente", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}
@Composable
fun StepAccountData(viewModel: RegisterViewModel, onRegisterSuccess: () -> Unit) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Text("Crear Cuenta",
            color = ROscuro,
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFontFamily,
            fontSize = 26.sp,
            modifier = Modifier.padding(bottom = 16.dp))
        Spacer(modifier = Modifier.height(8.dp))
        // --- Celular ---
        OutlinedTextField(
            value = viewModel.phone,
            onValueChange = { newValue ->
                viewModel.phone = newValue.filter { it.isDigit() }.take(9)
            },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
            label = { Text("Celular", fontWeight = FontWeight.Medium) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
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

        // --- Correo ---
        OutlinedTextField(
            value = viewModel.email,
            onValueChange = { viewModel.email = it },
            label = { Text("Correo", fontWeight = FontWeight.Medium) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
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

        // --- Contraseña ---
        OutlinedTextField(
            value = viewModel.password,
            onValueChange = { viewModel.password = it },
            label = { Text("Contraseña", fontWeight = FontWeight.Medium) },
            placeholder = { Text("") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                        null
                    )
                }
            },
            modifier = Modifier

                .fillMaxWidth(),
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

        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Checkbox(
                checked = viewModel.isAccepted,
                onCheckedChange = { viewModel.isAccepted = it },
                colors = CheckboxDefaults.colors(checkedColor = ROscuro)
            )

            Text(
                text = "Acepto los términos y condiciones",
                fontSize = 12.sp, fontWeight = FontWeight.Medium, fontFamily = PoppinsFontFamily,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = onRegisterSuccess,
            enabled = viewModel.isAccepted,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ROscuro),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "Registrarme",
                color = Color.White,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
        }

        TextButton(
            onClick = { viewModel.step = 1 }, modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Regresar", color = Color.Gray, fontWeight = FontWeight.Medium, fontSize = 16.sp)
        }
    }
}

@Composable
fun CampoTextoSimple(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    readOnly: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        readOnly = readOnly,
        label = { Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        singleLine = true,
        visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = ROscuro,
            focusedLabelColor = ROscuro,
            unfocusedLabelColor = Color.Gray,
            cursorColor = ROscuro
        )
    )
}
@Preview(showBackground = true, device = "id:pixel_3", showSystemUi = true, fontScale = 1.1f)
//@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun RegisterPreview() {
    SOSChinchaTheme { RegisterScreen(onRegisterSuccess = {}) }
}