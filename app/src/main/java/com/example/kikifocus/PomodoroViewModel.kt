package com.example.kikifocus

import android.app.Application
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class PomodoroViewModel(application: Application) : AndroidViewModel(application) {

    private var customFocusTime = 25 * 60L
    private var customBreakTime = 5 * 60L

    var timeLeft by mutableStateOf(customFocusTime)
        private set

    var isRunning by mutableStateOf(false)
        private set

    var isFocusMode by mutableStateOf(true)
        private set

    // Estado para mostrar opciones al finalizar el descanso
    var showRepeatOption by mutableStateOf(false)
        private set

    var progress by mutableStateOf(1f)
        private set

    private var timerJob: Job? = null
    private var adjustmentJob: Job? = null

    // Configuración de audios (Asegúrate de tener ambos en res/raw)
    private var bellPlayer: MediaPlayer? = MediaPlayer.create(application, R.raw.campana)
    private var endBreakPlayer: MediaPlayer? = MediaPlayer.create(application, R.raw.fin)

    fun toggleTimer() {
        if (isRunning) pauseTimer() else startTimer()
    }

    private fun startTimer() {
        isRunning = true
        showRepeatOption = false
        timerJob = viewModelScope.launch {
            while (timeLeft > 0) {
                delay(1000L)
                timeLeft--
                updateProgress()
            }
            handleSessionEnd()
        }
    }

    private fun handleSessionEnd() {
        isRunning = false
        if (isFocusMode) {
            // Fin concentración: Suena campana y pasa a descanso automático
            bellPlayer?.start()
            isFocusMode = false
            timeLeft = customBreakTime
            updateProgress()
            startTimer()
        } else {
            // Fin descanso: Suena segundo audio y muestra botones de decisión
            endBreakPlayer?.start()
            showRepeatOption = true
        }
    }

    fun repeatPomodoro() {
        showRepeatOption = false
        isFocusMode = true
        timeLeft = customFocusTime
        updateProgress()
        startTimer()
    }

    fun stopPomodoro() {
        showRepeatOption = false
        isFocusMode = true
        timeLeft = customFocusTime
        updateProgress()
        pauseTimer()
    }

    fun pauseTimer() {
        isRunning = false
        timerJob?.cancel()
    }

    fun resetTimer() {
        pauseTimer()
        showRepeatOption = false
        timeLeft = if (isFocusMode) customFocusTime else customBreakTime
        updateProgress()
    }

    fun switchMode() {
        pauseTimer()
        showRepeatOption = false
        isFocusMode = !isFocusMode
        timeLeft = if (isFocusMode) customFocusTime else customBreakTime
        updateProgress()
    }

    fun adjustTime(seconds: Long, onTap:() ->Unit): Unit {
        if (!isRunning && !showRepeatOption) {
            val newTime = timeLeft + seconds
            if (newTime in 60..5940) {
                timeLeft = newTime
                if (isFocusMode) customFocusTime = newTime else customBreakTime = newTime
                onTap()
            }
        }
    }
//
//    fun startAdjustingTime(seconds: Long, onTick: () -> Unit) { // <-- Se agregó el bloque onTick
//        if (isRunning || showRepeatOption) return
//        adjustmentJob?.cancel()
//        adjustmentJob = viewModelScope.launch {
//            var currentDelay = 300L
//            while (true) {
//                adjustTime(seconds)
//                onTick() // Se ejecuta la vibración aquí
//                delay(currentDelay)
//                if (currentDelay > 80L) currentDelay -= 40L
//            }
//        }
//    }

    fun stopAdjustingTime() {
        adjustmentJob?.cancel()
    }

    fun updateProgress() {
        val total = if (isFocusMode) customFocusTime else customBreakTime
        progress = if (total > 0L) timeLeft.toFloat() / total.toFloat() else 1f
    }

    fun formatTime(): String {
        val minutes = timeLeft / 60
        val seconds = timeLeft % 60
        return "%02d:%02d".format(minutes, seconds)
    }

    override fun onCleared() {
        super.onCleared()
        bellPlayer?.release()
        endBreakPlayer?.release()
    }

    fun adjustTime(seconds: Long) {}
}