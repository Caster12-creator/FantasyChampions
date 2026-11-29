package com.example.fantasychampions.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.shared.PartidosViewModel
import com.example.fantasychampions.ui.pantallas.PantallaDetalle
import com.example.fantasychampions.ui.pantallas.PantallaFormulario
import com.example.fantasychampions.ui.pantallas.PantallaLista
import com.example.fantasychampions.ui.pantallas.PantallaSms

@Composable
fun Navigation(usuario: String, alSalir: () -> Unit) {
    val pila = rememberNavBackStack(Lista)
    val estado: PartidosViewModel = viewModel()
    val partidos = estado.partidos
    val volver: () -> Unit = {
        if (pila.size > 1) pila.removeLastOrNull()
    }

    val guardar: (Partido, () -> Unit) -> Unit = { partido, alGuardar ->
        estado.guardar(partido, usuario, alGuardar)
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).safeDrawingPadding()) {
        if (estado.mensaje.isNotEmpty()) {
            Text(estado.mensaje, color = MaterialTheme.colorScheme.error)
        }
        NavDisplay(
            modifier = Modifier.weight(1f),
            backStack = pila,
            onBack = volver,
            entryProvider = entryProvider {
                entry<Lista> {
                    PantallaLista(
                        partidos = partidos,
                        alAnadir = { pila.add(NuevoPartido) },
                        alAbrir = { pila.add(Detalle(it)) },
                        alBorrar = estado::borrar,
                        usuario = usuario,
                        alSms = { pila.add(EnviarSms) },
                        alSalir = alSalir
                    )
                }
                entry<NuevoPartido> {
                    PantallaFormulario(null, estado.guardando, guardar, volver)
                }
                entry<Detalle> { destino ->
                    val partido = partidos.find { it.documento == destino.idPartido }
                    if (partido != null) {
                        val historial = partidos.filter { it.jugador == partido.jugador }
                        PantallaDetalle(partido, historial, volver,
                            if (partido.creador == usuario) {
                                { pila.add(EditarPartido(partido.documento)) }
                            } else null)
                    } else {
                        TextButton(onClick = volver) { Text("Volver a los partidos") }
                    }
                }
                entry<EditarPartido> { destino ->
                    val partido = partidos.find { it.documento == destino.documento && it.creador == usuario }
                    if (partido != null) {
                        PantallaFormulario(partido, estado.guardando, guardar, volver)
                    } else {
                        TextButton(onClick = volver) { Text("Volver a los partidos") }
                    }
                }
                entry<EnviarSms> {
                    val mejor = partidos.groupBy { it.jugador.nombre }.entries
                        .maxByOrNull { (_, historial) -> historial.sumOf { it.goles } }
                    val mensaje = mejor?.let { (nombre, historial) ->
                        "Mejor jugador de Fantasy Champions: $nombre, con ${historial.sumOf { it.goles }} goles."
                    }
                    PantallaSms(mensaje, volver)
                }
            }
        )
    }
}
