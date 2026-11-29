package com.example.fantasychampions.ui.pantallas

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.telephony.SmsManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasychampions.shared.SmsViewModel

@Composable
fun PantallaSms(mensaje: String?, alVolver: () -> Unit) {
    val contexto = LocalContext.current
    val estado: SmsViewModel = viewModel()

    @Suppress("DEPRECATION")
    fun enviar() {
        if (mensaje == null) return
        try {
            val sms = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                contexto.getSystemService(SmsManager::class.java)
            } else {
                SmsManager.getDefault()
            }
            sms.sendTextMessage(estado.numero.trim(), null, mensaje, null, null)
            estado.aviso = "Envío solicitado."
        } catch (error: RuntimeException) {
            estado.aviso = "No se pudo enviar el SMS. Revisa el número y la SIM."
        }
    }

    val permiso = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it) enviar() else estado.aviso = "Hace falta el permiso de SMS."
    }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = {
            estado.numero = ""
            estado.aviso = ""
            alVolver()
        }) { Text("Volver") }
        Text(mensaje ?: "Todavía no hay partidos registrados.")
        OutlinedTextField(estado.numero, { estado.numero = it },
            label = { Text("Número de teléfono") }, singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        Button(enabled = mensaje != null && estado.numero.isNotBlank(), onClick = {
            if (ContextCompat.checkSelfPermission(contexto, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED
            ) {
                enviar()
            } else {
                permiso.launch(Manifest.permission.SEND_SMS)
            }
        }) { Text("Enviar SMS") }
        Text(estado.aviso)
    }
}
