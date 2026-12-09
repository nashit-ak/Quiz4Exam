package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel1
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel10
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel2
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel3
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel4
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel5
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel6
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel7
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel8
import `in`.bitware.quiz4exam.data.levels.gs.GeneralStudiesLevel9
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing General Studies (GS) quiz levels and question data.
 * Features 10 comprehensive levels covering the entire JPSC/JSSC General Studies syllabus:
 * Level 1: Indian Polity & Constitution Basics
 * Level 2: Ancient & Medieval Indian History
 * Level 3: Modern Indian History & Freedom Struggle
 * Level 4: Physical & Indian Geography
 * Level 5: Indian Economy & Planning
 * Level 6: General Science - Physics
 * Level 7: General Science - Chemistry
 * Level 8: General Science - Biology & Human Body
 * Level 9: Environment, Ecology & Climate Change
 * Level 10: Advanced General Studies & Indian Heritage
 */
object GeneralStudiesLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) GeneralStudiesLevel1.TOPIC_HI else GeneralStudiesLevel1.TOPIC_EN
            2 -> if (isHi) GeneralStudiesLevel2.TOPIC_HI else GeneralStudiesLevel2.TOPIC_EN
            3 -> if (isHi) GeneralStudiesLevel3.TOPIC_HI else GeneralStudiesLevel3.TOPIC_EN
            4 -> if (isHi) GeneralStudiesLevel4.TOPIC_HI else GeneralStudiesLevel4.TOPIC_EN
            5 -> if (isHi) GeneralStudiesLevel5.TOPIC_HI else GeneralStudiesLevel5.TOPIC_EN
            6 -> if (isHi) GeneralStudiesLevel6.TOPIC_HI else GeneralStudiesLevel6.TOPIC_EN
            7 -> if (isHi) GeneralStudiesLevel7.TOPIC_HI else GeneralStudiesLevel7.TOPIC_EN
            8 -> if (isHi) GeneralStudiesLevel8.TOPIC_HI else GeneralStudiesLevel8.TOPIC_EN
            9 -> if (isHi) GeneralStudiesLevel9.TOPIC_HI else GeneralStudiesLevel9.TOPIC_EN
            10 -> if (isHi) GeneralStudiesLevel10.TOPIC_HI else GeneralStudiesLevel10.TOPIC_EN
            else -> if (isHi) "सामान्य अध्ययन" else "General Studies"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String): List<Question> {
        val isHindi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHindi) GeneralStudiesLevel1.questionsHi else GeneralStudiesLevel1.questionsEn
            2 -> if (isHindi) GeneralStudiesLevel2.questionsHi else GeneralStudiesLevel2.questionsEn
            3 -> if (isHindi) GeneralStudiesLevel3.questionsHi else GeneralStudiesLevel3.questionsEn
            4 -> if (isHindi) GeneralStudiesLevel4.questionsHi else GeneralStudiesLevel4.questionsEn
            5 -> if (isHindi) GeneralStudiesLevel5.questionsHi else GeneralStudiesLevel5.questionsEn
            6 -> if (isHindi) GeneralStudiesLevel6.questionsHi else GeneralStudiesLevel6.questionsEn
            7 -> if (isHindi) GeneralStudiesLevel7.questionsHi else GeneralStudiesLevel7.questionsEn
            8 -> if (isHindi) GeneralStudiesLevel8.questionsHi else GeneralStudiesLevel8.questionsEn
            9 -> if (isHindi) GeneralStudiesLevel9.questionsHi else GeneralStudiesLevel9.questionsEn
            10 -> if (isHindi) GeneralStudiesLevel10.questionsHi else GeneralStudiesLevel10.questionsEn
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
