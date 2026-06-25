package com.example.soschincha.ui.features.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    // Estado reactivo de la pestaña activa (Inicia en 0 = Inicio por requerimiento)
    var currentTab by mutableStateOf(0)
        private set

    fun selectTab(tabIndex: Int) {
        currentTab = tabIndex
    }
}