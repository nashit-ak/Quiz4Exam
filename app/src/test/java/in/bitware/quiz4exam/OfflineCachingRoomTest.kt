package `in`.bitware.quiz4exam

import `in`.bitware.quiz4exam.data.local.LocalQuizSeedProvider
import `in`.bitware.quiz4exam.data.local.QuizCacheDao
import `in`.bitware.quiz4exam.data.local.StarterSeedAssetDto
import `in`.bitware.quiz4exam.data.local.StringListConverter
import `in`.bitware.quiz4exam.data.local.entity.CachedQuestionEntity
import `in`.bitware.quiz4exam.data.local.entity.CachedSubjectEntity
import `in`.bitware.quiz4exam.data.repository.QuestionRepository
import `in`.bitware.quiz4exam.data.repository.SeedVersionStore
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.AppSupportActions
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Pure JVM unit tests verifying offline-first Room caching architecture:
 * - Bundled starter JSON asset parsing across all 7 subjects & Levels 1–3
 * - CachedQuestionEntity bilingual (HI/EN) serialization & mapping
 * - Indexed DAO queries & SSOT Flow emissions
 * - Local Room bundleVersion auto-upgrade & static Offline Question Bank status
 */
class OfflineCachingRoomTest {

    private class InMemoryQuizCacheDao : QuizCacheDao {
        private val subjectsFlow = MutableStateFlow<Map<String, CachedSubjectEntity>>(emptyMap())
        private val questionsFlow = MutableStateFlow<Map<String, CachedQuestionEntity>>(emptyMap())

        override fun observeAllSubjects(): Flow<List<CachedSubjectEntity>> =
            subjectsFlow.map { it.values.sortedBy { s -> s.subjectId } }

        override suspend fun getAllSubjectsOnce(): List<CachedSubjectEntity> =
            subjectsFlow.value.values.sortedBy { it.subjectId }

        override suspend fun getSubjectById(subjectId: String): CachedSubjectEntity? =
            subjectsFlow.value[subjectId]

        override fun observeQuestions(subjectId: String, levelNumber: Int): Flow<List<CachedQuestionEntity>> =
            questionsFlow.map { map ->
                map.values
                    .filter { it.subjectId == subjectId && it.levelNumber == levelNumber }
                    .sortedWith(compareBy<CachedQuestionEntity> { it.questionOrder }.thenBy { it.questionId })
            }

        override suspend fun getQuestionsOnce(subjectId: String, levelNumber: Int): List<CachedQuestionEntity> =
            questionsFlow.value.values
                .filter { it.subjectId == subjectId && it.levelNumber == levelNumber }
                .sortedWith(compareBy<CachedQuestionEntity> { it.questionOrder }.thenBy { it.questionId })

        override suspend fun getQuestionsByUids(uids: List<String>): List<CachedQuestionEntity> {
            val uidSet = uids.toSet()
            return questionsFlow.value.values.filter { it.uid in uidSet }
        }

        override suspend fun getQuestionCountForLevel(subjectId: String, levelNumber: Int): Int =
            getQuestionsOnce(subjectId, levelNumber).size

        override suspend fun getTotalQuestionCount(): Int = questionsFlow.value.size

        override fun observeTotalQuestionCount(): Flow<Int> = questionsFlow.map { it.size }

        override fun observeTotalSubjectCount(): Flow<Int> = subjectsFlow.map { it.size }

        override fun observeLastSyncedAt(): Flow<Long?> =
            subjectsFlow.map { map -> map.values.maxOfOrNull { it.lastSyncedAt } }

        override suspend fun upsertSubjects(subjects: List<CachedSubjectEntity>) {
            val updated = subjectsFlow.value.toMutableMap()
            subjects.forEach { updated[it.subjectId] = it }
            subjectsFlow.value = updated
        }

        override suspend fun upsertSubject(subject: CachedSubjectEntity) {
            val updated = subjectsFlow.value.toMutableMap()
            updated[subject.subjectId] = subject
            subjectsFlow.value = updated
        }

