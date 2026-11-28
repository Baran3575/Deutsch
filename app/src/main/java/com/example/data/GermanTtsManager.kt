package com.example.data

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

class GermanTtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var ready = false

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                try {
                    if (status == TextToSpeech.SUCCESS) {
                        val result = tts?.setLanguage(Locale.GERMAN)
                        ready = result != TextToSpeech.LANG_MISSING_DATA &&
                            result != TextToSpeech.LANG_NOT_SUPPORTED
                        if (!ready) {
                            // Fallback to default locale so TTS still attempts playback gracefully
                            Log.w("GermanTts", "German TTS voice not installed; falling back to default")
                            ready = true
                        }
                    } else {
                        Log.w("GermanTts", "TextToSpeech init failed with status=$status")
                    }
                } catch (e: Exception) {
                    Log.w("GermanTts", "TextToSpeech language setup failed: ${e.message}")
                    ready = false
                }
            }
        } catch (t: Throwable) {
            Log.w("GermanTts", "TextToSpeech unavailable on device: ${t.message}")
            tts = null
            ready = false
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        val engine = tts ?: return
        if (!ready || text.isBlank()) return
        try {
            engine.setSpeechRate(if (slow) 0.62f else 0.95f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "hd_${System.currentTimeMillis()}")
        } catch (e: Exception) {
            Log.w("GermanTts", "Unable to speak text: ${e.message}")
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
        ready = false
    }
}

@Composable
fun rememberGermanTts(): GermanTtsManager {
    val context = LocalContext.current
    val manager = remember(context) { GermanTtsManager(context) }
    DisposableEffect(manager) {
        onDispose { manager.shutdown() }
    }
    return manager
}
