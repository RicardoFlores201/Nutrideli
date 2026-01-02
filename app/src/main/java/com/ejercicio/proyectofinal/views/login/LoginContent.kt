package com.ejercicio.proyectofinal.views.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ejercicio.proyectofinal.components.Alert
import com.ejercicio.proyectofinal.navigation.AppScreen
import com.ejercicio.proyectofinal.viewModel.LoginMethod
import com.ejercicio.proyectofinal.viewModel.LoginViewModel

@Composable
fun LoginContent(
    navController: NavHostController,
    loginVM: LoginViewModel,
    modifier: Modifier = Modifier
) {
    val bg = Brush.verticalGradient(
        listOf(
            Color(0xFF05060A),
            Color(0xFF0A0D14),
            Color(0xFF05060A)
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp)
                .padding(top = 22.dp, bottom = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Título
            Text(
                text = "Inicia sesión",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 14.dp)
            )

            // Selector Teléfono / Correo (bien alineado)
            SegmentedSelector(
                left = "Teléfono",
                right = "Correo electrónico",
                selectedRight = (loginVM.loginMethod == LoginMethod.EMAIL),
                onLeftClick = { loginVM.selectPhone() },
                onRightClick = { loginVM.selectEmail() }
            )

            Spacer(Modifier.height(14.dp))

            // FORM según método
            if (loginVM.loginMethod == LoginMethod.PHONE) {
                PhoneRow(
                    countryCode = loginVM.countryCode,
                    onCountryClick = {
                        // Aquí luego puedes abrir un Dialog/BottomSheet de países.
                        // Por ahora solo está "clickeable" y el UI queda perfecto.
                    },
                    phone = loginVM.phone,
                    onPhoneChange = loginVM::onPhoneChange
                )
            } else {
                DefaultOutlinedField(
                    value = loginVM.email,
                    onValueChange = loginVM::onEmailChange,
                    placeholder = "Correo electrónico",
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                    keyboardType = KeyboardType.Email
                )
            }

            Spacer(Modifier.height(12.dp))

            // Password (se mantiene en ambos, como tu pantalla actual)
            DefaultOutlinedField(
                value = loginVM.password,
                onValueChange = loginVM::onPasswordChange,
                placeholder = "Contraseña",
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                keyboardType = KeyboardType.Password,
                isPassword = true
            )

            Spacer(Modifier.height(18.dp))

            // Botón principal
            val primaryText = if (loginVM.loginMethod == LoginMethod.PHONE) "Siguiente" else "Iniciar sesión"
            Button(
                onClick = {
                    if (loginVM.loginMethod == LoginMethod.PHONE) {
                        loginVM.loginWithPhonePlaceholder()
                    } else {
                        loginVM.loginWithEmailPassword {
                            navController.navigate(AppScreen.HomeView.route)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2F5BFF))
            ) {
                Text(primaryText, fontWeight = FontWeight.SemiBold)
            }

            Spacer(Modifier.height(18.dp))

            // Separador "Continuar con"
            OrDivider(text = "Continuar con")

            Spacer(Modifier.height(14.dp))

            // Google
            OutlinedButton(
                onClick = {
                    loginVM.loginWithGoogle(navController.context) {
                        navController.navigate(AppScreen.HomeView.route)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.dp, Color(0xFF2A2F3A)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text("Google", fontWeight = FontWeight.SemiBold)
            }

            Spacer(Modifier.height(12.dp))

            // GitHub (necesita Activity real; en Compose normalmente la obtienes de context)
            OutlinedButton(
                onClick = {
                    // IMPORTANTÍSIMO: loginWithGithub requiere ComponentActivity.
                    // Si tu contexto es una Activity, cásting seguro:
                    val activity = navController.context as? androidx.activity.ComponentActivity
                    if (activity != null) {
                        loginVM.loginWithGithub(activity) {
                            navController.navigate(AppScreen.HomeView.route)
                        }
                    } else {
                        loginVM.openAlert("No se pudo obtener la Activity para iniciar sesión con GitHub.")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.dp, Color(0xFF2A2F3A)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text("GitHub", fontWeight = FontWeight.SemiBold)
            }

            Spacer(Modifier.height(18.dp))

            // ✅ REGISTRARSE (ya no se va hasta abajo)
            RegisterRow(
                onRegisterClick = {
                    navController.navigate(AppScreen.Signup.route)
                }
            )

            // Espacio final (solo para que no quede “pegado” al borde)
            Spacer(Modifier.height(12.dp))
        }

        // Alertas
        if (loginVM.showAlert) {
            Alert(
                title = "Alerta",
                message = loginVM.alertMessage,
                confirmText = "Aceptar",
                onConfirmClick = { loginVM.closeAlert() }
            ) {}
        }
    }
}

// -------------------- UI Helpers --------------------

@Composable
private fun SegmentedSelector(
    left: String,
    right: String,
    selectedRight: Boolean,
    onLeftClick: () -> Unit,
    onRightClick: () -> Unit
) {
    val container = Color(0xFF141822)
    val selected = Color(0xFF2A2F3A)
    val unselectedText = Color(0xFFB7BDC9)
    val selectedText = Color.White

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        shape = RoundedCornerShape(24.dp),
        color = container,
        border = BorderStroke(1.dp, Color(0xFF1F2430))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Segment(
                text = left,
                selected = !selectedRight,
                selectedColor = selected,
                selectedText = selectedText,
                unselectedText = unselectedText,
                onClick = onLeftClick,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(6.dp))
            Segment(
                text = right,
                selected = selectedRight,
                selectedColor = selected,
                selectedText = selectedText,
                unselectedText = unselectedText,
                onClick = onRightClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun Segment(
    text: String,
    selected: Boolean,
    selectedColor: Color,
    selectedText: Color,
    unselectedText: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = if (selected) selectedColor else Color.Transparent
    val fg = if (selected) selectedText else unselectedText

    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = fg, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun PhoneRow(
    countryCode: String,
    onCountryClick: () -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Prefijo (chip) - ya no se ve raro
        Surface(
            onClick = onCountryClick,
            modifier = Modifier
                .height(56.dp)
                .width(92.dp),
            shape = RoundedCornerShape(14.dp),
            color = Color(0xFF0F1219),
            border = BorderStroke(1.dp, Color(0xFF232838))
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = null,
                    tint = Color(0xFFB7BDC9),
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = countryCode,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = Color(0xFFB7BDC9),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(Modifier.width(10.dp))

        // Número de teléfono
        DefaultOutlinedField(
            value = phone,
            onValueChange = onPhoneChange,
            placeholder = "Número de teléfono",
            leadingIcon = null,
            keyboardType = KeyboardType.Phone,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun DefaultOutlinedField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: (@Composable (() -> Unit))?,
    keyboardType: KeyboardType,
    isPassword: Boolean = false,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp),
        singleLine = true,
        placeholder = { Text(placeholder, color = Color(0xFF8B92A1)) },
        leadingIcon = leadingIcon,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFF232838),
            focusedBorderColor = Color(0xFF2F5BFF),
            unfocusedContainerColor = Color(0xFF0F1219),
            focusedContainerColor = Color(0xFF0F1219),
            cursorColor = Color(0xFF2F5BFF),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        visualTransformation = if (isPassword) androidx.compose.ui.text.input.PasswordVisualTransformation()
        else androidx.compose.ui.text.input.VisualTransformation.None
    )
}

@Composable
private fun OrDivider(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Divider(modifier = Modifier.weight(1f), color = Color(0xFF202536))
        Text(
            text = text,
            color = Color(0xFF9AA2B1),
            fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
        Divider(modifier = Modifier.weight(1f), color = Color(0xFF202536))
    }
}

@Composable
private fun RegisterRow(onRegisterClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("¿No tienes una cuenta? ", color = Color(0xFFB7BDC9), fontSize = 13.sp)
        Text(
            "Registrarse",
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { onRegisterClick() }
        )
    }
}
