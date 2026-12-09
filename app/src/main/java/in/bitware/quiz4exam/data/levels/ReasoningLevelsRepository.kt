package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel1
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel2
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel3
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel4
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel5
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel6
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel7
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel8
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel9
import `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningLevel10
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing Mental Ability & Reasoning (Brain-Matrix) quiz levels and question data.
 * Covers 10 comprehensive levels from Series, Coding-Decoding, Analogy, Classification,
 * Blood Relations, Direction & Distance, Order & Ranking, Syllogism, Arithmetical Reasoning, to Non-Verbal / Mirror Images.
 */
object ReasoningLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) ReasoningLevel1.TOPIC_HI else ReasoningLevel1.TOPIC_EN
            2 -> if (isHi) ReasoningLevel2.TOPIC_HI else ReasoningLevel2.TOPIC_EN
            3 -> if (isHi) ReasoningLevel3.TOPIC_HI else ReasoningLevel3.TOPIC_EN
            4 -> if (isHi) ReasoningLevel4.TOPIC_HI else ReasoningLevel4.TOPIC_EN
            5 -> if (isHi) ReasoningLevel5.TOPIC_HI else ReasoningLevel5.TOPIC_EN
            6 -> if (isHi) ReasoningLevel6.TOPIC_HI else ReasoningLevel6.TOPIC_EN
            7 -> if (isHi) ReasoningLevel7.TOPIC_HI else ReasoningLevel7.TOPIC_EN
            8 -> if (isHi) ReasoningLevel8.TOPIC_HI else ReasoningLevel8.TOPIC_EN
            9 -> if (isHi) ReasoningLevel9.TOPIC_HI else ReasoningLevel9.TOPIC_EN
            10 -> if (isHi) ReasoningLevel10.TOPIC_HI else ReasoningLevel10.TOPIC_EN
            else -> if (isHi) "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning"
        }
    }

    /**
     * Retrieves questions for a specific level (1 to 10).
     */
    fun getQuestionsForLevel(levelNumber: Int, language: String = "en"): List<Question> {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart1.level1Hi else ReasoningLevel1.questions
            2 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart1.level2Hi else ReasoningLevel2.questions
            3 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart1.level3Hi else ReasoningLevel3.questions
            4 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart1.level4Hi else ReasoningLevel4.questions
            5 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart1.level5Hi else ReasoningLevel5.questions
            6 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart2.level6Hi else ReasoningLevel6.questions
            7 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart2.level7Hi else ReasoningLevel7.questions
            8 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart2.level8Hi else ReasoningLevel8.questions
            9 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart2.level9Hi else ReasoningLevel9.questions
            10 -> if (isHi) `in`.bitware.quiz4exam.data.levels.reasoning.ReasoningHindiTranslationsPart2.level10Hi else ReasoningLevel10.questions
            else -> emptyList()
        }
    }

    /**
     * Checks if a level has questions available.
     */
    fun hasQuestionsForLevel(levelNumber: Int, language: String = "en"): Boolean {
        return getQuestionsForLevel(levelNumber, language).isNotEmpty()
    }

    /**
     * Checks if a level is unlocked.
     * Level 1 is always unlocked by default.
     * Level N (N > 1) is unlocked if isUnlockedCheck(levelNumber) is true AND Level N has questions.
     */
    fun isLevelUnlocked(
        levelNumber: Int,
        language: String = "en",
        isUnlockedCheck: (Int) -> Boolean
    ): Boolean {
        val questions = getQuestionsForLevel(levelNumber, language)
        if (questions.isEmpty()) return false
        return if (levelNumber == 1) {
            true
        } else {
            isUnlockedCheck(levelNumber)
        }
    }

    /**
     * Checks if the next level exists and has questions.
     */
    fun hasNextLevel(currentLevel: Int, language: String = "en"): Boolean {
        val nextLevel = currentLevel + 1
        return nextLevel <= TOTAL_LEVELS && hasQuestionsForLevel(nextLevel, language)
    }

    /**
     * Returns metadata for all 10 reasoning levels.
     */
    fun getAllLevels(
        language: String,
        isUnlockedCheck: (Int) -> Boolean,
        isCompletedCheck: (Int) -> Boolean = { false }
    ): List<LevelInfo> {
        return (1..TOTAL_LEVELS).map { levelNum ->
            val questions = getQuestionsForLevel(levelNum, language)
            val unlocked = isLevelUnlocked(levelNum, language, isUnlockedCheck)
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
