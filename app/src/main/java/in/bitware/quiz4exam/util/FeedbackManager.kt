package `in`.bitware.quiz4exam.util

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.SoundPool
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Dedicated Feedback Engine coordinating:
 * - Haptic Vibrations: Light Click (~15ms), Success (subtle double-pulse), Error (sharp single tick ~50ms).
 * - Low-latency Audio Feedback via SoundPool (click_sound, correct_chime, wrong_buzzer, level_clear).
 * - User preference toggles for sound and vibration.
 * - Thread safety & asynchronous execution.
 */
object FeedbackManager {
    private const val TAG = "FeedbackManager"
    private const val SAMPLE_RATE = 44100

    private val scope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    @Volatile
    private var isSoundEnabled = true

    @Volatile
    private var isVibrationEnabled = true

    @Volatile
    private var appContext: Context? = null

    private var vibrator: Vibrator? = null
    private var soundPool: SoundPool? = null

    // SoundPool sound IDs
    private var soundClickId: Int = 0
    private var soundCorrectId: Int = 0
    private var soundWrongId: Int = 0
    private var soundLevelClearId: Int = 0

    private val loadedSoundIds = mutableSetOf<Int>()

    /**
     * Initialize FeedbackManager with application context.
     * Preloads SoundPool clips and sets up the Vibrator service.
     */
    fun init(context: Context) {
        val app = context.applicationContext
        appContext = app

        // Initialize Vibrator service with API-level compatibility
        try {
            vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = app.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vm?.defaultVibrator ?: (app.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator)
            } else {
                @Suppress("DEPRECATION")
                app.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
        } catch (e: Throwable) {
            Log.w(TAG, "Failed to init Vibrator: ${e.message}")
        }

        // Initialize SoundPool asynchronously
        scope.launch {
            initSoundPool(app)
        }
    }

    private fun initSoundPool(context: Context) {
        try {
            releaseSoundPool()

            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .setLegacyStreamType(AudioManager.STREAM_MUSIC)
                .build()

            val pool = SoundPool.Builder()
                .setMaxStreams(6)
                .setAudioAttributes(audioAttributes)
                .build()

            pool.setOnLoadCompleteListener { _, sampleId, status ->
                if (status == 0) {
                    loadedSoundIds.add(sampleId)
                }
            }

            soundPool = pool

            // Generate lightweight, crisp WAV audio assets into cache
            val soundsDir = File(context.cacheDir, "feedback_sounds")
            if (!soundsDir.exists()) {
                soundsDir.mkdirs()
            }

            val clickFile = File(soundsDir, "click.wav")
            val correctFile = File(soundsDir, "correct.wav")
            val wrongFile = File(soundsDir, "wrong.wav")
            val levelClearFile = File(soundsDir, "level_clear.wav")

            writeWavFile(clickFile, generateClickSamples())
            writeWavFile(correctFile, generateCorrectSamples())
            writeWavFile(wrongFile, generateWrongSamples())
            writeWavFile(levelClearFile, generateLevelClearSamples())

            soundClickId = pool.load(clickFile.absolutePath, 1)
            soundCorrectId = pool.load(correctFile.absolutePath, 1)
            soundWrongId = pool.load(wrongFile.absolutePath, 1)
            soundLevelClearId = pool.load(levelClearFile.absolutePath, 1)
        } catch (e: Throwable) {
            Log.w(TAG, "SoundPool init error: ${e.message}")
        }
    }

    fun setSoundEnabled(enabled: Boolean) {
        isSoundEnabled = enabled
    }

    fun isSoundEnabled(): Boolean = isSoundEnabled

    fun setVibrationEnabled(enabled: Boolean) {
        isVibrationEnabled = enabled
    }

    fun isVibrationEnabled(): Boolean = isVibrationEnabled

    // ==========================================
    // HAPTIC FEEDBACK (VIBRATION)
    // ==========================================

