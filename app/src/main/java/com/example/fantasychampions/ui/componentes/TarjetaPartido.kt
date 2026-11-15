package com.example.fantasychampions.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.fantasychampions.model.Partido
import com.example.fantasychampions.model.fechaTexto

@Composable
fun TarjetaPartido(
    partido: Partido,
    modoBorrar: Boolean,
    seleccionado: Boolean,
    alPulsar: () -> Unit
) {
    val color = when (partido.jugador.club) {
        "Real Madrid" -> Color(61, 55, 91)
        "Manchester City" -> Color(22, 63, 85)
        "Barcelona" -> Color(41, 62, 116)
        "Arsenal" -> Color(84, 46, 38)
        "Aston Villa" -> Color(84, 53, 38)
        "Como" -> Color(61, 84, 38)
        "Liverpool" -> Color(38, 84, 77)
        "PSG" -> Color(38, 53, 84)
        else -> Color(25, 38, 65)
    }

    Card(
        onClick = alPulsar,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color, contentColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(partido.jugador.imagen),
                contentDescription = partido.jugador.nombre,
                modifier = Modifier.size(62.dp)
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(partido.jugador.nombre, style = MaterialTheme.typography.titleMedium)
                Text("${partido.jugador.club} · ${partido.rival}", style = MaterialTheme.typography.bodySmall)
                Text(fechaTexto(partido.fecha), style = MaterialTheme.typography.bodySmall)
            }
            if (modoBorrar) {
                Checkbox(checked = seleccionado, onCheckedChange = null)
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${partido.goles}", style = MaterialTheme.typography.headlineSmall)
                    Text("goles", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