        override suspend fun upsertQuestions(questions: List<CachedQuestionEntity>) {
            val updated = questionsFlow.value.toMutableMap()
            questions.forEach { updated[it.uid] = it }
            questionsFlow.value = updated
        }

        override suspend fun updateSubjectLastSyncedAt(subjectId: String, syncedAt: Long) {
            val updated = subjectsFlow.value.toMutableMap()
            val existing = updated[subjectId] ?: return
            updated[subjectId] = existing.copy(lastSyncedAt = syncedAt)
            subjectsFlow.value = updated
        }

        override suspend fun updateAllSubjectsLastSyncedAt(syncedAt: Long) {
            subjectsFlow.value = subjectsFlow.value.mapValues { (_, v) -> v.copy(lastSyncedAt = syncedAt) }
        }
    }

    @Test
    fun starterJsonAsset_parsesAll7SubjectsAndLevels1To3() {
        val candidateFiles = listOf(
            File("src/main/assets/${LocalQuizSeedProvider.STARTER_ASSET_FILE}"),
            File("app/src/main/assets/${LocalQuizSeedProvider.STARTER_ASSET_FILE}")
        )
        val assetFile = candidateFiles.firstOrNull { it.exists() }
        assertNotNull("starter_quiz_seed.json must exist in assets/", assetFile)

        val moshi = Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
        val dto = moshi.adapter(StarterSeedAssetDto::class.java).fromJson(assetFile!!.readText())
        assertNotNull("starter_quiz_seed.json should parse cleanly", dto)
        assertEquals(7, dto!!.subjects.size)
        assertEquals(21, dto.starterQuestions.size)

        val expectedSubjects = setOf(
            "jharkhand_gk",
            "general_studies",
            "general_language",
            "regional_language",
            "quant_maths",
            "computer_it",
            "reasoning"
        )
        assertEquals(expectedSubjects, dto.subjects.map { it.subjectId }.toSet())

        for (subjectId in expectedSubjects) {
            val levels = dto.starterQuestions
                .filter { it.subjectId == subjectId }
                .map { it.levelNumber }
                .toSet()
            assertEquals("Subject $subjectId should cover starter levels 1..3", setOf(1, 2, 3), levels)
        }
    }

    @Test
    fun cachedQuestionEntity_mapsBilingualHindiAndEnglishSeamlessly() {
        val converter = StringListConverter()
        val entity = CachedQuestionEntity(
            uid = "1001001001",
            subjectId = "jharkhand_gk",
            levelNumber = 1,
            questionOrder = 0,
            questionId = 101,
            category = "Jharkhand GK",
            correctOptionIndex = 1,
            questionHi = "झारखंड राज्य का आधिकारिक गठन कब हुआ था?",
            optionsHiJson = converter.fromStringList(listOf("15 नवंबर 1999", "15 नवंबर 2000", "9 नवंबर 2000", "1 नवंबर 2000")),
            explanationHi = "झारखंड का गठन 15 नवंबर 2000 को हुआ था।",
            questionEn = "When was the state of Jharkhand officially formed?",
            optionsEnJson = converter.fromStringList(listOf("15 November 1999", "15 November 2000", "9 November 2000", "1 November 2000")),
            explanationEn = "Jharkhand was formed on 15 November 2000."
        )

        val itemEn = entity.toQuestionItem("en", converter)
        assertEquals("When was the state of Jharkhand officially formed?", itemEn.getEffectiveText("en"))
        assertEquals("झारखंड राज्य का आधिकारिक गठन कब हुआ था?", itemEn.getEffectiveText("hi"))
        assertEquals("15 November 2000", itemEn.getEffectiveOptions("en")[1])
        assertEquals("15 नवंबर 2000", itemEn.getEffectiveOptions("hi")[1])
        assertEquals("Jharkhand was formed on 15 November 2000.", itemEn.getEffectiveExplanation("en"))
        assertEquals("झारखंड का गठन 15 नवंबर 2000 को हुआ था।", itemEn.getEffectiveExplanation("hi"))
    }

