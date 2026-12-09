package `in`.bitware.quiz4exam.data.levels

import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel1
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel10
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel2
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel3
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel4
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel5
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel6
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel7
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel8
import `in`.bitware.quiz4exam.data.levels.language.GeneralLanguageLevel9
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.Question

/**
 * Repository managing General Hindi & English (Language Paper) quiz levels and question data.
 * Covers 10 comprehensive levels from Hindi grammar/vocabulary to English grammar/vocabulary,
 * idioms, phrases, and sentence correction:
 * Level 1: Hindi Vyakaran - Varnamala, Sandhi & Shabda Vichar
 * Level 2: English Grammar - Parts of Speech & Articles
 * Level 3: Hindi Vyakaran - Sangya, Sarvanam, Visheshan & Kriya
 * Level 4: English Grammar - Prepositions, Tenses & Subject-Verb Agreement
 * Level 5: Hindi Vyakaran - Karak, Samas, Upsarg & Pratyay
 * Level 6: English Vocabulary - Synonyms & Antonyms
 * Level 7: Hindi Shabdavali - Vilom, Paryayvachi & Anekarthi
 * Level 8: English Grammar - Active/Passive Voice & Direct/Indirect Speech
 * Level 9: Idioms, Phrases & Lokoktiyan (Hindi & English)
 * Level 10: Sentence Correction, Spellings & One Word Substitution
 */
object GeneralLanguageLevelsRepository {
    const val TOTAL_LEVELS = 10
    const val QUESTIONS_PER_LEVEL = 10
    const val POINTS_PER_CORRECT_ANSWER = 3
    const val MAX_POINTS_PER_LEVEL = 30
    const val PASS_MARK_THRESHOLD = 5 // User must answer at least 5 out of 10 questions correctly to unlock next level

    fun getLevelTopic(levelNumber: Int, language: String = "en"): String {
        val isHi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHi) GeneralLanguageLevel1.TOPIC_HI else GeneralLanguageLevel1.TOPIC_EN
            2 -> if (isHi) GeneralLanguageLevel2.TOPIC_HI else GeneralLanguageLevel2.TOPIC_EN
            3 -> if (isHi) GeneralLanguageLevel3.TOPIC_HI else GeneralLanguageLevel3.TOPIC_EN
            4 -> if (isHi) GeneralLanguageLevel4.TOPIC_HI else GeneralLanguageLevel4.TOPIC_EN
            5 -> if (isHi) GeneralLanguageLevel5.TOPIC_HI else GeneralLanguageLevel5.TOPIC_EN
            6 -> if (isHi) GeneralLanguageLevel6.TOPIC_HI else GeneralLanguageLevel6.TOPIC_EN
            7 -> if (isHi) GeneralLanguageLevel7.TOPIC_HI else GeneralLanguageLevel7.TOPIC_EN
            8 -> if (isHi) GeneralLanguageLevel8.TOPIC_HI else GeneralLanguageLevel8.TOPIC_EN
            9 -> if (isHi) GeneralLanguageLevel9.TOPIC_HI else GeneralLanguageLevel9.TOPIC_EN
            10 -> if (isHi) GeneralLanguageLevel10.TOPIC_HI else GeneralLanguageLevel10.TOPIC_EN
            else -> if (isHi) "सामान्य हिंदी एवं अंग्रेजी" else "General Hindi & English"
        }
    }

    fun getQuestionsForLevel(levelNumber: Int, language: String): List<Question> {
        val isHindi = language == "hi"
        return when (levelNumber) {
            1 -> if (isHindi) GeneralLanguageLevel1.questionsHi else GeneralLanguageLevel1.questionsEn
            2 -> if (isHindi) GeneralLanguageLevel2.questionsHi else GeneralLanguageLevel2.questionsEn
            3 -> if (isHindi) GeneralLanguageLevel3.questionsHi else GeneralLanguageLevel3.questionsEn
            4 -> if (isHindi) GeneralLanguageLevel4.questionsHi else GeneralLanguageLevel4.questionsEn
            5 -> if (isHindi) GeneralLanguageLevel5.questionsHi else GeneralLanguageLevel5.questionsEn
            6 -> if (isHindi) GeneralLanguageLevel6.questionsHi else GeneralLanguageLevel6.questionsEn
            7 -> if (isHindi) GeneralLanguageLevel7.questionsHi else GeneralLanguageLevel7.questionsEn
            8 -> if (isHindi) GeneralLanguageLevel8.questionsHi else GeneralLanguageLevel8.questionsEn
            9 -> if (isHindi) GeneralLanguageLevel9.questionsHi else GeneralLanguageLevel9.questionsEn
            10 -> if (isHindi) GeneralLanguageLevel10.questionsHi else GeneralLanguageLevel10.questionsEn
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
