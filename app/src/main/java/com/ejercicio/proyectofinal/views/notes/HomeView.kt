package com.ejercicio.proyectofinal.views.notes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.ejercicio.proyectofinal.components.CardNote
import com.ejercicio.proyectofinal.navigation.AppScreen
import com.ejercicio.proyectofinal.viewModel.NotesViewModel
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavHostController, notesVM: NotesViewModel){
    LaunchedEffect(Unit) {
        notesVM.fetchNotes()
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Mis notas") },
                navigationIcon = {
                    IconButton(onClick = {
                        notesVM.signOut()
                        navController.popBackStack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(AppScreen.AddNoteView.route)
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "")
                    }
                }
            )
        }
    ) {
        pad ->
        Column(
            modifier = Modifier
                .padding(pad),
            horizontalAlignment = Alignment.CenterHorizontally){
            val datos by notesVM.notesData.collectAsState()
            LazyColumn {
                items(datos){
                    item ->
                    CardNote(title = item.title, note = item.note, date = item.date) {
                        navController.navigate("editNote/${item.idDoc}")
                    }
                }
            }
        }
    }
}