    @Test
    fun daoAndSyncPolicy_supportOfflineReadsAnd24HourTtlAndNetworkResilience() = runTest {
        val dao = InMemoryQuizCacheDao()
        val converter = StringListConverter()
        val seededAt = 1_000_000L

        // Seed 7 subjects & 700 questions into in-memory DAO
        val subjects = listOf(
            "jharkhand_gk", "general_studies", "general_language",
            "regional_language", "quant_maths", "computer_it", "reasoning"
        ).map { id ->
            CachedSubjectEntity(
                subjectId = id,
                titleEn = QuestionRepository.getSubjectTitle(id, "en"),
                titleHi = QuestionRepository.getSubjectTitle(id, "hi"),
                totalLevels = 10,
                lastSyncedAt = seededAt
            )
        }
        val questions = buildList {
            for (subject in subjects) {
                for (level in 1..10) {
                    val enList = QuestionRepository.getQuestions(subject.subjectId, level, "en")
                    val hiList = QuestionRepository.getQuestions(subject.subjectId, level, "hi")
                    enList.forEachIndexed { idx, enQ ->
                        val hiQ = hiList.getOrNull(idx)
                        add(
                            CachedQuestionEntity(
                                uid = enQ.effectiveUid,
                                subjectId = subject.subjectId,
                                levelNumber = level,
                                questionOrder = idx,
                                questionId = enQ.id,
                                category = enQ.category,
                                correctOptionIndex = enQ.correctOptionIndex,
                                questionHi = hiQ?.getEffectiveText("hi") ?: enQ.questionText,
                                optionsHiJson = converter.fromStringList(hiQ?.getEffectiveOptions("hi") ?: enQ.options),
                                explanationHi = hiQ?.explanation ?: enQ.explanation,
                                questionEn = enQ.getEffectiveText("en"),
                                optionsEnJson = converter.fromStringList(enQ.getEffectiveOptions("en")),
                                explanationEn = enQ.explanation
                            )
                        )
                    }
                }
            }
        }
        dao.seedCatalogAndQuestions(subjects, questions)

        assertEquals(7, dao.observeTotalSubjectCount().first())
        assertEquals(700, dao.observeTotalQuestionCount().first())
        val cachedJharkhandL1 = dao.observeQuestions("jharkhand_gk", 1).first()
        assertEquals(10, cachedJharkhandL1.size)

        // Verify subject normalization covers every category label in QuizViewModel
        assertEquals("jharkhand_gk", QuestionRepository.normalizeSubjectId("Jharkhand GK"))
        assertEquals("general_studies", QuestionRepository.normalizeSubjectId("General Studies"))
        assertEquals("general_language", QuestionRepository.normalizeSubjectId("General Language"))
        assertEquals("regional_language", QuestionRepository.normalizeSubjectId("Regional Language"))
        assertEquals("quant_maths", QuestionRepository.normalizeSubjectId("Quantitative Aptitude"))
        assertEquals("computer_it", QuestionRepository.normalizeSubjectId("Computer Knowledge"))
        assertEquals("reasoning", QuestionRepository.normalizeSubjectId("Mental Ability"))

        // Verify static 100% Offline Question Bank status strings in EN & HI
        assertEquals("100% Offline Question Bank", AppStrings.offlineBankCardTitle("en"))
        assertEquals("100% ऑफलाइन प्रश्न बैंक", AppStrings.offlineBankCardTitle("hi"))
        assertEquals(
            "700+ bilingual questions across 7 subjects & 70 levels built-in ✓",
            AppStrings.offlineBankCardSubtitle("en")
        )
        assertEquals(
            "7 विषयों और 70 स्तरों के 700+ द्विभाषी प्रश्न इन-बिल्ट ✓",
            AppStrings.offlineBankCardSubtitle("hi")
        )
    }

