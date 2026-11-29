package com.example.fantasychampions.data

import com.example.fantasychampions.model.Partido
import com.google.android.gms.tasks.Task
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {
    private val db = FirebaseFirestore.getInstance()
    private val partidos = db.collection("partidos")

    fun escuchar(alCambiar: (List<Partido>) -> Unit, alFallar: (String) -> Unit) =
        partidos.addSnapshotListener { datos, error ->
            if (error != null) {
                alFallar("No se pudieron cargar los partidos.")
            } else if (datos != null) {
                val lista = datos.documents.mapNotNull { documento ->
                    val jugador = JugadoresData.jugadores.find {
                        it.nombre == documento.getString("jugador")
                    } ?: return@mapNotNull null
                    val fecha = documento.getDate("fecha") ?: return@mapNotNull null
                    val posiciones = (documento.get("posiciones") as? List<*>)
                        .orEmpty().filterIsInstance<String>()
                    Partido(
                        0, jugador, documento.getString("rival").orEmpty(), posiciones,
                        documento.getLong("goles")?.toInt() ?: 0, fecha,
                        documento.id, documento.getString("creador").orEmpty(),
                        documento.getString("foto").orEmpty()
                    )
                }
                alCambiar(lista.sortedByDescending { it.fecha })
            }
        }

    fun guardar(partido: Partido, usuario: String): Task<Void> {
        val datos = mapOf(
            "jugador" to partido.jugador.nombre,
            "rival" to partido.rival,
            "posiciones" to partido.posiciones,
            "goles" to partido.goles,
            "fecha" to partido.fecha,
            "creador" to usuario,
            "foto" to partido.foto
        )
        val documento = if (partido.documento.isEmpty()) partidos.document()
            else partidos.document(partido.documento)
        return documento.set(datos)
    }

    fun borrar(documentos: List<String>) = db.runBatch { lote ->
        for (id in documentos) lote.delete(partidos.document(id))
    }
}
