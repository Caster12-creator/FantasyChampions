package com.example.fantasychampions.shared

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class LoginViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    var correo by mutableStateOf("")
    var clave by mutableStateOf("")
    var mensaje by mutableStateOf("")
        private set
    var ocupado by mutableStateOf(false)
        private set

    fun entrar(registro: Boolean, alEntrar: () -> Unit) {
        if (correo.isBlank() || clave.isBlank()) {
            mensaje = "Escribe el correo y la contraseña."
            return
        }
        ocupado = true
        mensaje = ""
        val tarea = if (registro) auth.createUserWithEmailAndPassword(correo.trim(), clave)
            else auth.signInWithEmailAndPassword(correo.trim(), clave)
        tarea.addOnCompleteListener {
            ocupado = false
            if (it.isSuccessful) alEntrar()
            else mensaje = if (registro) "No se pudo crear la cuenta. Usa al menos 6 caracteres."
                else "No se pudo iniciar sesión. Revisa el correo y la contraseña."
        }
    }

    fun recuperar() {
        if (correo.isBlank()) {
            mensaje = "Escribe tu correo."
            return
        }
        ocupado = true
        auth.sendPasswordResetEmail(correo.trim()).addOnCompleteListener {
            ocupado = false
            mensaje = if (it.isSuccessful) "Revisa tu correo para restablecer la contraseña."
                else "No se pudo solicitar el cambio de contraseña."
        }
    }
}
