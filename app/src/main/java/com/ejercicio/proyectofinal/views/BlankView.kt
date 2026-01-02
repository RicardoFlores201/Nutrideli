package com.ejercicio.proyectofinal.views

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import com.ejercicio.proyectofinal.navigation.AppScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun BlankView(
    navController: NavController
){
    LaunchedEffect(Unit) {
        if (!FirebaseAuth.getInstance().currentUser?.email.isNullOrBlank()){
            navController.navigate(AppScreen.HomeView.route)
        } else{
            navController.navigate(AppScreen.Login.route)
        }
    }
}