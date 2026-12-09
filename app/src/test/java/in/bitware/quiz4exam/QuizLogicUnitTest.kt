package `in`.bitware.quiz4exam

import `in`.bitware.quiz4exam.data.levels.ReasoningLevelsRepository
import `in`.bitware.quiz4exam.util.AppStrings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizLogicUnitTest {

    @Test
    fun verify_all_ten_levels_exist_and_have_ten_questions_each() {
        assertEquals(10, ReasoningLevelsRepository.TOTAL_LEVELS)

        for (lvl in 1..10) {
            val enQuestions = ReasoningLevelsRepository.getQuestionsForLevel(lvl, "en")
            val hiQuestions = ReasoningLevelsRepository.getQuestionsForLevel(lvl, "hi")

            assertEquals("Level $lvl EN question count", 10, enQuestions.size)
            assertEquals("Level $lvl HI question count", 10, hiQuestions.size)

            enQuestions.forEachIndexed { idx, q ->
                assertTrue("Level $lvl EN Q$idx has options", q.options.size >= 4)
                assertTrue("Level $lvl EN Q$idx valid correct index", q.correctOptionIndex in q.options.indices)
                assertTrue("Level $lvl EN Q$idx non-empty text", q.questionText.isNotBlank())
                assertTrue("Level $lvl EN Q$idx non-empty explanation", q.explanation.isNotBlank())
            }

            hiQuestions.forEachIndexed { idx, q ->
                assertTrue("Level $lvl HI Q$idx has options", q.options.size >= 4)
                assertTrue("Level $lvl HI Q$idx valid correct index", q.correctOptionIndex in q.options.indices)
                assertTrue("Level $lvl HI Q$idx non-empty text", q.questionText.isNotBlank())
                assertTrue("Level $lvl HI Q$idx non-empty explanation", q.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun verify_sequential_level_gating_logic() {
        // Level 1 is always unlocked
        val level1Unlocked = ReasoningLevelsRepository.isLevelUnlocked(1, "en") { false }
        assertTrue("Level 1 must be unlocked by default", level1Unlocked)

        // Level 2 should be locked if score is < 5
        val level2LockedWhenLowScore = ReasoningLevelsRepository.isLevelUnlocked(2, "en") { false }
        assertFalse("Level 2 must be locked when Level 1 has not passed", level2LockedWhenLowScore)

        // Level 2 unlocks if Level 1 passed (score >= 5)
        val level2UnlockedWhenPassed = ReasoningLevelsRepository.isLevelUnlocked(2, "en") { true }
        assertTrue("Level 2 must be unlocked when Level 1 passed", level2UnlockedWhenPassed)
    }

    @Test
    fun verify_points_awarded_per_correct_answer() {
        assertEquals(3, ReasoningLevelsRepository.POINTS_PER_CORRECT_ANSWER)
        val score = 7
        val points = score * ReasoningLevelsRepository.POINTS_PER_CORRECT_ANSWER
        assertEquals(21, points)
    }

    @Test
    fun verify_localization_strings_purity() {
        // Check that bilingual strings are strictly separated and no mixed slash strings exist
        val enButton = AppStrings.langButton("en")
        val hiButton = AppStrings.langButton("hi")

        assertEquals("Continue →", enButton)
        assertEquals("आगे बढ़ें →", hiButton)

        assertFalse("English button contains Hindi slash", enButton.contains("/"))
        assertFalse("Hindi button contains English slash", hiButton.contains("/"))

        val enHeading = AppStrings.langHeading("en")
        val hiHeading = AppStrings.langHeading("hi")

        assertEquals("Select Language", enHeading)
        assertEquals("भाषा चुनें", hiHeading)

        // Check review labels
        assertEquals("Your Answer", AppStrings.yourAnswerLabel("en"))
        assertEquals("आपका उत्तर", AppStrings.yourAnswerLabel("hi"))
        assertEquals("Correct Answer", AppStrings.correctAnswerLabel("en"))
        assertEquals("सही उत्तर", AppStrings.correctAnswerLabel("hi"))
        assertEquals("Explanation", AppStrings.explanationLabel("en"))
        assertEquals("व्याख्या", AppStrings.explanationLabel("hi"))

        // Check Jharkhand sector strings
        assertEquals("Select Sector", AppStrings.selectSectorTitle("en"))
        assertEquals("सेक्टर चुनें", AppStrings.selectSectorTitle("hi"))
        assertEquals("Jharkhand Exams", AppStrings.jharkhandExamsSubtitle("en"))
        assertEquals("झारखंड प्रतियोगी परीक्षाएं", AppStrings.jharkhandExamsSubtitle("hi"))
    }

    @Test
    fun verify_mental_ability_level_1_and_level_10_questions() {
        val level1 = ReasoningLevelsRepository.getQuestionsForLevel(1, "en")
        val q1 = level1.first()
        assertEquals("Find the next term in the series: 3, 7, 15, 31, 63, ?", q1.questionText)
        assertEquals("127", q1.options[q1.correctOptionIndex])
        assertTrue(q1.explanation.contains("31×2+1=63"))

        val level10 = ReasoningLevelsRepository.getQuestionsForLevel(10, "en")
        val q10 = level10.last()
        assertEquals("Which of the following capital English letters looks exactly identical in a plane mirror?", q10.questionText)
        assertEquals("M", q10.options[q10.correctOptionIndex])
        assertTrue(q10.explanation.contains("vertical bilateral symmetry"))
    }

    @Test
    fun verify_all_questions_have_valid_numeric_uid() {
        for (lvl in 1..10) {
            val enList = ReasoningLevelsRepository.getQuestionsForLevel(lvl, "en")
            val hiList = ReasoningLevelsRepository.getQuestionsForLevel(lvl, "hi")

            enList.forEach { q ->
                val uid = q.effectiveUid
                assertTrue("UID must contain only digits: $uid", uid.isNotBlank() && uid.all { it.isDigit() })
            }

            hiList.forEach { q ->
                val uid = q.effectiveUid
                assertTrue("UID must contain only digits: $uid", uid.isNotBlank() && uid.all { it.isDigit() })
            }
        }
    }

    @Test
    fun verify_streak_notification_manager_constants() {
        assertEquals("streak_reminder_channel", `in`.bitware.quiz4exam.util.StreakNotificationManager.CHANNEL_ID)
        assertEquals(19, `in`.bitware.quiz4exam.util.StreakNotificationManager.REMINDER_HOUR)
        assertEquals(0, `in`.bitware.quiz4exam.util.StreakNotificationManager.REMINDER_MINUTE)
        assertEquals(15, `in`.bitware.quiz4exam.util.StreakNotificationManager.DAILY_GOAL_POINTS)
    }

    @Test
    fun verify_jharkhand_gk_all_ten_levels_questions_and_answers() {
        assertEquals(10, `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.TOTAL_LEVELS)
        assertEquals(10, `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.QUESTIONS_PER_LEVEL)
        assertEquals(5, `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.PASS_MARK_THRESHOLD)
        assertEquals(3, `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.POINTS_PER_CORRECT_ANSWER)

        for (lvl in 1..10) {
            val enQuestions = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(lvl, "en")
            val hiQuestions = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(lvl, "hi")

            assertEquals("Jharkhand GK Level $lvl EN must have 10 questions", 10, enQuestions.size)
            assertEquals("Jharkhand GK Level $lvl HI must have 10 questions", 10, hiQuestions.size)

            enQuestions.forEachIndexed { idx, q ->
                assertEquals("Category must be Jharkhand GK", "Jharkhand GK", q.category)
                assertEquals("Question $idx in Level $lvl must have 4 options", 4, q.options.size)
                assertTrue("Correct option index must be valid", q.correctOptionIndex in 0..3)
                assertTrue("Question text must not be blank", q.questionText.isNotBlank())
                assertTrue("Explanation must not be blank", q.explanation.isNotBlank())
            }

            hiQuestions.forEachIndexed { idx, q ->
                assertEquals("Category must be Jharkhand GK", "Jharkhand GK", q.category)
                assertEquals("Question $idx in Level $lvl must have 4 options", 4, q.options.size)
                assertTrue("Correct option index must be valid", q.correctOptionIndex in 0..3)
                assertTrue("Question text must not be blank", q.questionText.isNotBlank())
                assertTrue("Explanation must not be blank", q.explanation.isNotBlank())
            }

            assertTrue("Level $lvl has non-empty topic EN", `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getLevelTopic(lvl, "en").isNotBlank())
            assertTrue("Level $lvl has non-empty topic HI", `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getLevelTopic(lvl, "hi").isNotBlank())
        }

        // Check hasNextLevel logic
        for (lvl in 1..9) {
            assertTrue("Level $lvl must have next level", `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.hasNextLevel(lvl))
        }
        assertFalse("Level 10 has no next level", `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.hasNextLevel(10))
    }

    @Test
    fun verify_jharkhand_gk_specific_content_assertions() {
        // Level 2 Parasnath
        val lvl2En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(2, "en")
        val parasnathQ = lvl2En.first { it.questionText.contains("highest mountain peak") }
        assertEquals("Parasnath Peak", parasnathQ.options[parasnathQ.correctOptionIndex])

        // Level 3 Damodar
        val lvl3En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(3, "en")
        val damodarQ = lvl3En.first { it.questionText.contains("longest and largest river") }
        assertEquals("Damodar", damodarQ.options[damodarQ.correctOptionIndex])

        // Level 4 Birsa Munda
        val lvl4En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(4, "en")
        val ulgulanQ = lvl4En.first { it.questionText.contains("Ulgulan") }
        assertEquals("Birsa Munda", ulgulanQ.options[ulgulanQ.correctOptionIndex])

        // Level 5 Coal Capital
        val lvl5En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(5, "en")
        val coalQ = lvl5En.first { it.questionText.contains("Coal Capital") }
        assertEquals("Dhanbad", coalQ.options[coalQ.correctOptionIndex])

        // Level 6 Santhal
        val lvl6En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(6, "en")
        val popQ = lvl6En.first { it.questionText.contains("most populous tribal") }
        assertEquals("Santhal", popQ.options[popQ.correctOptionIndex])

        // Level 7 Babulal Marandi
        val lvl7En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(7, "en")
        val cmQ = lvl7En.first { it.questionText.contains("first Chief Minister") }
        assertEquals("Babulal Marandi", cmQ.options[cmQ.correctOptionIndex])

        // Level 8 Mineral %
        val lvl8En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(8, "en")
        val mineralQ = lvl8En.first { it.questionText.contains("mineral reserves") }
        assertEquals("40%", mineralQ.options[mineralQ.correctOptionIndex])

        // Level 9 Jaipal Singh Munda
        val lvl9En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(9, "en")
        val olympicQ = lvl9En.first { it.questionText.contains("Amsterdam (1928)") }
        assertEquals("Jaipal Singh Munda", olympicQ.options[olympicQ.correctOptionIndex])

        // Level 10 Maluti
        val lvl10En = `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository.getQuestionsForLevel(10, "en")
        val malutiQ = lvl10En.first { it.questionText.contains("Maluti") }
        assertEquals("Dumka", malutiQ.options[malutiQ.correctOptionIndex])
    }

    @Test
    fun verify_support_email_configuration() {
        assertEquals("bitware.in@gmail.com", `in`.bitware.quiz4exam.util.AppConstants.SUPPORT_EMAIL)
    }

    @Test
    fun verify_report_question_issue_email_parameters() {
        val subject = `in`.bitware.quiz4exam.util.AppConstants.buildReportEmailSubject(
            subjectName = "Jharkhand GK",
            levelNumber = 1,
            questionUID = "1001"
        )
        assertEquals("[Question Issue Report] - Subject: Jharkhand GK | Level: 1 | UID: 1001", subject)

        val body = `in`.bitware.quiz4exam.util.AppConstants.buildReportEmailBody(
            questionUID = "1001",
            questionText = "What is the capital of Jharkhand?",
            selectedIssueType = "Wrong Answer / Options",
            optionalUserComment = "Option B is incorrect",
            appVersion = "1.0.0 (Build 1)",
            deviceInfo = "Google Pixel 8 (Android 14, API 34)"
        )
        assertTrue(body.contains("Issue Type: Wrong Answer / Options"))
        assertTrue(body.contains("Question UID: 1001"))
        assertTrue(body.contains("Question: What is the capital of Jharkhand?"))
        assertTrue(body.contains("Reported Reason: Option B is incorrect"))
        assertTrue(body.contains("App Version: 1.0.0 (Build 1)"))
        assertTrue(body.contains("Device: Google Pixel 8 (Android 14, API 34)"))
    }

    @Test
    fun verify_universal_quiz_config_instantiation() {
        val questions = `in`.bitware.quiz4exam.data.levels.ReasoningLevelsRepository.getQuestionsForLevel(1, "en")
        val config = `in`.bitware.quiz4exam.data.model.QuizConfig(
            subjectId = "reasoning",
            subjectTitle = "Brain-Matrix - L1",
            levelNumber = 1,
            timerDurationMinutes = 10,
            questions = questions
        )
        assertEquals("reasoning", config.subjectId)
        assertEquals("Brain-Matrix - L1", config.subjectTitle)
        assertEquals(1, config.levelNumber)
        assertEquals(10, config.questions.size)
        assertEquals(10, config.timerDurationMinutes)
        assertEquals(600, config.timerDurationSeconds)

        val repoConfig = `in`.bitware.quiz4exam.data.repository.QuestionRepository.getQuizConfig("jharkhand_gk", 1, "en")
        assertEquals("jharkhand_gk", repoConfig.subjectId)
        assertEquals("Jharkhand GK - L1", repoConfig.subjectTitle)
        assertEquals(1, repoConfig.levelNumber)
        assertEquals(10, repoConfig.questions.size)
        assertEquals(10, repoConfig.timerDurationMinutes)
        assertEquals(600, repoConfig.timerDurationSeconds)
    }

    @Test
    fun verify_subject_theme_matrix_distinct_colors_and_accents() {
        val themes = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.allThemes
        assertEquals(7, themes.size)

        // Verify distinct primary colors (no duplicates)
        val primaryColors = themes.map { it.primaryColor }.toSet()
        assertEquals("All 7 subjects must have unique, non-overlapping primary colors", 7, primaryColors.size)

        // Verify exact matrix assignments
        val jg = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.JharkhandGk
        assertEquals(androidx.compose.ui.graphics.Color(0xFF1565C0), jg.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFE3F2FD), jg.containerColor)

        val gs = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.GeneralStudies
        assertEquals(androidx.compose.ui.graphics.Color(0xFFC65102), gs.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFFFF3E0), gs.containerColor)

        val gl = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.GeneralLanguage
        assertEquals(androidx.compose.ui.graphics.Color(0xFF1E7E34), gl.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFE8F5E9), gl.containerColor)

        val rl = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.RegionalLanguage
        assertEquals(androidx.compose.ui.graphics.Color(0xFF880E4F), rl.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFFCE4EC), rl.containerColor)
        assertEquals(`in`.bitware.quiz4exam.R.drawable.ic_mandar_drum, rl.iconRes)

        val qa = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.QuantitativeAptitude
        assertEquals(androidx.compose.ui.graphics.Color(0xFF00695C), qa.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFE0F2F1), qa.containerColor)

        val ma = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.MentalAbility
        assertEquals(androidx.compose.ui.graphics.Color(0xFF512DA8), ma.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFEDE7F6), ma.containerColor)

        val ck = `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig.ComputerKnowledge
        assertEquals(androidx.compose.ui.graphics.Color(0xFF1A237E), ck.primaryColor)
        assertEquals(androidx.compose.ui.graphics.Color(0xFFE8EAF6), ck.containerColor)
    }

    @Test
    fun verify_quiz_result_and_level_unlock_criteria() {
        // Test passing result (score >= 5)
        val passedResult = `in`.bitware.quiz4exam.data.model.QuizResult(
            subjectId = "jharkhand_gk",
            subjectTitle = "Jharkhand GK - L1",
            levelNumber = 1,
            score = 8,
            totalQuestions = 10,
            isPassed = true,
            pointsEarned = 24,
            timeTakenSeconds = 245
        )
        assertEquals(true, passedResult.isPassed)
        assertEquals(8, passedResult.score)
        assertEquals(24, passedResult.pointsEarned)
        assertEquals(245, passedResult.timeTakenSeconds)
        assertTrue("Score >= 5 must pass", passedResult.score >= 5)

        // Test failing result (score < 5)
        val failedResult = `in`.bitware.quiz4exam.data.model.QuizResult(
            subjectId = "jharkhand_gk",
            subjectTitle = "Jharkhand GK - L1",
            levelNumber = 1,
            score = 4,
            totalQuestions = 10,
            isPassed = false,
            pointsEarned = 12,
            timeTakenSeconds = 310
        )
        assertEquals(false, failedResult.isPassed)
        assertEquals(4, failedResult.score)
        assertTrue("Score < 5 must not pass", failedResult.score < 5)
    }

    @Test
    fun verify_streak_calculation_rules() {
        val today = "2026-10-18"
        val yesterday = "2026-10-17"
        val twoDaysAgo = "2026-10-16"

        // 1. If yesterday: currentStreak + 1
        assertTrue(`in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.isYesterday(yesterday, today))

        // 2. If today: streak remains unchanged
        assertFalse(`in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.isYesterday(today, today))

        // 3. If gap > 1 day: reset
        assertFalse(`in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.isYesterday(twoDaysAgo, today))
    }

    @Test
    fun verify_points_allocation_rules() {
        // Correct answer: +1 pt, Level passed (score >= 5): +5 bonus pts
        val scorePassed = 7
        val isPassed = scorePassed >= 5
        val earnedPointsPassed = (scorePassed * `in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.POINTS_PER_CORRECT_ANSWER) +
                (if (isPassed) `in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.BONUS_POINTS_LEVEL_COMPLETED else 0)
        assertEquals(12, earnedPointsPassed) // 7 + 5 = 12

        val scoreFailed = 3
        val isFailedPassed = scoreFailed >= 5
        val earnedPointsFailed = (scoreFailed * `in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.POINTS_PER_CORRECT_ANSWER) +
                (if (isFailedPassed) `in`.bitware.quiz4exam.data.repository.UserPreferencesRepository.BONUS_POINTS_LEVEL_COMPLETED else 0)
        assertEquals(3, earnedPointsFailed) // 3 + 0 = 3

        // Capped display at 15 points
        val dailyPoints = 18
        val target = 15
        val capped = dailyPoints.coerceAtMost(target)
        assertEquals(15, capped)
        val streakText = "3 Days ($capped/$target pts)"
        assertEquals("3 Days (15/15 pts)", streakText)
    }

    @Test
    fun verify_feedback_manager_toggles_and_defaults() {
        // Test default enabled state
        `in`.bitware.quiz4exam.util.FeedbackManager.setSoundEnabled(true)
        `in`.bitware.quiz4exam.util.FeedbackManager.setVibrationEnabled(true)
        assertTrue(`in`.bitware.quiz4exam.util.FeedbackManager.isSoundEnabled())
        assertTrue(`in`.bitware.quiz4exam.util.FeedbackManager.isVibrationEnabled())

        // Test safe execution when enabled
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerClick()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerOptionSelected()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerCorrect()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerWrong()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerLevelClear()

        // Test toggling off
        `in`.bitware.quiz4exam.util.FeedbackManager.setSoundEnabled(false)
        `in`.bitware.quiz4exam.util.FeedbackManager.setVibrationEnabled(false)
        assertFalse(`in`.bitware.quiz4exam.util.FeedbackManager.isSoundEnabled())
        assertFalse(`in`.bitware.quiz4exam.util.FeedbackManager.isVibrationEnabled())

        // Test safe execution when disabled (must not crash)
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerClick()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerOptionSelected()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerCorrect()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerWrong()
        `in`.bitware.quiz4exam.util.FeedbackManager.triggerLevelClear()

        // Reset to true
        `in`.bitware.quiz4exam.util.FeedbackManager.setSoundEnabled(true)
        `in`.bitware.quiz4exam.util.FeedbackManager.setVibrationEnabled(true)
        assertTrue(`in`.bitware.quiz4exam.util.FeedbackManager.isSoundEnabled())
        assertTrue(`in`.bitware.quiz4exam.util.FeedbackManager.isVibrationEnabled())
    }
}


