package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel1
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel10
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel2
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel3
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel4
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel5
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel6
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel7
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel8
import `in`.bitware.quiz4exam.data.levels.jharkhand.JharkhandGkLevel9
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing Jharkhand General Knowledge (Jharkhand GK) quiz levels and question data.
 * Features 10 comprehensive levels covering the entire Jharkhand state exam syllabus:
 * Level 1: Basic Profile & State Symbols
 * Level 2: Geography & Boundaries
 * Level 3: Rivers, Waterfalls & Dams
 * Level 4: History & Tribal Movements
 * Level 5: Minerals, Industry & Parks
 * Level 6: Tribes, Culture & Festivals
 * Level 7: Polity, Governance & Administration
 * Level 8: Economy, Agriculture & Infrastructure
 * Level 9: Famous Personalities & Sports
 * Level 10: Mixed Revision & Advanced GK
 */
object JharkhandGkLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) JharkhandGkLevel1.TOPIC_HI else JharkhandGkLevel1.TOPIC_EN
            2 -> if (isHi) JharkhandGkLevel2.TOPIC_HI else JharkhandGkLevel2.TOPIC_EN
            3 -> if (isHi) JharkhandGkLevel3.TOPIC_HI else JharkhandGkLevel3.TOPIC_EN
            4 -> if (isHi) JharkhandGkLevel4.TOPIC_HI else JharkhandGkLevel4.TOPIC_EN
            5 -> if (isHi) JharkhandGkLevel5.TOPIC_HI else JharkhandGkLevel5.TOPIC_EN
            6 -> if (isHi) JharkhandGkLevel6.TOPIC_HI else JharkhandGkLevel6.TOPIC_EN
            7 -> if (isHi) JharkhandGkLevel7.TOPIC_HI else JharkhandGkLevel7.TOPIC_EN
            8 -> if (isHi) JharkhandGkLevel8.TOPIC_HI else JharkhandGkLevel8.TOPIC_EN
            9 -> if (isHi) JharkhandGkLevel9.TOPIC_HI else JharkhandGkLevel9.TOPIC_EN
            10 -> if (isHi) JharkhandGkLevel10.TOPIC_HI else JharkhandGkLevel10.TOPIC_EN
            else -> if (isHi) "सामान्य ज्ञान" else "General Knowledge"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String): List<Question> {
        val isHindi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHindi) JharkhandGkLevel1.questionsHi else JharkhandGkLevel1.questionsEn
            2 -> if (isHindi) JharkhandGkLevel2.questionsHi else JharkhandGkLevel2.questionsEn
            3 -> if (isHindi) JharkhandGkLevel3.questionsHi else JharkhandGkLevel3.questionsEn
            4 -> if (isHindi) JharkhandGkLevel4.questionsHi else JharkhandGkLevel4.questionsEn
            5 -> if (isHindi) JharkhandGkLevel5.questionsHi else JharkhandGkLevel5.questionsEn
            6 -> if (isHindi) JharkhandGkLevel6.questionsHi else JharkhandGkLevel6.questionsEn
            7 -> if (isHindi) JharkhandGkLevel7.questionsHi else JharkhandGkLevel7.questionsEn
            8 -> if (isHindi) JharkhandGkLevel8.questionsHi else JharkhandGkLevel8.questionsEn
            9 -> if (isHindi) JharkhandGkLevel9.questionsHi else JharkhandGkLevel9.questionsEn
            10 -> if (isHindi) JharkhandGkLevel10.questionsHi else JharkhandGkLevel10.questionsEn
            else -> emptyList()
        }
    }

    fun hasNextLevel(currentLevel: Int): Boolean {
        return currentLevel < TOTAL_LEVELS
    }

    fun getAllLevels(
        isUnlockedCheck: (Int) -> Boolean,
        isCompletedCheck: (Int) -> Boolean,
        language: String = "en"
    ): List<LevelInfo> {
        return (1..TOTAL_LEVELS).map { levelNum ->
            val unlocked = if (levelNum == 1) true else isUnlockedCheck(levelNum)
            val completed = isCompletedCheck(levelNum)
            val topic = getLevelTopic(levelNum, language)
            LevelInfo(
                levelNumber = levelNum,
                title = topic,
                isUnlocked = unlocked,
                isCompleted = completed,
                questionsCount = QUESTIONS_PER_LEVEL,
                passConditionThreshold = PASS_MARK_THRESHOLD
            )
        }
    }
}
