package com.example.fantasychampions.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class Partido(
    val id: Int,
    val jugador: Jugador,
    val rival: String,
    val posiciones: List<String>,
    val goles: Int,
    val fecha: Date,
    val documento: String = "",
    val creador: String = "",
    val foto: String = ""
)

fun fechaTexto(fecha: Date): String {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    formato.timeZone = TimeZone.getTimeZone("UTC")
    return formato.format(fecha)
}
