package `in`.bitware.quiz4exam.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import `in`.bitware.quiz4exam.data.model.SubjectProgress
import `in`.bitware.quiz4exam.data.model.UserStreakData
import `in`.bitware.quiz4exam.util.StreakNotificationManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.userDataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

/**
 * DataStore-backed repository managing:
 * - UserStreakData (currentStreak, dailyPoints, targetPoints = 15, totalScorePoints, lastActiveDate)
 * - SubjectProgress (unlockedLevels, completedLevels, highestScores)
 * All read/write operations execute safely on Dispatchers.IO.
 */
class UserPreferencesRepository(context: Context) {
    private val appContext: Context = context.applicationContext
    private val dataStore = appContext.userDataStore

    companion object {
        val KEY_CURRENT_STREAK = intPreferencesKey("current_streak")
        val KEY_DAILY_POINTS = intPreferencesKey("daily_points")
        val KEY_TOTAL_POINTS = intPreferencesKey("total_points")
        val KEY_LAST_ACTIVE_DATE = stringPreferencesKey("last_active_date")
        val KEY_TARGET_POINTS = intPreferencesKey("target_points")
        val KEY_SOUND_ENABLED = booleanPreferencesKey("is_sound_enabled")
        val KEY_VIBRATION_ENABLED = booleanPreferencesKey("is_vibration_enabled")
        val KEY_DAILY_REMINDERS_ENABLED = booleanPreferencesKey("is_daily_reminders_enabled")
        val KEY_APP_LANGUAGE = stringPreferencesKey("app_language")

        const val DEFAULT_LANGUAGE = "en"
        const val DEFAULT_TARGET_POINTS = 15
        const val BONUS_POINTS_LEVEL_COMPLETED = 5
        const val POINTS_PER_CORRECT_ANSWER = 1
        const val PASSING_SCORE_THRESHOLD = 5

        fun getTodayDateString(): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            return sdf.format(Date())
        }

