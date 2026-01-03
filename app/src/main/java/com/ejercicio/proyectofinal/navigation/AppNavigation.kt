package com.ejercicio.proyectofinal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ejercicio.proyectofinal.viewModel.LoginViewModel
import com.ejercicio.proyectofinal.viewModel.NotesViewModel
import com.ejercicio.proyectofinal.viewModel.RestaurantAuthViewModel
import com.ejercicio.proyectofinal.views.BlankView
import com.ejercicio.proyectofinal.views.login.LoginScreen
import com.ejercicio.proyectofinal.views.notes.AddNoteView
import com.ejercicio.proyectofinal.views.notes.EditNoteView
import com.ejercicio.proyectofinal.views.notes.HomeView
import com.ejercicio.proyectofinal.views.register.SignUpScreen
import com.ejercicio.proyectofinal.views.restaurant.RestaurantDashboardScreen
import com.ejercicio.proyectofinal.views.restaurant.RestaurantLoginScreen
import com.ejercicio.proyectofinal.views.restaurant.RestaurantSignUpScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    loginVM: LoginViewModel,
    notesVM: NotesViewModel,
    restaurantVM: RestaurantAuthViewModel
){
    NavHost(navController = navController, startDestination = AppScreen.Blank.route){
        composable(AppScreen.Blank.route){
            BlankView(navController)
        }
        composable(route = AppScreen.Login.route){
            LoginScreen(navController, loginVM)
        }
        composable(route = AppScreen.Signup.route){
            SignUpScreen(navController, loginVM)
        }
        composable(route = AppScreen.HomeView.route){
            HomeView(navController, notesVM)
        }

        composable(AppScreen.AddNoteView.route){
            AddNoteView(navController, notesVM)
        }
        composable(AppScreen.EditNoteView.route, arguments = listOf(
            navArgument("idDoc"){type = NavType.StringType}
        )){
            val idDoc = it.arguments?.getString("idDoc") ?: ""
            EditNoteView(navController, notesVM, idDoc)
        }

        composable("restaurant_signup") {
            RestaurantSignUpScreen(
                navController = navController,
                restaurantVM = restaurantVM
            )
        }

        composable("restaurant_login") {
            RestaurantLoginScreen(
                navController = navController,
                restaurantVM = restaurantVM
            )
        }

        composable("restaurant_dashboard") {
            RestaurantDashboardScreen(
                navController = navController,
                restaurantVM = restaurantVM
            )
        }
    }

}