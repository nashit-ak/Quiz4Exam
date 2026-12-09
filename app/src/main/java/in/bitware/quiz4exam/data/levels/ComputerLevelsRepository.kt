package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel1
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel2
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel3
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel4
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel5
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel6
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel7
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel8
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel9
import `in`.bitware.quiz4exam.data.levels.computer.ComputerLevel10
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing Computer Knowledge & Information Tech quiz levels and question data.
 * Covers 10 levels from Computer Fundamentals, CPU & Hardware, Memory & Storage, Operating Systems,
 * MS Office, Networking, Internet & Protocols, Cybersecurity, DBMS & SQL, to Emerging Tech & IT Abbreviations.
 */
object ComputerLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) ComputerLevel1.TOPIC_HI else ComputerLevel1.TOPIC_EN
            2 -> if (isHi) ComputerLevel2.TOPIC_HI else ComputerLevel2.TOPIC_EN
            3 -> if (isHi) ComputerLevel3.TOPIC_HI else ComputerLevel3.TOPIC_EN
            4 -> if (isHi) ComputerLevel4.TOPIC_HI else ComputerLevel4.TOPIC_EN
            5 -> if (isHi) ComputerLevel5.TOPIC_HI else ComputerLevel5.TOPIC_EN
            6 -> if (isHi) ComputerLevel6.TOPIC_HI else ComputerLevel6.TOPIC_EN
            7 -> if (isHi) ComputerLevel7.TOPIC_HI else ComputerLevel7.TOPIC_EN
            8 -> if (isHi) ComputerLevel8.TOPIC_HI else ComputerLevel8.TOPIC_EN
            9 -> if (isHi) ComputerLevel9.TOPIC_HI else ComputerLevel9.TOPIC_EN
            10 -> if (isHi) ComputerLevel10.TOPIC_HI else ComputerLevel10.TOPIC_EN
            else -> if (isHi) "कंप्यूटर ज्ञान एवं सूचना प्रौद्योगिकी" else "Computer Knowledge & Information Tech"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String = "en"): List<Question> {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart1.level1Hi else ComputerLevel1.questions
            2 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart1.level2Hi else ComputerLevel2.questions
            3 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart1.level3Hi else ComputerLevel3.questions
            4 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart1.level4Hi else ComputerLevel4.questions
            5 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart1.level5Hi else ComputerLevel5.questions
            6 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart2.level6Hi else ComputerLevel6.questions
            7 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart2.level7Hi else ComputerLevel7.questions
            8 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart2.level8Hi else ComputerLevel8.questions
            9 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart2.level9Hi else ComputerLevel9.questions
            10 -> if (isHi) `in`.bitware.quiz4exam.data.levels.computer.ComputerHindiTranslationsPart2.level10Hi else ComputerLevel10.questions
            else -> emptyList()
        }
    }

    fun hasQuestionsForLevel(levelNumber: Int): Boolean {
        return getQuestionsForLevel(levelNumber).isNotEmpty()
    }

    fun isLevelUnlocked(
        levelNumber: Int,
        isUnlockedCheck: (Int) -> Boolean
    ): Boolean {
        val questions = getQuestionsForLevel(levelNumber)
        if (questions.isEmpty()) return false
        return if (levelNumber == 1) {
            true
        } else {
            isUnlockedCheck(levelNumber)
        }
    }

    fun hasNextLevel(currentLevel: Int): Boolean {
        val nextLevel = currentLevel + 1
        return nextLevel <= TOTAL_LEVELS && hasQuestionsForLevel(nextLevel)
    }

    fun getAllLevels(
        language: String,
        isUnlockedCheck: (Int) -> Boolean,
        isCompletedCheck: (Int) -> Boolean = { false }
    ): List<LevelInfo> {
        return (1..TOTAL_LEVELS).map { levelNum ->
            val questions = getQuestionsForLevel(levelNum, language)
            val unlocked = isLevelUnlocked(levelNum, isUnlockedCheck)
            val completed = isCompletedCheck(levelNum)
            val topic = getLevelTopic(levelNum, language)
            LevelInfo(
                levelNumber = levelNum,
                title = topic,
                isUnlocked = unlocked,
                isCompleted = completed,
                questionsCount = questions.size,
                passConditionThreshold = PASS_MARK_THRESHOLD
            )
        }
    }
}
