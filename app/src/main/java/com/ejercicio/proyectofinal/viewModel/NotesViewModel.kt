package com.ejercicio.proyectofinal.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ejercicio.proyectofinal.model.NoteState
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class NotesViewModel: ViewModel() {
    private val auth: FirebaseAuth = Firebase.auth
    private val firestore = Firebase.firestore
    private val _notesData = MutableStateFlow<List<NoteState>>(emptyList())
    val notesData: StateFlow<List<NoteState>> = _notesData

    var state by mutableStateOf(NoteState())
        private set

    fun onValue(value: String, text: String){
        when(text){
            "title" -> state = state.copy(title = value)
            "note" -> state = state.copy(note = value)
        }
    }

    fun fetchNotes(){
        val email = auth.currentUser?.email
        firestore.collection("Notes")
            .whereEqualTo("emailUser", email.toString())
            .addSnapshotListener { querySnapshot, error ->
                if (error != null){
                    return@addSnapshotListener
                }
                val documents = mutableListOf<NoteState>()
                if(querySnapshot != null){
                    for (document in querySnapshot){
                        val myDocument = document.toObject(NoteState::class.java)
                            .copy(idDoc = document.id)
                        documents.add(myDocument)
                    }
                }
                _notesData.value = documents
            }
    }

    fun saveNewNote(title: String, note: String, onSuccess: ()-> Unit){
        val email = auth.currentUser?.email
        viewModelScope.launch(Dispatchers.IO){
            try {
                val newNote = hashMapOf(
                    "title" to title,
                    "note" to note,
                    "date" to formatDate(),
                    "emailUser" to email.toString()
                )
                firestore.collection("Notes").add(newNote)
                    .addOnSuccessListener { onSuccess() }
                    .addOnFailureListener { e ->
                        Log.d("ERROR SAVE", "Error al guardar: ${e.localizedMessage}")
                    }
            } catch (e: Exception){
                Log.d("ERROR SAVE", "Error al guardar ${e.localizedMessage}")
            }
        }
    }

    private fun formatDate(): String{
        val currentDate: Date = Calendar.getInstance().time
        val res = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return res.format(currentDate)
    }

    fun getNoteByID(documentId: String){
        firestore.collection("Notes")
            .document(documentId)
            .addSnapshotListener { snapshot, error ->
                if(error != null){
                    Log.d("ERROR GET NOTE", "Error: ${error.localizedMessage}")
                    return@addSnapshotListener
                }
                if(snapshot != null && snapshot.exists()){
                    val note = snapshot.toObject(NoteState::class.java)
                    state = state.copy(
                        title = note?.title ?: "",
                        note = note?.note ?: ""
                    )
                }
            }
    }

    fun updateNote(idDoc: String, onSuccess: () -> Unit){
        viewModelScope.launch(Dispatchers.IO){
            try {
                val editNote = hashMapOf(
                    "title" to state.title,
                    "note" to state.note,
                    "date" to formatDate()
                )
                firestore.collection("Notes")
                    .document(idDoc)
                    .update(editNote as Map<String, Any>)
                    .addOnSuccessListener { onSuccess() }
                    .addOnFailureListener { e ->
                        Log.d("ERROR EN EDITAR", "Error al editar: ${e.localizedMessage}")
                    }
            } catch (e: Exception){
                Log.d("ERROR EN EDITAR", "Error al editar: ${e.localizedMessage}")
            }
        }
    }

    fun deleteNote(idDoc: String, onSuccess: () -> Unit){
        viewModelScope.launch(Dispatchers.IO){
            try {
                firestore.collection("Notes")
                    .document(idDoc)
                    .delete()
                    .addOnSuccessListener { onSuccess() }
                    .addOnFailureListener { e ->
                        Log.d("ERROR AL ELIMINAR", "Error al eliminar: ${e.localizedMessage}")
                    }
            } catch (e: Exception){
                Log.d("ERROR AL ELIMINAR", "Error al eliminar: ${e.localizedMessage}")
            }
        }
    }

    fun signOut(){
        auth.signOut()
    }
}