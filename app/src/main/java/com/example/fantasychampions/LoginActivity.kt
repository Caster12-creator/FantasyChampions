package com.example.fantasychampions

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasychampions.shared.LoginViewModel
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (FirebaseApp.getApps(this).isEmpty()) {
            setContent {
                Text("Añade google-services.json en la carpeta app y vuelve a compilar.",
                    Modifier.safeDrawingPadding().padding(24.dp))
            }
            return
        }
        if (FirebaseAuth.getInstance().currentUser != null) {
            abrirLiga()
            return
        }
        setContent {
            MaterialTheme {
                val estado: LoginViewModel = viewModel()
                Column(
                    Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Fantasy Champions", style = MaterialTheme.typography.headlineMedium)
                    OutlinedTextField(estado.correo, { estado.correo = it },
                        label = { Text("Correo") }, singleLine = true)
                    OutlinedTextField(estado.clave, { estado.clave = it },
                        label = { Text("Contraseña") }, singleLine = true,
                        visualTransformation = PasswordVisualTransformation())
                    Button(onClick = { estado.entrar(false, ::abrirLiga) }, enabled = !estado.ocupado) {
                        Text("Iniciar sesión")
                    }
                    TextButton(onClick = { estado.entrar(true, ::abrirLiga) }, enabled = !estado.ocupado) {
                        Text("Crear cuenta")
                    }
                    TextButton(onClick = estado::recuperar, enabled = !estado.ocupado) {
                        Text("Recuperar contraseña")
                    }
                    Text(estado.mensaje)
                }
            }
        }
    }

    private fun abrirLiga() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
