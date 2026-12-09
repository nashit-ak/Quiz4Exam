package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel1
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel10
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel2
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel3
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel4
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel5
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel6
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel7
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel8
import `in`.bitware.quiz4exam.data.levels.math.QuantMathLevel9
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing Quantitative Aptitude & Mathematics quiz levels and question data.
 * Covers 10 comprehensive levels from Number System, Simplification, Percentages, Profit & Loss,
 * Ratio & Proportion, Average & Ages, Interest, Time & Work, Speed & Distance, to Mensuration & Geometry.
 */
object QuantMathLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) QuantMathLevel1.TOPIC_HI else QuantMathLevel1.TOPIC_EN
            2 -> if (isHi) QuantMathLevel2.TOPIC_HI else QuantMathLevel2.TOPIC_EN
            3 -> if (isHi) QuantMathLevel3.TOPIC_HI else QuantMathLevel3.TOPIC_EN
            4 -> if (isHi) QuantMathLevel4.TOPIC_HI else QuantMathLevel4.TOPIC_EN
            5 -> if (isHi) QuantMathLevel5.TOPIC_HI else QuantMathLevel5.TOPIC_EN
            6 -> if (isHi) QuantMathLevel6.TOPIC_HI else QuantMathLevel6.TOPIC_EN
            7 -> if (isHi) QuantMathLevel7.TOPIC_HI else QuantMathLevel7.TOPIC_EN
            8 -> if (isHi) QuantMathLevel8.TOPIC_HI else QuantMathLevel8.TOPIC_EN
            9 -> if (isHi) QuantMathLevel9.TOPIC_HI else QuantMathLevel9.TOPIC_EN
            10 -> if (isHi) QuantMathLevel10.TOPIC_HI else QuantMathLevel10.TOPIC_EN
            else -> if (isHi) "मात्रात्मक अभियोग्यता एवं गणित" else "Quantitative Aptitude & Mathematics"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String = "en"): List<Question> {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart1.level1Hi else QuantMathLevel1.questions
            2 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart1.level2Hi else QuantMathLevel2.questions
            3 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart1.level3Hi else QuantMathLevel3.questions
            4 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart1.level4Hi else QuantMathLevel4.questions
            5 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart1.level5Hi else QuantMathLevel5.questions
            6 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart2.level6Hi else QuantMathLevel6.questions
            7 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart2.level7Hi else QuantMathLevel7.questions
            8 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart2.level8Hi else QuantMathLevel8.questions
            9 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart2.level9Hi else QuantMathLevel9.questions
            10 -> if (isHi) `in`.bitware.quiz4exam.data.levels.math.QuantMathHindiTranslationsPart2.level10Hi else QuantMathLevel10.questions
            else -> emptyList()
        }
    }

    fun getLevelTitle(levelNumber: Int, language: String = "en"): String {
        val prefix = if (language == "hi") "स्तर $levelNumber: " else "Level $levelNumber: "
        return prefix + getLevelTopic(levelNumber, language)
    }

    fun getAllLevels(
        isUnlockedCheck: (Int) -> Boolean,
        isCompletedCheck: (Int) -> Boolean,
        language: String = "en"
    ): List<LevelInfo> {
        return (1..TOTAL_LEVELS).map { levelNum ->
            val unlocked = if (levelNum == 1) true else isUnlockedCheck(levelNum)
            val completed = isCompletedCheck(levelNum)
            LevelInfo(
                levelNumber = levelNum,
                title = getLevelTitle(levelNum, language),
                isUnlocked = unlocked,
                isCompleted = completed,
                questionsCount = QUESTIONS_PER_LEVEL,
                passConditionThreshold = PASS_MARK_THRESHOLD
            )
        }
    }

    fun hasNextLevel(currentLevel: Int): Boolean {
        return currentLevel in 1 until TOTAL_LEVELS
    }
}