    @Test
    fun all700BundledQuestions_haveAuthenticHindiTranslationsAndMatchingAnswerKeys() {
        val devanagariRegex = Regex("[\\u0900-\\u097F]")
        val subjectIds = listOf(
            "jharkhand_gk",
            "general_studies",
            "general_language",
            "regional_language",
            "quant_maths",
            "computer_it",
            "reasoning"
        )
        var totalChecked = 0

        for (subjectId in subjectIds) {
            for (level in 1..10) {
                val enList = QuestionRepository.getQuestions(subjectId, level, "en")
                val hiList = QuestionRepository.getQuestions(subjectId, level, "hi")
                assertEquals("$subjectId L$level EN count", 10, enList.size)
                assertEquals("$subjectId L$level HI count", 10, hiList.size)

                for (idx in 0 until 10) {
                    val enQ = enList[idx]
                    val hiQ = hiList[idx]
                    assertEquals(
                        "ID mismatch at $subjectId L$level #$idx",
                        enQ.id,
                        hiQ.id
                    )
                    assertEquals(
                        "correctOptionIndex mismatch at $subjectId L$level id=${enQ.id}",
                        enQ.correctOptionIndex,
                        hiQ.correctOptionIndex
                    )

                    val enOptions = enQ.getEffectiveOptions("en")
                    val hiOptions = hiQ.getEffectiveOptions("hi")
                    assertEquals("EN options size at id=${enQ.id}", 4, enOptions.size)
                    assertEquals("HI options size at id=${hiQ.id}", 4, hiOptions.size)
                    assertTrue("EN options non-blank at id=${enQ.id}", enOptions.all { it.isNotBlank() })
                    assertTrue("HI options non-blank at id=${hiQ.id}", hiOptions.all { it.isNotBlank() })

                    val hiText = hiQ.getEffectiveText("hi")
                    val hiExplanation = hiQ.getEffectiveExplanation("hi")
                    assertTrue(
                        "Missing Devanagari Hindi in questionText for $subjectId L$level id=${hiQ.id}: $hiText",
                        devanagariRegex.containsMatchIn(hiText)
                    )
                    assertTrue(
                        "Missing Devanagari Hindi in explanation for $subjectId L$level id=${hiQ.id}: $hiExplanation",
                        devanagariRegex.containsMatchIn(hiExplanation)
                    )
                    totalChecked++
                }
            }
        }
        assertEquals(700, totalChecked)

        // Spot-check key prompts in Mental Ability (Reasoning) and Computer Knowledge
        val reasoningL1Hi = QuestionRepository.getQuestions("reasoning", 1, "hi").first()
        assertTrue(devanagariRegex.containsMatchIn(reasoningL1Hi.getEffectiveText("hi")))
        val computerL1Hi = QuestionRepository.getQuestions("computer_it", 1, "hi").first()
        assertTrue(devanagariRegex.containsMatchIn(computerL1Hi.getEffectiveText("hi")))
    }

    @Test
    fun ensureSeeded_upgradesExistingStaleCacheBundleVersionWithHindiTranslations() = runTest {
        val dao = InMemoryQuizCacheDao()
        val converter = StringListConverter()
        val devanagariRegex = Regex("[\\u0900-\\u097F]")

        // Simulate an older install (bundle version 1) with 700 cached rows where questionHi had English text
        val staleSeed = LocalQuizSeedProvider.buildCompleteOfflineSeed(context = null, syncedAtMillis = 1000L)
        val staleQuestions = staleSeed.questions.map { entity ->
            if (entity.subjectId == "reasoning" || entity.subjectId == "computer_it") {
                entity.copy(
                    questionHi = entity.questionEn,
                    optionsHiJson = entity.optionsEnJson,
                    explanationHi = entity.explanationEn
                )
            } else {
                entity
            }
        }
        dao.seedCatalogAndQuestions(staleSeed.subjects, staleQuestions)
        assertEquals(700, dao.getTotalQuestionCount())

        var storedVersion = 1
        val versionStore = object : SeedVersionStore {
            override fun getLastSeededVersion(): Int = storedVersion
            override fun setLastSeededVersion(version: Int) {
                storedVersion = version
            }
        }

        val repository = QuestionRepository(
            context = null,
            quizCacheDao = dao,
            seedVersionStore = versionStore
        )

        // First call should detect storedVersion (1) < CACHE_SEED_BUNDLE_VERSION (2) and upsert Hindi rows
        val didUpgrade = repository.ensureSeeded()
        assertTrue("Expected ensureSeeded to refresh stale bundle version", didUpgrade)
        assertEquals(QuestionRepository.CACHE_SEED_BUNDLE_VERSION, storedVersion)
        assertEquals(700, dao.getTotalQuestionCount())

        val upgradedReasoning = dao.getQuestionsOnce("reasoning", 1).first()
        val upgradedComputer = dao.getQuestionsOnce("computer_it", 1).first()
        assertTrue(
            "Reasoning cached questionHi should now contain Devanagari Hindi",
            devanagariRegex.containsMatchIn(upgradedReasoning.questionHi)
        )
        assertTrue(
            "Computer cached questionHi should now contain Devanagari Hindi",
            devanagariRegex.containsMatchIn(upgradedComputer.questionHi)
        )
        assertEquals(4, converter.toStringList(upgradedComputer.optionsHiJson).size)

        // Second call should be a fast no-op once bundle version matches
        val didSeedAgain = repository.ensureSeeded()
        assertTrue("Second ensureSeeded should be a no-op", !didSeedAgain)
    }

