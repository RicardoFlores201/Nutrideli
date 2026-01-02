package com.ejercicio.proyectofinal.views.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun LoginBottomBar(
    navController: NavHostController){
    Row(
        modifier = Modifier.fillMaxSize().padding(bottom = 20.dp),
        horizontalArrangement = Arrangement.Center
    ){
        Text(
            text = "¿No tienes cuenta?",
            fontSize = 14.sp,
            color = Color(0xFFCCC2DC)
        )
        Spacer(modifier = Modifier.width(7.dp))
        Text(
            text = "REGÍSTRATE AQUÍ",
            color = Color.Black,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}