    /**
     * Light Click: For standard UI button taps, option card selections, and bookmark toggle (short, gentle tap ~15ms).
     */
    fun vibrateLightClick() {
        if (!isVibrationEnabled) return
        val vib = vibrator ?: return
        scope.launch {
            try {
                if (!vib.hasVibrator()) return@launch
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    try {
                        vib.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
                    } catch (_: Throwable) {
                        vib.vibrate(VibrationEffect.createOneShot(15L, VibrationEffect.DEFAULT_AMPLITUDE))
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vib.vibrate(VibrationEffect.createOneShot(15L, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vib.vibrate(15L)
                }
            } catch (e: Throwable) {
                Log.w(TAG, "Light click vibration error: ${e.message}")
            }
        }
    }

    /**
     * Success Vibration: On scoring a correct answer or passing a level (subtle double-pulse).
     */
    fun vibrateSuccess() {
        if (!isVibrationEnabled) return
        val vib = vibrator ?: return
        scope.launch {
            try {
                if (!vib.hasVibrator()) return@launch
                val timings = longArrayOf(0, 30, 60, 40)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    val amplitudes = intArrayOf(0, 180, 0, 240)
                    try {
                        vib.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
                    } catch (_: Throwable) {
                        vib.vibrate(VibrationEffect.createWaveform(timings, -1))
                    }
                } else {
                    @Suppress("DEPRECATION")
                    vib.vibrate(timings, -1)
                }
            } catch (e: Throwable) {
                Log.w(TAG, "Success vibration error: ${e.message}")
            }
        }
    }

    /**
     * Error Vibration: On selecting an incorrect answer (sharp single tick ~50ms).
     */
    fun vibrateError() {
        if (!isVibrationEnabled) return
        val vib = vibrator ?: return
        scope.launch {
            try {
                if (!vib.hasVibrator()) return@launch
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    try {
                        vib.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_HEAVY_CLICK))
                    } catch (_: Throwable) {
                        vib.vibrate(VibrationEffect.createOneShot(50L, VibrationEffect.DEFAULT_AMPLITUDE))
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vib.vibrate(VibrationEffect.createOneShot(50L, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vib.vibrate(50L)
                }
            } catch (e: Throwable) {
                Log.w(TAG, "Error vibration error: ${e.message}")
            }
        }
    }

    // ==========================================
    // AUDIO FEEDBACK (SOUNDPOOL & BACKUP)
    // ==========================================

    /**
     * Plays click_sound (soft click).
     */
    fun playClickSound() {
        if (!isSoundEnabled) return
        scope.launch {
            if (soundClickId != 0 && loadedSoundIds.contains(soundClickId)) {
                soundPool?.play(soundClickId, 0.7f, 0.7f, 1, 0, 1.0f)
            } else {
                SoundManager.playTap()
            }
        }
    }

    /**
     * Plays correct_chime (gentle positive bell/ding).
     */
    fun playCorrectChime() {
        if (!isSoundEnabled) return
        scope.launch {
            if (soundCorrectId != 0 && loadedSoundIds.contains(soundCorrectId)) {
                soundPool?.play(soundCorrectId, 0.85f, 0.85f, 1, 0, 1.0f)
            } else {
                SoundManager.playSuccess()
            }
        }
    }

    /**
     * Plays wrong_buzzer (soft low-pitch thud, non-annoying).
     */
    fun playWrongBuzzer() {
        if (!isSoundEnabled) return
        scope.launch {
            if (soundWrongId != 0 && loadedSoundIds.contains(soundWrongId)) {
                soundPool?.play(soundWrongId, 0.8f, 0.8f, 1, 0, 1.0f)
            } else {
                SoundManager.playFailure()
            }
        }
    }

    /**
     * Plays level_clear (celebratory short chime / arpeggio).
     */
    fun playLevelClearChime() {
        if (!isSoundEnabled) return
        scope.launch {
            if (soundLevelClearId != 0 && loadedSoundIds.contains(soundLevelClearId)) {
                soundPool?.play(soundLevelClearId, 0.95f, 0.95f, 1, 0, 1.0f)
            } else {
                SoundManager.playCelebration()
            }
        }
    }

    // ==========================================
    // COMBINED TRIGGERS FOR SEAMLESS INTEGRATION
    // ==========================================

    /**
     * Standard UI button click / navigation tap.
     */
    fun triggerClick() {
        vibrateLightClick()
        playClickSound()
    }

    /**
     * Option card selection in quiz.
     */
    fun triggerOptionSelected() {
        vibrateLightClick()
        playClickSound()
    }

    /**
     * Correct answer feedback.
     */
    fun triggerCorrect() {
        vibrateSuccess()
        playCorrectChime()
    }

    /**
     * Incorrect answer feedback.
     */
    fun triggerWrong() {
        vibrateError()
        playWrongBuzzer()
    }

    /**
     * Level completion celebration (passing score >= 5/10).
     */
    fun triggerLevelClear() {
        vibrateSuccess()
        playLevelClearChime()
    }

    /**
     * Clean up SoundPool and resources to prevent memory leaks.
     */
    fun release() {
        releaseSoundPool()
    }

    private fun releaseSoundPool() {
        try {
            soundPool?.release()
            soundPool = null
            loadedSoundIds.clear()
            soundClickId = 0
            soundCorrectId = 0
            soundWrongId = 0
            soundLevelClearId = 0
        } catch (_: Throwable) {}
    }

    // ==========================================
    // AUDIO SYNTHESIS & WAV FILE BUILDER
    // ==========================================

    private fun generateClickSamples(): ShortArray {
        // Soft 25ms click at 800Hz with rapid decay
        return generateTone(frequency = 800.0, durationMs = 25, decayRate = 35.0, volume = 0.5f)
    }

    private fun generateCorrectSamples(): ShortArray {
        // Gentle bell/ding: D5 (587Hz) for 70ms into A5 (880Hz) for 180ms
        val note1 = generateTone(587.33, 70, 12.0, 0.6f)
        val note2 = generateTone(880.00, 180, 7.0, 0.7f, addHarmonic = true)
        val combined = ShortArray(note1.size + note2.size)
        System.arraycopy(note1, 0, combined, 0, note1.size)
        System.arraycopy(note2, 0, combined, note1.size, note2.size)
        return combined
    }

    private fun generateWrongSamples(): ShortArray {
        // Soft low-pitch thud: 220Hz into 180Hz over 180ms (non-annoying)
        val note1 = generateTone(220.00, 80, 15.0, 0.55f)
        val note2 = generateTone(180.00, 100, 10.0, 0.55f)
        val combined = ShortArray(note1.size + note2.size)
        System.arraycopy(note1, 0, combined, 0, note1.size)
        System.arraycopy(note2, 0, combined, note1.size, note2.size)
        return combined
    }

    private fun generateLevelClearSamples(): ShortArray {
        // Celebratory arpeggio: C5 (523Hz) -> E5 (659Hz) -> G5 (784Hz) -> C6 (1046Hz)
        val note1 = generateTone(523.25, 70, 10.0, 0.6f)
        val note2 = generateTone(659.25, 70, 9.0, 0.65f)
        val note3 = generateTone(783.99, 80, 8.0, 0.7f)
        val note4 = generateTone(1046.50, 220, 5.0, 0.8f, addHarmonic = true)
        val totalSize = note1.size + note2.size + note3.size + note4.size
        val combined = ShortArray(totalSize)
        var offset = 0
        System.arraycopy(note1, 0, combined, offset, note1.size); offset += note1.size
        System.arraycopy(note2, 0, combined, offset, note2.size); offset += note2.size
        System.arraycopy(note3, 0, combined, offset, note3.size); offset += note3.size
        System.arraycopy(note4, 0, combined, offset, note4.size)
        return combined
    }

    private fun generateTone(
        frequency: Double,
        durationMs: Int,
        decayRate: Double,
        volume: Float,
        addHarmonic: Boolean = false
    ): ShortArray {
        val numSamples = (SAMPLE_RATE * durationMs) / 1000
        val samples = ShortArray(numSamples)
        val maxAmp = (Short.MAX_VALUE * volume).toInt()
        for (i in 0 until numSamples) {
            val t = i.toDouble() / SAMPLE_RATE
            val envelope = exp(-decayRate * t)
            var sampleVal = sin(2.0 * PI * frequency * t)
            if (addHarmonic) {
                sampleVal = 0.7 * sampleVal + 0.3 * sin(4.0 * PI * frequency * t)
            }
            val pcm = (sampleVal * envelope * maxAmp).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
            samples[i] = pcm.toShort()
        }
        return samples
    }

    private fun writeWavFile(file: File, samples: ShortArray, sampleRate: Int = SAMPLE_RATE) {
        val totalAudioLen = samples.size * 2
        val totalDataLen = totalAudioLen + 36
        val byteRate = sampleRate * 1 * 2 // Mono, 16-bit

        val header = ByteArray(44)
        // RIFF
        header[0] = 'R'.code.toByte()
        header[1] = 'I'.code.toByte()
        header[2] = 'F'.code.toByte()
        header[3] = 'F'.code.toByte()
        header[4] = (totalDataLen and 0xff).toByte()
        header[5] = ((totalDataLen shr 8) and 0xff).toByte()
        header[6] = ((totalDataLen shr 16) and 0xff).toByte()
        header[7] = ((totalDataLen shr 24) and 0xff).toByte()
        // WAVE
        header[8] = 'W'.code.toByte()
        header[9] = 'A'.code.toByte()
        header[10] = 'V'.code.toByte()
        header[11] = 'E'.code.toByte()
        // fmt
        header[12] = 'f'.code.toByte()
        header[13] = 'm'.code.toByte()
        header[14] = 't'.code.toByte()
        header[15] = ' '.code.toByte()
        header[16] = 16
        header[17] = 0
        header[18] = 0
        header[19] = 0
        // Format PCM = 1
        header[20] = 1
        header[21] = 0
        // Channels = 1
        header[22] = 1
        header[23] = 0
        // SampleRate
        header[24] = (sampleRate and 0xff).toByte()
        header[25] = ((sampleRate shr 8) and 0xff).toByte()
        header[26] = ((sampleRate shr 16) and 0xff).toByte()
        header[27] = ((sampleRate shr 24) and 0xff).toByte()
        // ByteRate
        header[28] = (byteRate and 0xff).toByte()
        header[29] = ((byteRate shr 8) and 0xff).toByte()
        header[30] = ((byteRate shr 16) and 0xff).toByte()
        header[31] = ((byteRate shr 24) and 0xff).toByte()
        // BlockAlign = 2
        header[32] = 2
        header[33] = 0
        // BitsPerSample = 16
        header[34] = 16
        header[35] = 0
        // data
        header[36] = 'd'.code.toByte()
        header[37] = 'a'.code.toByte()
        header[38] = 't'.code.toByte()
        header[39] = 'a'.code.toByte()
        header[40] = (totalAudioLen and 0xff).toByte()
        header[41] = ((totalAudioLen shr 8) and 0xff).toByte()
        header[42] = ((totalAudioLen shr 16) and 0xff).toByte()
        header[43] = ((totalAudioLen shr 24) and 0xff).toByte()

        val pcmBytes = ByteArray(totalAudioLen)
        for (i in samples.indices) {
            val s = samples[i].toInt()
            pcmBytes[i * 2] = (s and 0xff).toByte()
            pcmBytes[i * 2 + 1] = ((s shr 8) and 0xff).toByte()
        }

        file.parentFile?.mkdirs()
        FileOutputStream(file).use { fos ->
            fos.write(header)
            fos.write(pcmBytes)
        }
    }
}
