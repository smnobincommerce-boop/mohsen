package com.example.leitnerbox.presentation.tts

import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TtsManager @Inject constructor(context: Context) {

    private var tts: TextToSpeech? = null
    private var isReady = false

    private val _isLanguageMissing = MutableStateFlow(false)
    val isLanguageMissing: StateFlow<Boolean> = _isLanguageMissing.asStateFlow()

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val germanLocale = Locale.GERMAN
                val result = tts?.setLanguage(germanLocale)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.e("TTS", "German language is not supported or missing data.")
                    isReady = false
                    _isLanguageMissing.value = true
                } else {
                    isReady = true
                    _isLanguageMissing.value = false
                }
            } else {
                Log.e("TTS", "Initialization failed.")
                isReady = false
                _isLanguageMissing.value = true
            }
        }
    }

    fun speak(text: String) {
        if (isReady) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        isReady = false
    }

    companion object {
        fun createTtsDownloadIntent(): Intent {
            val installIntent = Intent()
            installIntent.action = TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA
            return installIntent
        }
    }
}
