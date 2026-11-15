package com.example.fantasychampions.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.fantasychampions.data.JugadoresData
import com.example.fantasychampions.ui.pantallas.PantallaDetalle
import com.example.fantasychampions.ui.pantallas.PantallaFormulario
import com.example.fantasychampions.ui.pantallas.PantallaLista

@Composable
fun Navigation() {
    val pila = rememberNavBackStack(Lista)
    // Guardo la lista aquí porque las tres pantallas trabajan con los mismos partidos.
    val partidos = remember { JugadoresData.partidos.toMutableStateList() }

    val siguienteId = remember { mutableIntStateOf(JugadoresData.partidos.size + 1) }

    NavDisplay(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding(),
        backStack = pila,
        onBack = { pila.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Lista> {
                PantallaLista(
                    partidos = partidos,
                    alAnadir = { pila.add(NuevoPartido) },
                    alAbrir = { pila.add(Detalle(it)) },
                    alBorrar = { ids -> partidos.removeAll { it.id in ids } }
                )
            }
            entry<NuevoPartido> {
                PantallaFormulario(
                    alGuardar = { partido ->
                        partidos.add(partido.copy(id = siguienteId.intValue))
                        siguienteId.intValue++
                        pila.removeLastOrNull()
                    },
                    alVolver = { pila.removeLastOrNull() }
                )
            }
            entry<Detalle> { destino ->
                val partido = partidos.find { it.id == destino.idPartido }
                if (partido != null) {
                    val historial = partidos.filter { it.jugador == partido.jugador }
                    PantallaDetalle(partido, historial) { pila.removeLastOrNull() }
                } else {
                    TextButton(onClick = { pila.removeLastOrNull() }) {
                        Text("Volver a los partidos")
                    }
                }
            }
        }
    )
}
