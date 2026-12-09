package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageHindiTranslationsPart1
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageHindiTranslationsPart2
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel1
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel10
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel2
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel3
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel4
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel5
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel6
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel7
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel8
import `in`.bitware.quiz4exam.data.levels.regional.RegionalLanguageLevel9
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing Regional / Tribal Language (Paper 2) quiz levels and question data.
 * Covers 10 comprehensive levels from linguistic classification, Khortha, Nagpuri,
 * Santhali, Mundari, Kurukh, Ho, Kharia, Kurmali, Panchpargania, folk dances & music,
 * to mixed revision and advanced regional studies.
 */
object RegionalLanguageLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) RegionalLanguageLevel1.TOPIC_HI else RegionalLanguageLevel1.TOPIC_EN
            2 -> if (isHi) RegionalLanguageLevel2.TOPIC_HI else RegionalLanguageLevel2.TOPIC_EN
            3 -> if (isHi) RegionalLanguageLevel3.TOPIC_HI else RegionalLanguageLevel3.TOPIC_EN
            4 -> if (isHi) RegionalLanguageLevel4.TOPIC_HI else RegionalLanguageLevel4.TOPIC_EN
            5 -> if (isHi) RegionalLanguageLevel5.TOPIC_HI else RegionalLanguageLevel5.TOPIC_EN
            6 -> if (isHi) RegionalLanguageLevel6.TOPIC_HI else RegionalLanguageLevel6.TOPIC_EN
            7 -> if (isHi) RegionalLanguageLevel7.TOPIC_HI else RegionalLanguageLevel7.TOPIC_EN
            8 -> if (isHi) RegionalLanguageLevel8.TOPIC_HI else RegionalLanguageLevel8.TOPIC_EN
            9 -> if (isHi) RegionalLanguageLevel9.TOPIC_HI else RegionalLanguageLevel9.TOPIC_EN
            10 -> if (isHi) RegionalLanguageLevel10.TOPIC_HI else RegionalLanguageLevel10.TOPIC_EN
            else -> if (isHi) "क्षेत्रीय एवं जनजातीय भाषा" else "Regional & Tribal Language"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String = "en"): List<Question> {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) RegionalLanguageHindiTranslationsPart1.level1Hi else RegionalLanguageLevel1.questions
            2 -> if (isHi) RegionalLanguageHindiTranslationsPart1.level2Hi else RegionalLanguageLevel2.questions
            3 -> if (isHi) RegionalLanguageHindiTranslationsPart1.level3Hi else RegionalLanguageLevel3.questions
            4 -> if (isHi) RegionalLanguageHindiTranslationsPart1.level4Hi else RegionalLanguageLevel4.questions
            5 -> if (isHi) RegionalLanguageHindiTranslationsPart1.level5Hi else RegionalLanguageLevel5.questions
            6 -> if (isHi) RegionalLanguageHindiTranslationsPart2.level6Hi else RegionalLanguageLevel6.questions
            7 -> if (isHi) RegionalLanguageHindiTranslationsPart2.level7Hi else RegionalLanguageLevel7.questions
            8 -> if (isHi) RegionalLanguageHindiTranslationsPart2.level8Hi else RegionalLanguageLevel8.questions
            9 -> if (isHi) RegionalLanguageHindiTranslationsPart2.level9Hi else RegionalLanguageLevel9.questions
            10 -> if (isHi) RegionalLanguageHindiTranslationsPart2.level10Hi else RegionalLanguageLevel10.questions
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
