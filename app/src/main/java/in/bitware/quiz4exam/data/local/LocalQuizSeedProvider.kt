package `in`.bitware.quiz4exam.data.local

import android.content.Context
import `in`.bitware.quiz4exam.data.levels.ComputerLevelsRepository
import `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository
import `in`.bitware.quiz4exam.data.levels.GeneralStudiesLevelsRepository
import `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository
import `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository
import `in`.bitware.quiz4exam.data.levels.ReasoningLevelsRepository
import `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository
import `in`.bitware.quiz4exam.data.local.entity.CachedQuestionEntity
import `in`.bitware.quiz4exam.data.local.entity.CachedSubjectEntity
import `in`.bitware.quiz4exam.data.model.QuestionItem
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

@JsonClass(generateAdapter = true)
data class StarterSeedAssetDto(
    val version: Int = 1,
    val description: String = "",
    val subjects: List<StarterSubjectDto> = emptyList(),
    val starterQuestions: List<StarterQuestionDto> = emptyList()
)

@JsonClass(generateAdapter = true)
data class StarterSubjectDto(
    val subjectId: String,
    val titleEn: String,
    val titleHi: String,
    val totalLevels: Int = 10
)

@JsonClass(generateAdapter = true)
data class StarterQuestionDto(
    val uid: String,
    val subjectId: String,
    val levelNumber: Int,
    val questionOrder: Int = 0,
    val questionId: Int = 0,
    val category: String = "",
    val correctOptionIndex: Int,
    val questionEn: String,
    val optionsEn: List<String>,
    val explanationEn: String = "",
    val questionHi: String,
    val optionsHi: List<String>,
    val explanationHi: String = ""
)

data class OfflineSeedPayload(
    val subjects: List<CachedSubjectEntity>,
    val questions: List<CachedQuestionEntity>,
    val starterAssetLoaded: Boolean,
    val starterQuestionCount: Int
)

/**
 * Provides 100% offline initial seed data for Room DB on fresh installs:
 * 1. Parses bundled `assets/starter_quiz_seed.json` (Levels 1–3 starter coverage across all 7 subjects).
 * 2. Hydrates all 10 levels across all 7 subjects from the local bilingual repositories into
 *    indexed [CachedQuestionEntity] rows so every level works immediately with zero network wait.
 */
object LocalQuizSeedProvider {

    const val STARTER_ASSET_FILE = "starter_quiz_seed.json"

