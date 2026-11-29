package com.example.fantasychampions.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Lista : NavKey

@Serializable
data object NuevoPartido : NavKey

@Serializable
data class Detalle(val idPartido: String) : NavKey

@Serializable
data class EditarPartido(val documento: String) : NavKey

@Serializable
data object EnviarSms : NavKey
