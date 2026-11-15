package com.example.fantasychampions.ui.pantallas

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fantasychampions.data.JugadoresData
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.model.fechaTexto
import com.example.fantasychampions.ui.componentes.CampoDesplegable
import java.util.Date
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormulario(alGuardar: (Partido) -> Unit, alVolver: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var club by remember { mutableStateOf("") }
    var rival by remember { mutableStateOf("") }
    val posiciones = remember { mutableStateListOf<String>() }
    var goles by remember { mutableStateOf(0f) }
    var dia by remember { mutableStateOf<Long?>(null) }
    var calendario by remember { mutableStateOf(false) }
    var mostrarError by remember { mutableStateOf(false) }

    val jugadoresDelClub = JugadoresData.jugadores.filter { it.club == club }

    fun guardar() {
        val jugador = jugadoresDelClub.find { it.nombre == nombre }
        val fecha = dia
        if (jugador == null || rival.isBlank() || posiciones.isEmpty() || fecha == null) {
            mostrarError = true
            return
        }
        alGuardar(Partido(0, jugador, rival, posiciones.toList(), goles.roundToInt(), Date(fecha)))
    }

    BackHandler(enabled = !calendario) { guardar() }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = ::guardar) { Text("← Guardar") }
            Text("Añadir partido", style = MaterialTheme.typography.headlineSmall)
        }
        CampoDesplegable("Club", club, JugadoresData.clubesConJugadores) {
            if (club != it) {
                club = it
                nombre = ""
                if (rival == club) rival = ""
            }
        }
        if (club.isNotEmpty()) {
            CampoDesplegable("Jugador", nombre, jugadoresDelClub.map { it.nombre }) {
                nombre = it
            }
        }
        CampoDesplegable("Rival", rival, JugadoresData.clubes.filter { it != club }, buscar = true) {
            rival = it
        }

        Text("Posiciones", style = MaterialTheme.typography.titleMedium)
        for (posicion in JugadoresData.posiciones) {
            val marcada = posicion in posiciones
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = marcada,
                    onClick = {
                        if (marcada) posiciones.remove(posicion) else posiciones.add(posicion)
                    }
                )
                Text(posicion)
            }
        }
        Text("Goles: ${goles.roundToInt()}", style = MaterialTheme.typography.titleMedium)
        Slider(value = goles, onValueChange = { goles = it }, valueRange = 0f..10f, steps = 9)
        OutlinedButton(onClick = { calendario = true }) {
            Text(dia?.let { "Fecha: ${fechaTexto(Date(it))}" } ?: "Elegir fecha")
        }
        if (mostrarError) {
            Text(
                "Selecciona jugador, club, rival, fecha y al menos una posición.",
                color = MaterialTheme.colorScheme.error
            )
        }
        TextButton(onClick = alVolver) { Text("Cancelar") }
    }

    if (calendario) {
        val estado = rememberDatePickerState(initialSelectedDateMillis = dia)
        DatePickerDialog(
            onDismissRequest = { calendario = false },
            confirmButton = {
                TextButton(
                    enabled = estado.selectedDateMillis != null,
                    onClick = {
                        dia = estado.selectedDateMillis
                        calendario = false
                    }
                ) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { calendario = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = estado)
        }
    }
}