    private val listConverter = StringListConverter()
    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    /**
     * Loads only the bundled JSON starter asset (`starter_quiz_seed.json`).
     * Used as the primary asset seed check and as a zero-network fallback.
     */
    fun loadStarterAsset(context: Context?): StarterSeedAssetDto? {
        if (context == null) return null
        return try {
            val jsonText = context.assets.open(STARTER_ASSET_FILE).bufferedReader().use { it.readText() }
            val adapter = moshi.adapter(StarterSeedAssetDto::class.java)
            adapter.fromJson(jsonText)
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Builds the complete offline seed payload (7 subjects + all 10 levels across all 7 subjects)
     * combining bundled JSON starter assets with the complete local bilingual datasets.
     */
    fun buildCompleteOfflineSeed(
        context: Context?,
        syncedAtMillis: Long = System.currentTimeMillis()
    ): OfflineSeedPayload {
        val assetDto = loadStarterAsset(context)

        val subjects: List<CachedSubjectEntity> = if (assetDto != null && assetDto.subjects.isNotEmpty()) {
            assetDto.subjects.map { dto ->
                CachedSubjectEntity(
                    subjectId = dto.subjectId,
                    titleEn = dto.titleEn,
                    titleHi = dto.titleHi,
                    totalLevels = dto.totalLevels,
                    lastSyncedAt = syncedAtMillis
                )
            }
        } else {
            defaultSubjects(syncedAtMillis)
        }

        // Key by (subjectId, levelNumber, questionOrder) to guarantee zero duplicate rows
        val mergedBySlot = LinkedHashMap<Triple<String, Int, Int>, CachedQuestionEntity>()

        // 1. Seed full 10 levels across all 7 subjects with paired Hindi + English variants
        for (subject in subjects) {
            for (level in 1..subject.totalLevels) {
                val enList = fetchBundledQuestions(subject.subjectId, level, "en")
                val hiList = fetchBundledQuestions(subject.subjectId, level, "hi")
                val maxCount = maxOf(enList.size, hiList.size)
                for (index in 0 until maxCount) {
                    val enQ = enList.getOrNull(index)
                    val hiQ = hiList.getOrNull(index)
                    val primary = enQ ?: hiQ ?: continue

                    val enText = enQ?.getEffectiveText("en")?.ifBlank { primary.questionText } ?: primary.questionText
                    val enOptions = enQ?.getEffectiveOptions("en")?.takeIf { it.isNotEmpty() } ?: primary.options
                    val enExp = enQ?.explanation?.ifBlank { enQ.en?.explanation ?: "" } ?: primary.explanation

                    val hiText = hiQ?.getEffectiveText("hi")?.ifBlank { enText } ?: enText
                    val hiOptions = hiQ?.getEffectiveOptions("hi")?.takeIf { it.isNotEmpty() } ?: enOptions
                    val hiExp = hiQ?.explanation?.ifBlank { hiQ.hi?.explanation ?: "" } ?: enExp

                    val entity = CachedQuestionEntity(
                        uid = primary.effectiveUid,
                        subjectId = subject.subjectId,
                        levelNumber = level,
                        questionOrder = index,
                        questionId = primary.id,
                        category = primary.category.ifBlank { subject.titleEn },
                        correctOptionIndex = primary.correctOptionIndex,
                        questionHi = hiText,
                        optionsHiJson = listConverter.fromStringList(hiOptions),
                        explanationHi = hiExp,
                        questionEn = enText,
                        optionsEnJson = listConverter.fromStringList(enOptions),
                        explanationEn = enExp
                    )
                    mergedBySlot[Triple(subject.subjectId, level, index)] = entity
                }
            }
        }

        // 2. Ensure any starter JSON questions that fill empty slots are included
        val starterCount = assetDto?.starterQuestions?.size ?: 0
        assetDto?.starterQuestions?.forEach { starter ->
            val slot = Triple(starter.subjectId, starter.levelNumber, starter.questionOrder)
            if (!mergedBySlot.containsKey(slot)) {
                mergedBySlot[slot] = CachedQuestionEntity(
                    uid = starter.uid,
                    subjectId = starter.subjectId,
                    levelNumber = starter.levelNumber,
                    questionOrder = starter.questionOrder,
                    questionId = starter.questionId,
                    category = starter.category,
                    correctOptionIndex = starter.correctOptionIndex,
                    questionHi = starter.questionHi,
                    optionsHiJson = listConverter.fromStringList(starter.optionsHi),
                    explanationHi = starter.explanationHi,
                    questionEn = starter.questionEn,
                    optionsEnJson = listConverter.fromStringList(starter.optionsEn),
                    explanationEn = starter.explanationEn
                )
            }
        }

        return OfflineSeedPayload(
            subjects = subjects,
            questions = mergedBySlot.values.toList(),
            starterAssetLoaded = assetDto != null,
            starterQuestionCount = starterCount
        )
    }

    private fun fetchBundledQuestions(
        subjectId: String,
        levelNumber: Int,
        language: String
    ): List<QuestionItem> {
        return when (subjectId) {
            "jharkhand_gk" -> JharkhandGkLevelsRepository.getQuestionsForLevel(levelNumber, language)
            "general_studies" -> GeneralStudiesLevelsRepository.getQuestionsForLevel(levelNumber, language)
            "general_language" -> GeneralLanguageLevelsRepository.getQuestionsForLevel(levelNumber, language)
            "regional_language" -> RegionalLanguageLevelsRepository.getQuestionsForLevel(levelNumber, language)
            "quant_maths" -> QuantMathLevelsRepository.getQuestionsForLevel(levelNumber, language)
            "computer_it" -> ComputerLevelsRepository.getQuestionsForLevel(levelNumber, language)
            else -> ReasoningLevelsRepository.getQuestionsForLevel(levelNumber, language)
        }
    }

    private fun defaultSubjects(syncedAtMillis: Long): List<CachedSubjectEntity> = listOf(
        CachedSubjectEntity("jharkhand_gk", "Jharkhand General Knowledge", "झारखंड सामान्य ज्ञान", 10, syncedAtMillis),
        CachedSubjectEntity("general_studies", "General Studies", "सामान्य अध्ययन", 10, syncedAtMillis),
        CachedSubjectEntity("general_language", "General Hindi & English", "सामान्य हिंदी व अंग्रेजी", 10, syncedAtMillis),
        CachedSubjectEntity("regional_language", "Regional / Tribal Language", "क्षेत्रीय व जनजातीय भाषा", 10, syncedAtMillis),
        CachedSubjectEntity("quant_maths", "Quantitative Aptitude & Mathematics", "संख्यात्मक अभियोग्यता व गणित", 10, syncedAtMillis),
        CachedSubjectEntity("computer_it", "Computer Knowledge & IT", "कंप्यूटर ज्ञान व सूचना प्रौद्योगिकी", 10, syncedAtMillis),
        CachedSubjectEntity("reasoning", "Brain-Matrix", "ब्रेन-मैट्रिक्स", 10, syncedAtMillis)
    )
}
