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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasychampions.shared.FormularioViewModel
import com.example.fantasychampions.data.JugadoresData
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.model.fechaTexto
import com.example.fantasychampions.ui.componentes.CampoDesplegable
import java.util.Date
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormulario(
    inicial: Partido?,
    guardando: Boolean,
    alGuardar: (Partido, () -> Unit) -> Unit,
    alVolver: () -> Unit
) {
    val estado: FormularioViewModel = viewModel(key = inicial?.documento ?: "nuevo")
    LaunchedEffect(estado) { estado.preparar(inicial) }

    val jugadoresDelClub = JugadoresData.jugadores.filter { it.club == estado.club }

    fun guardar() {
        if (guardando) return
        val jugador = jugadoresDelClub.find { it.nombre == estado.nombre }
        val fecha = estado.dia
        if (jugador == null || estado.rival.isBlank() || estado.posiciones.isEmpty() || fecha == null) {
            estado.mostrarError = true
            return
        }
        alGuardar(Partido(0, jugador, estado.rival, estado.posiciones.toList(), estado.goles.roundToInt(), Date(fecha),
            documento = inicial?.documento.orEmpty(), foto = estado.foto.trim())) {
            estado.limpiar()
            alVolver()
        }
    }

    BackHandler(enabled = !estado.calendario) { guardar() }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = ::guardar, enabled = !guardando) { Text("← Guardar") }
            Text(if (inicial == null) "Añadir partido" else "Editar partido", style = MaterialTheme.typography.headlineSmall)
        }
        CampoDesplegable("Club", estado.club, JugadoresData.clubesConJugadores) {
            if (estado.club != it) {
                estado.club = it
                estado.nombre = ""
                if (estado.rival == estado.club) estado.rival = ""
            }
        }
        if (estado.club.isNotEmpty()) {
            CampoDesplegable("Jugador", estado.nombre, jugadoresDelClub.map { it.nombre }) {
                estado.nombre = it
            }
        }
        CampoDesplegable("Rival", estado.rival, JugadoresData.clubes.filter { it != estado.club }, buscar = true) {
            estado.rival = it
        }

        OutlinedTextField(estado.foto, { estado.foto = it }, label = { Text("URL de la foto (opcional)") })

        Text("Posiciones", style = MaterialTheme.typography.titleMedium)
        for (posicion in JugadoresData.posiciones) {
            val marcada = posicion in estado.posiciones
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = marcada,
                    onClick = {
                        if (marcada) estado.posiciones.remove(posicion) else estado.posiciones.add(posicion)
                    }
                )
                Text(posicion)
            }
        }
        Text("Goles: ${estado.goles.roundToInt()}", style = MaterialTheme.typography.titleMedium)
        Slider(value = estado.goles, onValueChange = { estado.goles = it }, valueRange = 0f..10f, steps = 9)
        OutlinedButton(onClick = { estado.calendario = true }) {
            Text(estado.dia?.let { "Fecha: ${fechaTexto(Date(it))}" } ?: "Elegir fecha")
        }
        if (estado.mostrarError) {
            Text(
                "Selecciona jugador, club, rival, fecha y al menos una posición.",
                color = MaterialTheme.colorScheme.error
            )
        }
        TextButton(enabled = !guardando, onClick = {
            estado.limpiar()
            alVolver()
        }) { Text("Cancelar") }
    }

    if (estado.calendario) {
        val selector = rememberDatePickerState(initialSelectedDateMillis = estado.dia)
        DatePickerDialog(
            onDismissRequest = { estado.calendario = false },
            confirmButton = {
                TextButton(
                    enabled = selector.selectedDateMillis != null,
                    onClick = {
                        estado.dia = selector.selectedDateMillis
                        estado.calendario = false
                    }
                ) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { estado.calendario = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = selector)
        }
    }
}
