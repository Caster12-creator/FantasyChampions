package com.example.fantasychampions.ui.componentes

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CampoDesplegable(
    etiqueta: String,
    valor: String,
    opciones: List<String>,
    buscar: Boolean = false,
    alSeleccionar: (String) -> Unit
) {
    var abierto by remember { mutableStateOf(false) }
    var consulta by remember { mutableStateOf("") }
    val resultados = opciones.filter { it.startsWith(consulta.trim(), ignoreCase = true) }

    Box {
        OutlinedButton(
            onClick = {
                consulta = ""
                abierto = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (valor.isEmpty()) etiqueta else "$etiqueta · $valor")
        }

        DropdownMenu(
            expanded = abierto,
            onDismissRequest = { abierto = false },
            modifier = Modifier.widthIn(min = 240.dp).heightIn(max = 320.dp)
        ) {
            if (buscar) {
                OutlinedTextField(
                    value = consulta,
                    onValueChange = { consulta = it },
                    label = { Text("Buscar") },
                    singleLine = true
                )
            }

            for (opcion in resultados) {
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        alSeleccionar(opcion)
                        abierto = false
                    }
                )
            }
        }
    }
}
