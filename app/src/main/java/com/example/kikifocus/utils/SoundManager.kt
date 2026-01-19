package com.example.kikifocus.utils

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator

class SoundManager(context: Context) {
    private val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 100)

    fun playClick() {
        toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 50)
    }

    fun playTaskComplete() {
        toneGen.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200)
    }

    fun playPomodoroComplete() {
        toneGen.startTone(ToneGenerator.TONE_CDMA_MED_L, 500)
    }
}