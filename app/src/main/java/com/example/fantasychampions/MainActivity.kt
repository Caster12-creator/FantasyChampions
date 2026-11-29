package com.example.fantasychampions

import android.os.Bundle
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import com.example.fantasychampions.navigation.Navigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val auth = FirebaseAuth.getInstance()
        val usuario = auth.currentUser?.uid
        if (usuario == null) {
            volverAlLogin()
            return
        }
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(172, 198, 255),
                    background = Color(16, 25, 44),
                    surface = Color(25, 38, 65)
                )
            ) {
                Navigation(usuario) {
                    auth.signOut()
                    volverAlLogin()
                }
            }
        }
    }

    private fun volverAlLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
