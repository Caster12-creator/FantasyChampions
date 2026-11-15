package com.example.fantasychampions.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fantasychampions.data.JugadoresData
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.ui.componentes.CampoDesplegable
import com.example.fantasychampions.ui.componentes.TarjetaPartido

@Composable
fun PantallaLista(
    partidos: List<Partido>,
    alAnadir: () -> Unit,
    alAbrir: (Int) -> Unit,
    alBorrar: (List<Int>) -> Unit
) {
    var club by rememberSaveable { mutableStateOf("") }
    var modoBorrar by remember { mutableStateOf(false) }
    var confirmar by remember { mutableStateOf(false) }
    val seleccionados = remember { mutableStateListOf<Int>() }

    val visibles = partidos.filter { club.isEmpty() || it.jugador.club == club }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (modoBorrar) {
                    TextButton(onClick = alAnadir, enabled = false) { Text("Añadir") }
                } else {
                    ExtendedFloatingActionButton(onClick = alAnadir) { Text("Añadir") }
                }
                ExtendedFloatingActionButton(onClick = {
                    if (!modoBorrar) {
                        modoBorrar = true
                    } else {
                        confirmar = true
                    }
                }) { Text(if (modoBorrar) "Confirmar borrado" else "Borrar") }
            }
        }
    ) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Fantasy Champions", style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(top = 16.dp))
            CampoDesplegable(
                etiqueta = "Buscar por club",
                valor = club,
                opciones = listOf("Todos los clubes") + JugadoresData.clubes,
                buscar = true
            ) {
                club = if (it == "Todos los clubes") "" else it
            }
            Text(
                if (modoBorrar) "Seleccionados para borrar: ${seleccionados.size}"
                else "Partidos registrados · ${visibles.size}",
                style = MaterialTheme.typography.titleSmall
            )
            LazyColumn(
                contentPadding = PaddingValues(bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(visibles, key = { it.id }) { partido ->
                    TarjetaPartido(partido, modoBorrar, partido.id in seleccionados) {
                        if (modoBorrar) {
                            if (!seleccionados.remove(partido.id)) {
                                seleccionados.add(partido.id)
                            }
                        } else {
                            alAbrir(partido.id)
                        }
                    }
                }
                if (visibles.isEmpty()) {
                    item { Text("No hay partidos registrados para mostrar.") }
                }
            }
        }
    }

    if (confirmar) {
        AlertDialog(
            onDismissRequest = { confirmar = false },
            title = { Text("Borrar partidos") },
            text = {
                Text(if (seleccionados.isEmpty()) "Marca los partidos que quieras borrar."
                    else "Se borrarán los partidos seleccionados (${seleccionados.size}).")
            },
            confirmButton = {
                TextButton(
                    enabled = seleccionados.isNotEmpty(),
                    onClick = {
                        alBorrar(seleccionados)
                        seleccionados.clear()
                        confirmar = false
                        modoBorrar = false
                    }
                ) { Text("Borrar") }
            },
            dismissButton = {
                TextButton(onClick = {
                    confirmar = false
                    modoBorrar = false
                    seleccionados.clear()
                }) { Text("Cancelar") }
            }
        )
    }
}
