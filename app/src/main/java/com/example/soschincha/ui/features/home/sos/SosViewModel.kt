package com.example.soschincha.ui.features.home.sos


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SosState {
    data class Countdown(val secondsLeft: Int) : SosState()
    data object Transmitting : SosState()
    data object Cancelled : SosState()
}

class SosViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<SosState>(SosState.Countdown(3))
    val uiState: StateFlow<SosState> = _uiState.asStateFlow()

    private var countdownJob: Job? = null

    init {
        startCountdown()
    }

    private fun startCountdown() {
        countdownJob = viewModelScope.launch {
            var time = 3
            while (time > 0) {
                _uiState.value = SosState.Countdown(time)
                delay(1000)
                time--
            }
            // Al terminar el contador sin cancelarse, se inicia la transmisión crítica
            initiateSosTransmission()
        }
    }

    private fun initiateSosTransmission() {
        _uiState.value = SosState.Transmitting
        // Aquí se conectarán en el futuro los flujos de:
        // 1. Geolocalización por GPS activa (FusedLocationProvider)
        // 2. Grabación y streaming en búfer del Micrófono en vivo hacia el Centro de Monitoreo
    }

    fun cancelSos() {
        countdownJob?.cancel()
        _uiState.value = SosState.Cancelled
    }
}