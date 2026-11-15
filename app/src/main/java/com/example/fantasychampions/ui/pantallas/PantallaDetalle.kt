package com.example.fantasychampions.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.model.fechaTexto
import java.util.Locale

@Composable
fun PantallaDetalle(partido: Partido, historial: List<Partido>, alVolver: () -> Unit) {
    val totalGoles = historial.sumOf { it.goles }
    val media = totalGoles.toDouble() / historial.size

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = alVolver) { Text("← Volver") }
        Image(
            painter = painterResource(partido.jugador.imagen),
            contentDescription = partido.jugador.nombre,
            modifier = Modifier.size(150.dp)
        )
        Text(partido.jugador.nombre, style = MaterialTheme.typography.headlineMedium)
        Text(partido.jugador.club, style = MaterialTheme.typography.titleMedium)
        Text("Partidos registrados: ${historial.size}")
        Text("Media de goles: ${String.format(Locale.forLanguageTag("es-ES"), "%.2f", media)}")
        HorizontalDivider()
        Text("Partido seleccionado", style = MaterialTheme.typography.titleLarge)
        Text("Contra ${partido.rival} · ${fechaTexto(partido.fecha)}")
        Text("Posiciones: ${partido.posiciones.joinToString()}")
        Text("Goles: ${partido.goles}")
        HorizontalDivider()
        Text("Sobre el jugador", style = MaterialTheme.typography.titleLarge)
        Text(partido.jugador.descripcion)
    }
}
