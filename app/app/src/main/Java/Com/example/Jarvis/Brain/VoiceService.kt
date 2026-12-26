package com.example.jarvis.voice

import android.content.Context
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class VoiceService(private val context: Context) {

    private val _speechText = MutableSharedFlow<String>()
    val speechText: SharedFlow<String> = _speechText.asSharedFlow()

    fun startListening() {
        // Ses dinleme başlatma mantığı
    }

    fun stopListening() {
        // Ses dinlemeyi durdurma mantığı
    }

    suspend fun emitSpeech(text: String) {
        _speechText.emit(text)
    }
}
