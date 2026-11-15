package com.example.fantasychampions.data

import com.example.fantasychampions.R
import com.example.fantasychampions.model.Jugador
import com.example.fantasychampions.model.Partido
import java.util.GregorianCalendar
import java.util.TimeZone

object JugadoresData {
    val clubes = listOf(
        "AEK Atenas", "Arsenal", "Aston Villa", "Atlético de Madrid", "Barcelona",
        "Bayern Múnich", "Bodø/Glimt", "Borussia Dortmund", "Club Brujas", "Como",
        "Fenerbahçe", "Feyenoord", "Galatasaray", "Inter", "LASK", "Lens", "Lille",
        "Liverpool", "Manchester City", "Manchester United", "Napoli", "Oporto",
        "PSG", "PSV Eindhoven", "RB Leipzig", "Real Betis", "Real Madrid", "Roma",
        "Sabah", "Shakhtar Donetsk", "Slavia Praga", "Slovan Bratislava",
        "Sporting CP", "Stuttgart", "Viking", "Villarreal"
    ).sorted()

    val posiciones = listOf("Portero", "Defensa", "Centrocampista", "Delantero")

    private val dembele = Jugador("Ousmane Dembélé", "PSG",
        "Internacional francés que puede jugar en banda o moverse por el centro del ataque. Su regate le permite salir por los dos lados y buscar el disparo con cualquiera de los dos pies.", R.drawable.dembele)
    private val doue = Jugador("Désiré Doué", "PSG",
        "Atacante francés que puede partir desde la banda o recibir por dentro. Abrió el marcador del PSG en su visita al Villarreal en la cuarta jornada.", R.drawable.doue)

    private val mbappe = Jugador("Kylian Mbappé", "Real Madrid",
        "Delantero francés que aprovecha su velocidad para atacar el espacio. Puede jugar por el centro o arrancar desde la izquierda. Llegó a cuatro goles en las primeras cuatro jornadas.", R.drawable.mbappe)
    private val vinicius = Jugador("Vinícius Júnior", "Real Madrid",
        "Extremo brasileño que juega habitualmente por la izquierda. Desde esa banda busca el uno contra uno y puede acabar la jugada entrando al área o pasando a un compañero.", R.drawable.vinicius)

    private val saka = Jugador("Bukayo Saka", "Arsenal",
        "Extremo inglés que suele partir desde la derecha. Puede llegar a línea de fondo o recortar hacia dentro para buscar un pase o un remate con la izquierda.", R.drawable.saka)
    private val gyokeres = Jugador("Viktor Gyökeres", "Arsenal",
        "Delantero sueco que juega por el centro y busca el espacio entre los centrales. Marcó uno de los dos goles del Arsenal en el campo del Slavia de Praga.", R.drawable.gyokeres)

    private val paz = Jugador("Nico Paz", "Como",
        "Centrocampista argentino que recibe entre líneas y participa en el último pase. Marcó dos goles en la victoria del Como ante el Manchester United en la tercera jornada.", R.drawable.paz)
    private val douvikas = Jugador("Tasos Douvikas", "Como",
        "Delantero griego que busca el remate dentro del área. Marcó tres goles frente al Lens y terminó la cuarta jornada como máximo goleador de la competición, con seis tantos.", R.drawable.douvikas)

    private val raphinha = Jugador("Raphinha", "Barcelona",
        "Extremo brasileño que puede jugar en ambas bandas. También entra al área desde fuera, como en el partido contra el Aston Villa en el que marcó dos goles.", R.drawable.raphinha)
    private val yamal = Jugador("Lamine Yamal", "Barcelona",
        "Extremo español que juega desde la derecha y suele conducir hacia dentro con la izquierda. Marcó el primer gol contra el Aston Villa en la cuarta jornada.", R.drawable.yamal)

    private val jackson = Jugador("Nicolas Jackson", "Aston Villa",
        "Delantero senegalés que se mueve entre los centrales y ataca el espacio. Marcó dos goles en la primera parte de la victoria del Aston Villa contra el Fenerbahçe.", R.drawable.jackson)
    private val barkley = Jugador("Ross Barkley", "Aston Villa",
        "Centrocampista inglés que participa en la construcción de la jugada y puede llegar al área desde atrás. Marcó dos goles tras el descanso ante el Fenerbahçe.", R.drawable.barkley)

    private val haaland = Jugador("Erling Haaland", "Manchester City",
        "Delantero noruego que juega por el centro. Busca desmarques a la espalda de la defensa y suele rematar con pocos toques. Sumó cinco goles en las primeras cuatro jornadas.", R.drawable.haaland)
    private val foden = Jugador("Phil Foden", "Manchester City",
        "Jugador inglés que se mueve entre el centro del campo y el ataque. Marcó tres goles en el 5–1 del City ante el AEK de Atenas.", R.drawable.foden)

    private val wirtz = Jugador("Florian Wirtz", "Liverpool",
        "Centrocampista alemán que recibe cerca del área y conecta con los delanteros. Marcó en la remontada del Liverpool contra el Villarreal en la tercera jornada.", R.drawable.wirtz)
    private val gakpo = Jugador("Cody Gakpo", "Liverpool",
        "Atacante neerlandés que puede jugar por la izquierda o como delantero. Desde la banda puede recortar hacia el centro para terminar la jugada con su pierna derecha.", R.drawable.gakpo)

    val jugadores = listOf(
        dembele, doue, mbappe, vinicius, saka, gyokeres, paz, douvikas,
        raphinha, yamal, jackson, barkley, haaland, foden, wirtz, gakpo
    )

    val clubesConJugadores = jugadores.map { it.club }.distinct().sorted()

    private fun fecha(mes: Int, dia: Int) =
        GregorianCalendar(TimeZone.getTimeZone("UTC")).apply {
            clear()
            set(2026, mes - 1, dia)
        }.time

    private val delantero = listOf("Delantero")
    private val centrocampista = listOf("Centrocampista")

    val partidos = listOf(
        Partido(1, douvikas, "Lens", delantero, 3, fecha(11, 4)),
        Partido(2, gyokeres, "Slavia Praga", delantero, 1, fecha(11, 4)),
        Partido(3, raphinha, "Aston Villa", delantero, 2, fecha(11, 3)),
        Partido(4, doue, "Villarreal", delantero, 1, fecha(11, 3)),
        Partido(5, douvikas, "Manchester United", delantero, 1, fecha(10, 21)),
        Partido(6, foden, "AEK Atenas", centrocampista, 3, fecha(10, 20)),
        Partido(7, wirtz, "Villarreal", centrocampista, 1, fecha(10, 20)),
        Partido(8, jackson, "Fenerbahçe", delantero, 2, fecha(10, 14)),
        Partido(9, mbappe, "Inter", delantero, 1, fecha(9, 8))
    )
}
