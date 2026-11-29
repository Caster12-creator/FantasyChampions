package com.example.fantasychampions.shared

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ListaViewModel : ViewModel() {
    var club by mutableStateOf("")
    var modoBorrar by mutableStateOf(false)
    var confirmar by mutableStateOf(false)
    val seleccionados = mutableStateListOf<String>()
}
