package com.ejercicio.proyectofinal.navigation


sealed class AppScreen(val route: String){
    object Blank: AppScreen("blank")
    object Login: AppScreen("login")
    object Signup: AppScreen("register")
    object HomeView: AppScreen("home")
    object AddNoteView: AppScreen("addNote")
    object EditNoteView: AppScreen("editNote/{idDoc}")
}