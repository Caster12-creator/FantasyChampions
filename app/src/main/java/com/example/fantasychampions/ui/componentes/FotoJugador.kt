package com.example.fantasychampions.ui.componentes

import android.widget.ImageView
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.viewinterop.AndroidView
import com.bumptech.glide.Glide
import com.example.fantasychampions.model.Partido

@Composable
fun FotoJugador(partido: Partido, modifier: Modifier = Modifier) {
    if (partido.foto.isBlank()) {
        Image(painterResource(partido.jugador.imagen), partido.jugador.nombre, modifier)
    } else {
        AndroidView(
            modifier = modifier,
            factory = { ImageView(it) },
            update = { vista ->
                vista.contentDescription = partido.jugador.nombre
                Glide.with(vista).load(partido.foto)
                    .error(partido.jugador.imagen).fitCenter().into(vista)
            }
        )
    }
}
