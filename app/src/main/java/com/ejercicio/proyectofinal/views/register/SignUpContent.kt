package com.ejercicio.proyectofinal.views.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ejercicio.proyectofinal.components.Alert
import com.ejercicio.proyectofinal.components.DefaultButton
import com.ejercicio.proyectofinal.components.DefaultTextField
import com.ejercicio.proyectofinal.navigation.AppScreen
import com.ejercicio.proyectofinal.viewModel.LoginViewModel
import com.ejercicio.proyectofinal.R

@Composable
fun SignUpContent(
    navController: NavHostController, loginVM: LoginViewModel
){
    val focusManager = LocalFocusManager.current
    Column(
        modifier = Modifier.fillMaxSize().pointerInput(Unit){
            detectTapGestures(onTap = {
                focusManager.clearFocus()
            })
        },
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        BoxHeader()
        CardForm(navController, loginVM)
    }
}

@Composable
fun BoxHeader(){
    Box(
        modifier = Modifier
            .padding(start = 40.dp, end = 40.dp, top = 80.dp)
            .height(180.dp)
            .background(Color.Gray)
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                modifier = Modifier.height(130.dp).padding(top = 60.dp),
                painter = painterResource(id = R.drawable.user),
                contentDescription = ""
            )
        }
    }
}

@Composable
fun CardForm(
    navController: NavHostController,
    loginVM: LoginViewModel
){
    var username by remember { mutableStateOf("") }
    var email by remember {mutableStateOf("")}
    var password by remember { mutableStateOf("") }
    Card(
        modifier = Modifier.padding(start = 40.dp, end = 40.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFCCC2DC))
    ){
        Column(
            modifier = Modifier.padding(10.dp)
        ){
            Text(
                modifier = Modifier.padding(
                    top = 10.dp,
                    bottom = 0.dp,
                    start = 0.dp,
                    end = 0.dp
                ),
                text = "REGISTRO",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Por favor ingresa estos datos para continuar",
                fontSize = 10.sp,
                color = Color.Gray
            )
            DefaultTextField(
                modifier = Modifier.padding(),
                value = username,
                onValueChange = {username=it},
                label = "Username",
                icon = Icons.Default.Person
            )
            DefaultTextField(
                modifier = Modifier.padding(),
                value = email,
                onValueChange = {email=it},
                label = "Email",
                icon = Icons.Default.Email,
                keyboardType = KeyboardType.Email
            )
            DefaultTextField(
                modifier = Modifier.padding(),
                value = password,
                onValueChange = {password=it},
                label = "Password",
                icon = Icons.Default.Lock,
                hideText = true
            )
            DefaultButton(
                text = "REGISTRARSE",
                onClick = {
                    loginVM.createUser(email, password, username){
                        navController.navigate(AppScreen.Login.route)
                    }
                }
            )
        }
        if (loginVM.showAlert){
            Alert(
                title = "Alerta",
                message = "Usuario no creado",
                confirmText = "Aceptar",
                onConfirmClick = {loginVM.closeAlert()}
            ) {

            }
        }
    }
}