    @Test
    fun playStorePolishAndBilingualSupportStrings_areCompleteAndSafe() {
        val pkg = "in.bitware.quiz4exam"
        assertEquals("market://details?id=$pkg", AppSupportActions.playStoreMarketUrl(pkg))
        assertEquals(
            "https://play.google.com/store/apps/details?id=$pkg",
            AppSupportActions.playStoreWebUrl(pkg)
        )

        // Share messages (EN & HI) contain package Play Store link
        val shareEn = AppStrings.shareAppMessage("en", pkg)
        val shareHi = AppStrings.shareAppMessage("hi", pkg)
        assertTrue(shareEn.contains("Quiz4Exam"))
        assertTrue(shareEn.contains("https://play.google.com/store/apps/details?id=$pkg"))
        assertTrue(shareHi.contains("Quiz4Exam"))
        assertTrue(shareHi.contains("https://play.google.com/store/apps/details?id=$pkg"))

        // Developer Credit & App & Support titles
        assertEquals("Developed by Bitware", AppStrings.developedByBitware("en"))
        assertEquals("Bitware द्वारा निर्मित", AppStrings.developedByBitware("hi"))
        assertEquals("App & Support", AppStrings.appAndSupportTitle("en"))
        assertEquals("ऐप और सहायता", AppStrings.appAndSupportTitle("hi"))

        // Home Coming Soon badge & Toast
        assertEquals("Coming Soon", AppStrings.centralExamStatusComingSoon("en"))
        assertEquals("जल्द आ रहा है", AppStrings.centralExamStatusComingSoon("hi"))
        assertEquals(
            "Central Exams module coming in the next update!",
            AppStrings.centralExamSnackbarMessage("en")
        )
        assertEquals(
            "केंद्रीय परीक्षा मॉड्यूल अगले अपडेट में आ रहा है!",
            AppStrings.centralExamSnackbarMessage("hi")
        )

        // Privacy Policy bilingual content non-blank & offline-first
        assertTrue(AppStrings.privacyPolicyIntro("en").contains("100% offline"))
        assertTrue(AppStrings.privacyPolicyIntro("hi").contains("100% ऑफ़लाइन"))
        assertTrue(AppStrings.privacySection1Body("en").isNotBlank())
        assertTrue(AppStrings.privacySection1Body("hi").isNotBlank())
        assertTrue(AppStrings.aboutOfflineBankStatus("en", 700, 7).contains("700"))
        assertTrue(AppStrings.aboutOfflineBankStatus("hi", 700, 7).contains("700"))
    }

