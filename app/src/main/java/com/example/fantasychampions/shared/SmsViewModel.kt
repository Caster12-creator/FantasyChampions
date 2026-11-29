package com.example.fantasychampions.shared

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SmsViewModel : ViewModel() {
    var numero by mutableStateOf("")
    var aviso by mutableStateOf("")
}
