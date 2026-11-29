package com.example.fantasychampions.shared

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.fantasychampions.data.FirebaseRepository
import com.example.fantasychampions.model.Partido

class PartidosViewModel : ViewModel() {
    private val repositorio = FirebaseRepository()
    var partidos by mutableStateOf(emptyList<Partido>())
        private set
    var mensaje by mutableStateOf("")
        private set
    var guardando by mutableStateOf(false)
        private set

    private val escucha = repositorio.escuchar({ partidos = it }, { mensaje = it })

    fun guardar(partido: Partido, usuario: String, alTerminar: () -> Unit) {
        if (guardando) return
        guardando = true
        mensaje = ""
        repositorio.guardar(partido, usuario).addOnCompleteListener {
            guardando = false
            if (it.isSuccessful) alTerminar()
            else mensaje = "No se pudo guardar el partido."
        }
    }

    fun borrar(ids: List<String>) {
        mensaje = ""
        repositorio.borrar(ids).addOnFailureListener {
            mensaje = "No se pudieron borrar los partidos."
        }
    }

    override fun onCleared() {
        escucha.remove()
        super.onCleared()
    }
}