        fun isYesterday(lastDateStr: String, todayDateStr: String): Boolean {
            if (lastDateStr.isBlank()) return false
            return try {
                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
                val lastDate = sdf.parse(lastDateStr) ?: return false
                val todayDate = sdf.parse(todayDateStr) ?: return false
                val diffMillis = todayDate.time - lastDate.time
                val diffDays = diffMillis / (1000 * 60 * 60 * 24)
                diffDays == 1L
            } catch (e: Exception) {
                false
            }
        }
    }

    /**
     * Flow emitting UserStreakData with automatic daily points reset when day changes.
     */
    val userStreakData: Flow<UserStreakData> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val today = getTodayDateString()
            val lastActiveDate = prefs[KEY_LAST_ACTIVE_DATE] ?: ""
            val storedStreak = prefs[KEY_CURRENT_STREAK] ?: 0
            val totalPoints = prefs[KEY_TOTAL_POINTS] ?: 0
            val targetPoints = prefs[KEY_TARGET_POINTS] ?: DEFAULT_TARGET_POINTS

            // Automatically reset dailyPoints to 0 when a new calendar day begins
            val dailyPoints = if (lastActiveDate == today) {
                prefs[KEY_DAILY_POINTS] ?: 0
            } else {
                0
            }

            UserStreakData(
                currentStreak = storedStreak,
                dailyPoints = dailyPoints,
                targetPoints = targetPoints,
                totalPoints = totalPoints,
                lastActiveDate = lastActiveDate
            )
        }

    /**
     * Flow emitting user sound preference (default = true).
     */
    val isSoundEnabled: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs -> prefs[KEY_SOUND_ENABLED] ?: true }

    /**
     * Flow emitting user vibration preference (default = true).
     */
    val isVibrationEnabled: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs -> prefs[KEY_VIBRATION_ENABLED] ?: true }

    /**
     * Flow emitting user daily streak reminder preference.
     * Defaults to true on Android 12 and below, and reflects notification permission on Android 13+.
     */
    val isDailyRemindersEnabled: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            val stored = prefs[KEY_DAILY_REMINDERS_ENABLED]
            if (stored != null) {
                stored && StreakNotificationManager.hasNotificationPermission(appContext)
            } else {
                StreakNotificationManager.hasNotificationPermission(appContext)
            }
        }

    /**
     * Flow emitting user language preference ("en" or "hi").
     */
    val currentLanguage: Flow<String> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs -> prefs[KEY_APP_LANGUAGE] ?: DEFAULT_LANGUAGE }

    /**
     * Updates user language preference in DataStore.
     */
    suspend fun setAppLanguage(lang: String) = withContext(Dispatchers.IO) {
        dataStore.edit { prefs ->
            prefs[KEY_APP_LANGUAGE] = lang
        }
    }

    /**
     * Updates user sound effects toggle preference.
     */
    suspend fun setSoundEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        dataStore.edit { prefs ->
            prefs[KEY_SOUND_ENABLED] = enabled
        }
    }

    /**
     * Updates user haptic vibration toggle preference.
     */
    suspend fun setVibrationEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        dataStore.edit { prefs ->
            prefs[KEY_VIBRATION_ENABLED] = enabled
        }
    }

    /**
     * Updates user daily streak reminder toggle preference.
     */
    suspend fun setDailyRemindersEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        dataStore.edit { prefs ->
            prefs[KEY_DAILY_REMINDERS_ENABLED] = enabled
        }
    }

    /**
     * Retrieves the current snapshot of UserStreakData.
     */
    suspend fun getUserStreakSnapshot(): UserStreakData = withContext(Dispatchers.IO) {
        userStreakData.first()
    }

    /**
     * Record a completed level quiz attempt and update streak, points, and subject progression.
     * Points Allocation Rules:
     * - Correct answer: +1 pt
     * - Completing a Level (score >= 5/10): +5 bonus pts
     * Streak Calculation Rules:
     * - If completed at least one level today:
     *   * If lastActiveDate was yesterday: currentStreak += 1
     *   * If lastActiveDate was today: streak remains unchanged
     *   * If gap > 1 day or first time: reset currentStreak = 1
     */
    suspend fun recordLevelCompleted(
        subjectId: String,
        levelNumber: Int,
        score: Int,
        isPassed: Boolean
    ): Int = withContext(Dispatchers.IO) {
        val today = getTodayDateString()
        val earnedPoints = (score * POINTS_PER_CORRECT_ANSWER) + (if (isPassed) BONUS_POINTS_LEVEL_COMPLETED else 0)

        dataStore.edit { prefs ->
            val lastDate = prefs[KEY_LAST_ACTIVE_DATE] ?: ""
            val currentStreak = prefs[KEY_CURRENT_STREAK] ?: 0

            val newStreak = when {
                lastDate == today -> {
                    // Already active today, streak remains unchanged
                    if (currentStreak <= 0) 1 else currentStreak
                }
                isYesterday(lastDate, today) -> {
                    // Consecutive day
                    currentStreak + 1
                }
                else -> {
                    // Gap > 1 day or initial attempt
                    1
                }
            }

            // Daily points reset if lastActiveDate is not today
            val currentDailyPts = if (lastDate == today) {
                prefs[KEY_DAILY_POINTS] ?: 0
            } else {
                0
            }
            val newDailyPts = currentDailyPts + earnedPoints

            val currentTotal = prefs[KEY_TOTAL_POINTS] ?: 0
            val newTotal = currentTotal + earnedPoints

            prefs[KEY_CURRENT_STREAK] = newStreak
            prefs[KEY_LAST_ACTIVE_DATE] = today
            prefs[KEY_DAILY_POINTS] = newDailyPts
            prefs[KEY_TOTAL_POINTS] = newTotal

            // Update Subject Progress in DataStore
            val unlockedKey = stringPreferencesKey("unlocked_levels_$subjectId")
            val completedKey = stringPreferencesKey("completed_levels_$subjectId")
            val scoresKey = stringPreferencesKey("scores_$subjectId")

            val currentUnlocked = (prefs[unlockedKey] ?: "1")
                .split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .toMutableSet()
            currentUnlocked.add(1)

            val currentCompleted = (prefs[completedKey] ?: "")
                .split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .toMutableSet()

            val currentScores = (prefs[scoresKey] ?: "")
                .split(";")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size == 2) {
                        val lvl = parts[0].toIntOrNull()
                        val sc = parts[1].toIntOrNull()
                        if (lvl != null && sc != null) lvl to sc else null
                    } else null
                }
                .toMap()
                .toMutableMap()

            val prevHigh = currentScores[levelNumber] ?: 0
            val newHigh = maxOf(prevHigh, score)
            currentScores[levelNumber] = newHigh

            if (isPassed) {
                currentCompleted.add(levelNumber)
                val nextLevel = levelNumber + 1
                if (nextLevel <= 10) {
                    currentUnlocked.add(nextLevel)
                }
            }

            prefs[unlockedKey] = currentUnlocked.sorted().joinToString(",")
            prefs[completedKey] = currentCompleted.sorted().joinToString(",")
            prefs[scoresKey] = currentScores.entries.joinToString(";") { "${it.key}:${it.value}" }
        }

        earnedPoints
    }

    /**
     * Flow emitting the SubjectProgress for a specific subjectId.
     */
    fun getSubjectProgress(subjectId: String): Flow<SubjectProgress> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val unlockedKey = stringPreferencesKey("unlocked_levels_$subjectId")
            val completedKey = stringPreferencesKey("completed_levels_$subjectId")
            val scoresKey = stringPreferencesKey("scores_$subjectId")

            val unlocked = (prefs[unlockedKey] ?: "1")
                .split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .toSet()
                .ifEmpty { setOf(1) }

            val completed = (prefs[completedKey] ?: "")
                .split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .toSet()

            val scores = (prefs[scoresKey] ?: "")
                .split(";")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size == 2) {
                        val lvl = parts[0].toIntOrNull()
                        val sc = parts[1].toIntOrNull()
                        if (lvl != null && sc != null) lvl to sc else null
                    } else null
                }
                .toMap()

            SubjectProgress(
                subjectId = subjectId,
                unlockedLevels = unlocked,
                completedLevels = completed,
                highestScores = scores
            )
        }

    /**
     * Resets or sets streak values for testing purposes.
     */
    suspend fun setStreakForTesting(
        streak: Int,
        dailyPoints: Int,
        lastActiveDate: String,
        totalPoints: Int = 0
    ) = withContext(Dispatchers.IO) {
        dataStore.edit { prefs ->
            prefs[KEY_CURRENT_STREAK] = streak
            prefs[KEY_DAILY_POINTS] = dailyPoints
            prefs[KEY_LAST_ACTIVE_DATE] = lastActiveDate
            prefs[KEY_TOTAL_POINTS] = totalPoints
        }
    }
}