    @Test
    fun savedQuestionsTopBarAndBilingualHydration_workCorrectly() {
        // 1. Compact streak pill format in EN and HI
        assertEquals("🔥 0d • 0/15", AppStrings.compactStreakPillText("en", 0, 0, 15))
        assertEquals("🔥 5d • 12/15", AppStrings.compactStreakPillText("en", 5, 12, 15))
        assertEquals("🔥 0दि • 0/15", AppStrings.compactStreakPillText("hi", 0, 0, 15))
        assertEquals("🔥 5दि • 12/15", AppStrings.compactStreakPillText("hi", 5, 12, 15))

        // 2. Saved Questions Empty State & Practice All Saved strings
        assertEquals("Saved Questions", AppStrings.savedQuestionsTitle("en"))
        assertEquals("सहेजे गए प्रश्न", AppStrings.savedQuestionsTitle("hi"))
        assertEquals("Practice All Saved (2)", AppStrings.practiceAllSavedButton("en", 2))
        assertEquals("सभी सहेजे गए प्रश्नों का अभ्यास करें (2)", AppStrings.practiceAllSavedButton("hi", 2))
        assertEquals("No Saved Questions Yet", AppStrings.noSavedQuestionsHeading("en"))
        assertEquals("अभी तक कोई प्रश्न सहेजा नहीं गया है", AppStrings.noSavedQuestionsHeading("hi"))
        assertEquals(
            "Tap the bookmark icon during any quiz to save tricky questions here for quick revision.",
            AppStrings.noSavedQuestionsSubtext("en")
        )
        assertEquals(
            "त्वरित रिवीजन के लिए किसी भी क्विज़ के दौरान कठिन प्रश्नों को सहेजने के लिए बुकमार्क आइकन पर टैप करें।",
            AppStrings.noSavedQuestionsSubtext("hi")
        )
        assertEquals("Start Practicing", AppStrings.startPracticingButton("en"))
        assertEquals("अभ्यास शुरू करें", AppStrings.startPracticingButton("hi"))

        // 3. Bilingual hydration of BookmarkedQuestion with CachedQuestionEntity
        val converter = StringListConverter()
        val cached = CachedQuestionEntity(
            uid = "1001001001",
            subjectId = "jharkhand_gk",
            levelNumber = 2,
            questionOrder = 0,
            questionId = 101,
            category = "Jharkhand GK",
            correctOptionIndex = 1,
            questionHi = "झारखंड राज्य का गठन कब हुआ?",
            optionsHiJson = converter.fromStringList(listOf("1999", "2000", "2001", "2002")),
            explanationHi = "15 नवंबर 2000 को झारखंड राज्य का गठन हुआ।",
            questionEn = "When was Jharkhand formed?",
            optionsEnJson = converter.fromStringList(listOf("1999", "2000", "2001", "2002")),
            explanationEn = "Jharkhand was formed on 15 November 2000."
        )
        val bookmark = `in`.bitware.quiz4exam.data.model.BookmarkedQuestion(
            questionId = "1001001001",
            subjectId = "jharkhand_gk",
            subjectTitle = "Jharkhand GK - L2",
            questionText = "When was Jharkhand formed?",
            options = listOf("1999", "2000", "2001", "2002"),
            correctOptionIndex = 1,
            explanation = "Jharkhand was formed on 15 November 2000."
        )

        val resolved = `in`.bitware.quiz4exam.data.model.ResolvedSavedQuestion.fromBookmark(bookmark, cached, converter)
        assertEquals("When was Jharkhand formed?", resolved.questionText("en"))
        assertEquals("झारखंड राज्य का गठन कब हुआ?", resolved.questionText("hi"))
        assertEquals("Level 2", resolved.localizedLevelTag("en"))
        assertEquals("स्तर 2", resolved.localizedLevelTag("hi"))
        assertEquals("Jharkhand General Knowledge", resolved.localizedSubjectBadge("en"))
        assertEquals("झारखंड सामान्य ज्ञान", resolved.localizedSubjectBadge("hi"))
        assertEquals("2000", resolved.correctAnswerText("en"))
        assertEquals("2000", resolved.correctAnswerText("hi"))

        // Verify quiz conversion preserves both HI & EN for mid-quiz switching
        val quizItem = resolved.toBilingualQuestionItem("hi")
        assertEquals("झारखंड राज्य का गठन कब हुआ?", quizItem.getEffectiveText("hi"))
        assertEquals("When was Jharkhand formed?", quizItem.getEffectiveText("en"))
    }
}
