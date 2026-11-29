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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasychampions.shared.ListaViewModel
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
    alAbrir: (String) -> Unit,
    alBorrar: (List<String>) -> Unit,
    usuario: String,
    alSms: () -> Unit,
    alSalir: () -> Unit
) {
    val estado: ListaViewModel = viewModel()
    val seleccionados = estado.seleccionados

    val visibles = partidos.filter { estado.club.isEmpty() || it.jugador.club == estado.club }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (estado.modoBorrar) {
                    TextButton(onClick = alAnadir, enabled = false) { Text("Añadir") }
                } else {
                    ExtendedFloatingActionButton(onClick = alAnadir) { Text("Añadir") }
                }
                ExtendedFloatingActionButton(onClick = {
                    if (!estado.modoBorrar) {
                        estado.modoBorrar = true
                    } else {
                        estado.confirmar = true
                    }
                }) { Text(if (estado.modoBorrar) "Confirmar borrado" else "Borrar") }
            }
        }
    ) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Fantasy Champions", style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(top = 16.dp))
            Row {
                TextButton(onClick = alSms) { Text("Mejor jugador por SMS") }
                TextButton(onClick = alSalir) { Text("Cerrar sesión") }
            }
            CampoDesplegable(
                etiqueta = "Buscar por club",
                valor = estado.club,
                opciones = listOf("Todos los clubes") + JugadoresData.clubes,
                buscar = true
            ) {
                estado.club = if (it == "Todos los clubes") "" else it
            }
            Text(
                if (estado.modoBorrar) "Seleccionados para borrar: ${seleccionados.size}"
                else "Partidos registrados · ${visibles.size}",
                style = MaterialTheme.typography.titleSmall
            )
            LazyColumn(
                contentPadding = PaddingValues(bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(visibles, key = { it.documento }) { partido ->
                    TarjetaPartido(partido, estado.modoBorrar && partido.creador == usuario, partido.documento in seleccionados) {
                        if (estado.modoBorrar && partido.creador == usuario) {
                            if (!seleccionados.remove(partido.documento)) {
                                seleccionados.add(partido.documento)
                            }
                        } else if (!estado.modoBorrar) {
                            alAbrir(partido.documento)
                        }
                    }
                }
                if (visibles.isEmpty()) {
                    item { Text("No hay partidos registrados para mostrar.") }
                }
            }
        }
    }

    if (estado.confirmar) {
        AlertDialog(
            onDismissRequest = { estado.confirmar = false },
            title = { Text("Borrar partidos") },
            text = {
                Text(if (seleccionados.isEmpty()) "Marca los partidos que quieras borrar."
                    else "Se borrarán los partidos seleccionados (${seleccionados.size}).")
            },
            confirmButton = {
                TextButton(
                    enabled = seleccionados.isNotEmpty(),
                    onClick = {
                        alBorrar(seleccionados.toList())
                        seleccionados.clear()
                        estado.confirmar = false
                        estado.modoBorrar = false
                    }
                ) { Text("Borrar") }
            },
            dismissButton = {
                TextButton(onClick = {
                    estado.confirmar = false
                    estado.modoBorrar = false
                    seleccionados.clear()
                }) { Text("Cancelar") }
            }
        )
    }
}
