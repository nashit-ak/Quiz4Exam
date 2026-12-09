package `in`.bitware.quiz4exam

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Quiz4Exam", appName)
  }

  @Test
  fun `verify build config versioning`() {
    org.junit.Assert.assertTrue(BuildConfig.VERSION_CODE > 0)
    org.junit.Assert.assertNotNull(BuildConfig.VERSION_NAME)
    org.junit.Assert.assertTrue(BuildConfig.VERSION_NAME.isNotEmpty())
  }

  @Test
  fun `verify general hindi and english dataset across all 10 levels`() {
    assertEquals(10, `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository.TOTAL_LEVELS)

    for (levelNum in 1..10) {
      val questions = `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository.getQuestionsForLevel(levelNum, "en")
      assertEquals("Level $levelNum should have exactly 10 questions", 10, questions.size)

      for ((index, q) in questions.withIndex()) {
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have question text", q.questionText.isNotEmpty())
        assertEquals("Question $index in Level $levelNum must have 4 options", 4, q.options.size)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have valid correctOptionIndex", q.correctOptionIndex in 0..3)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have explanation", q.explanation.isNotEmpty())
      }

      val topicEn = `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository.getLevelTopic(levelNum, "en")
      val topicHi = `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository.getLevelTopic(levelNum, "hi")
      org.junit.Assert.assertTrue(topicEn.isNotEmpty())
      org.junit.Assert.assertTrue(topicHi.isNotEmpty())
    }
  }

  @Test
  fun `verify regional tribal language dataset across all 10 levels`() {
    assertEquals(10, `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository.TOTAL_LEVELS)

    for (levelNum in 1..10) {
      val questions = `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository.getQuestionsForLevel(levelNum, "en")
      assertEquals("Level $levelNum should have exactly 10 questions", 10, questions.size)

      for ((index, q) in questions.withIndex()) {
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have question text", q.questionText.isNotEmpty())
        assertEquals("Question $index in Level $levelNum must have 4 options", 4, q.options.size)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have valid correctOptionIndex", q.correctOptionIndex in 0..3)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have explanation", q.explanation.isNotEmpty())
      }

      val topicEn = `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository.getLevelTopic(levelNum, "en")
      val topicHi = `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository.getLevelTopic(levelNum, "hi")
      org.junit.Assert.assertTrue(topicEn.isNotEmpty())
      org.junit.Assert.assertTrue(topicHi.isNotEmpty())
    }
  }

  @Test
  fun `verify quantitative aptitude and mathematics dataset across all 10 levels`() {
    assertEquals(10, `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository.TOTAL_LEVELS)

    for (levelNum in 1..10) {
      val questions = `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository.getQuestionsForLevel(levelNum, "en")
      assertEquals("Level $levelNum should have exactly 10 questions", 10, questions.size)

      for ((index, q) in questions.withIndex()) {
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have question text", q.questionText.isNotEmpty())
        assertEquals("Question $index in Level $levelNum must have 4 options", 4, q.options.size)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have valid correctOptionIndex", q.correctOptionIndex in 0..3)
        org.junit.Assert.assertTrue("Question $index in Level $levelNum must have explanation", q.explanation.isNotEmpty())
      }

      val topicEn = `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository.getLevelTopic(levelNum, "en")
      val topicHi = `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository.getLevelTopic(levelNum, "hi")
      org.junit.Assert.assertTrue(topicEn.isNotEmpty())
      org.junit.Assert.assertTrue(topicHi.isNotEmpty())
    }
  }

  @Test
  fun `verify question issue report intent configuration`() {
    val intent = `in`.bitware.quiz4exam.util.AppConstants.createQuestionIssueReportIntent(
      subjectName = "Jharkhand GK",
      levelNumber = 1,
      questionUID = "1001",
      questionText = "What is the capital of Jharkhand?",
      selectedIssueType = "Wrong Answer / Options",
      optionalUserComment = "Option B is incorrect",
      appVersion = "1.0.0 (Build 1)",
      deviceInfo = "Google Pixel 8 (Android 14, API 34)"
    )
    assertEquals(android.content.Intent.ACTION_SENDTO, intent.action)
    assertEquals(android.net.Uri.parse("mailto:bitware.in@gmail.com"), intent.data)
    assertEquals("[Question Issue Report] - Subject: Jharkhand GK | Level: 1 | UID: 1001", intent.getStringExtra(android.content.Intent.EXTRA_SUBJECT))
    val body = intent.getStringExtra(android.content.Intent.EXTRA_TEXT) ?: ""
    org.junit.Assert.assertTrue(body.contains("bitware.in@gmail.com") == false)
    org.junit.Assert.assertTrue(body.contains("Issue Type: Wrong Answer / Options"))
    org.junit.Assert.assertTrue(body.contains("Question UID: 1001"))
  }

  @Test
  fun `verify rate market intent is pinned to Google Play Store`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val marketIntent = `in`.bitware.quiz4exam.util.AppSupportActions.createRateMarketIntent(context)
    assertEquals(android.content.Intent.ACTION_VIEW, marketIntent.action)
    assertEquals("com.android.vending", marketIntent.`package`)
    org.junit.Assert.assertTrue(
      "Non-Activity context must include FLAG_ACTIVITY_NEW_TASK",
      (marketIntent.flags and android.content.Intent.FLAG_ACTIVITY_NEW_TASK) != 0
    )
  }

  @Test
  fun `verify question issue report uses chooser and NEW_TASK for non-Activity context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val emailIntent = `in`.bitware.quiz4exam.util.AppConstants.createQuestionIssueReportIntent(
      subjectName = "Jharkhand GK",
      levelNumber = 1,
      questionUID = "1001",
      questionText = "Sample",
      selectedIssueType = "Typo"
    )
    val chooser = `in`.bitware.quiz4exam.util.AppConstants.createQuestionIssueReportChooserIntent(
      context = context,
      emailIntent = emailIntent
    )
    assertEquals(android.content.Intent.ACTION_CHOOSER, chooser.action)
    org.junit.Assert.assertTrue(
      "Chooser launched from non-Activity context must include FLAG_ACTIVITY_NEW_TASK",
      (chooser.flags and android.content.Intent.FLAG_ACTIVITY_NEW_TASK) != 0
    )
  }

  @Test
  fun `verify compiled LegalDocumentsProvider contains verbatim 24 sections and zero external URLs`() {
    val sections = `in`.bitware.quiz4exam.ui.legal.LegalDocumentsProvider.getTermsSections()
    assertEquals("Introduction + 24 numbered sections = 25 total sections", 25, sections.size)
    assertEquals("Introduction", sections.first().heading)
    assertEquals("24. Acceptance of Terms", sections.last().heading)

    for (num in 1..24) {
      org.junit.Assert.assertTrue(
        "Section $num must start with '$num. '",
        sections[num].heading.startsWith("$num. ")
      )
    }

    sections.forEach { section ->
      org.junit.Assert.assertTrue(section.heading.isNotBlank())
      org.junit.Assert.assertTrue(section.body.isNotBlank())
      org.junit.Assert.assertFalse(section.body.contains("docs.google.com"))
      org.junit.Assert.assertFalse(section.body.contains("ouid="))
      org.junit.Assert.assertFalse(section.body.contains("Last Updated", ignoreCase = true))
      org.junit.Assert.assertFalse(section.body.contains("23 September 2026"))
    }
  }

  @Test
  fun `verify compiled LegalDocumentsProvider contains verbatim 16-section Privacy Policy and zero external URLs`() {
    val sections = `in`.bitware.quiz4exam.ui.legal.LegalDocumentsProvider.getPrivacyPolicySections()
    assertEquals("Introduction + 16 numbered sections + 2 subsections = 19 entries", 19, sections.size)
    assertEquals("Introduction", sections.first().heading)
    assertEquals("1. Information We Collect", sections[1].heading)
    assertEquals("a. Information You Provide", sections[2].heading)
    assertEquals("b. Information Stored Automatically", sections[3].heading)
    assertEquals("16. Your Acceptance", sections.last().heading)

    for (num in 2..16) {
      org.junit.Assert.assertTrue(
        "Privacy section $num must start with '$num. '",
        sections[num + 2].heading.startsWith("$num. ")
      )
    }

    sections.forEach { section ->
      org.junit.Assert.assertTrue(section.heading.isNotBlank())
      org.junit.Assert.assertTrue(section.body.isNotBlank())
      org.junit.Assert.assertFalse(section.body.contains("http://"))
      org.junit.Assert.assertFalse(section.body.contains("https://"))
      org.junit.Assert.assertFalse(section.body.contains("Last Updated", ignoreCase = true))
      org.junit.Assert.assertFalse(section.body.contains("23 September 2026"))
    }
  }

  @Test
  fun `verify app support email intent targets bitware_in_gmail with diagnostics and chooser`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val uid1 = `in`.bitware.quiz4exam.util.AppSupportActions.getOrCreateSupportUid(context)
    val uid2 = `in`.bitware.quiz4exam.util.AppSupportActions.getOrCreateSupportUid(context)
    assertEquals(10, uid1.length)
    assertEquals("Support UID should persist stably across calls", uid1, uid2)

    val emailIntent = `in`.bitware.quiz4exam.util.AppSupportActions.createAppSupportEmailIntent(
      userUid = uid1,
      appVersion = "1.0.2"
    )
    assertEquals(android.content.Intent.ACTION_SENDTO, emailIntent.action)
    assertEquals(android.net.Uri.parse("mailto:bitware.in@gmail.com"), emailIntent.data)
    assertEquals(
      "bitware.in@gmail.com",
      emailIntent.getStringArrayExtra(android.content.Intent.EXTRA_EMAIL)?.firstOrNull()
    )
    assertEquals(
      "Quiz4Exam App Support / Issue Report",
      emailIntent.getStringExtra(android.content.Intent.EXTRA_SUBJECT)
    )
    val body = emailIntent.getStringExtra(android.content.Intent.EXTRA_TEXT) ?: ""
    org.junit.Assert.assertTrue(body.contains("App: Quiz4Exam (v1.0.2)"))
    org.junit.Assert.assertTrue(body.contains("Support ID (UID): $uid1"))
    org.junit.Assert.assertTrue(body.contains("Describe your issue or feedback below:"))

    val chooser = `in`.bitware.quiz4exam.util.AppSupportActions.createAppSupportEmailChooserIntent(
      context = context,
      emailIntent = emailIntent,
      currentLanguage = "en"
    )
    assertEquals(android.content.Intent.ACTION_CHOOSER, chooser.action)
    org.junit.Assert.assertTrue(
      "Chooser launched from non-Activity context must include FLAG_ACTIVITY_NEW_TASK",
      (chooser.flags and android.content.Intent.FLAG_ACTIVITY_NEW_TASK) != 0
    )
  }
}
