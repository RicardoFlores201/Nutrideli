package com.ejercicio.proyectofinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ejercicio.proyectofinal.navigation.AppNavigation
import com.ejercicio.proyectofinal.ui.theme.EjercicioAutenticacionTheme
import com.ejercicio.proyectofinal.viewModel.LoginViewModel
import com.ejercicio.proyectofinal.viewModel.NotesViewModel
import com.ejercicio.proyectofinal.viewModel.RestaurantAuthViewModel

class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        val loginVM: LoginViewModel by viewModels()
        val notesVM: NotesViewModel by viewModels()
        val restaurantAuthViewModel: RestaurantAuthViewModel by viewModels()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjercicioAutenticacionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    navController = rememberNavController()
                    AppNavigation(navController = navController, loginVM, notesVM, restaurantAuthViewModel)
                }
            }
        }
    }
}
