package com.example.fantasychampions.shared

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.fantasychampions.model.Partido

class FormularioViewModel : ViewModel() {
    var nombre by mutableStateOf("")
    var club by mutableStateOf("")
    var rival by mutableStateOf("")
    val posiciones = mutableStateListOf<String>()
    var goles by mutableStateOf(0f)
    var dia by mutableStateOf<Long?>(null)
    var calendario by mutableStateOf(false)
    var mostrarError by mutableStateOf(false)
    var foto by mutableStateOf("")
    private var preparado = false

    fun preparar(partido: Partido?) {
        if (preparado) return
        preparado = true
        if (partido != null) {
            nombre = partido.jugador.nombre
            club = partido.jugador.club
            rival = partido.rival
            posiciones.addAll(partido.posiciones)
            goles = partido.goles.toFloat()
            dia = partido.fecha.time
            foto = partido.foto
        }
    }

    fun limpiar() {
        nombre = ""
        club = ""
        rival = ""
        posiciones.clear()
        goles = 0f
        dia = null
        calendario = false
        mostrarError = false
        foto = ""
        preparado = false
    }
}
