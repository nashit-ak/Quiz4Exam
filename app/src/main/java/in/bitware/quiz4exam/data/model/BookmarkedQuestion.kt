package `in`.bitware.quiz4exam.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import `in`.bitware.quiz4exam.data.local.StringListConverter
import `in`.bitware.quiz4exam.data.local.entity.CachedQuestionEntity
import `in`.bitware.quiz4exam.data.repository.QuestionRepository

/**
 * Data Model for a bookmarked question.
 * Persisted in local Room database for revision.
 */
@Entity(tableName = "bookmarked_questions")
data class BookmarkedQuestion(
    @PrimaryKey
    val questionId: String,       // Matches question UID
    val subjectId: String,
    val subjectTitle: String,
    val questionText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String?,
    val bookmarkedAt: Long = System.currentTimeMillis()
)

/**
 * Bilingual resolved presentation & quiz model for a saved (bookmarked) question.
 * Combines [BookmarkedQuestion] with Room's bilingual [CachedQuestionEntity] so switching
 * between Hindi and English instantly updates every card and revision quiz session.
 */
data class ResolvedSavedQuestion(
    val questionId: String,
    val subjectId: String,
    val levelNumber: Int,
    val questionTextHi: String,
    val optionsHi: List<String>,
    val explanationHi: String,
    val questionTextEn: String,
    val optionsEn: List<String>,
    val explanationEn: String,
    val correctOptionIndex: Int,
    val bookmarkedAt: Long
) {
    fun questionText(language: String): String =
        if (language == "hi") questionTextHi.ifBlank { questionTextEn }
        else questionTextEn.ifBlank { questionTextHi }

    fun options(language: String): List<String> =
        if (language == "hi") optionsHi.ifEmpty { optionsEn }
        else optionsEn.ifEmpty { optionsHi }

    fun explanation(language: String): String =
        if (language == "hi") explanationHi.ifBlank { explanationEn }
        else explanationEn.ifBlank { explanationHi }

    fun correctAnswerText(language: String): String =
        options(language).getOrElse(correctOptionIndex) { "" }

    fun localizedSubjectBadge(language: String): String =
        QuestionRepository.getSubjectTitle(subjectId, language)

    fun localizedLevelTag(language: String): String {
        val safeLevel = if (levelNumber > 0) levelNumber else 1
        return if (language == "hi") "स्तर $safeLevel" else "Level $safeLevel"
    }

    fun toBilingualQuestionItem(preferredLanguage: String): QuestionItem {
        val textHi = questionTextHi.ifBlank { questionTextEn }
        val optsHi = optionsHi.ifEmpty { optionsEn }
        val expHi = explanationHi.ifBlank { explanationEn }
        val textEn = questionTextEn.ifBlank { questionTextHi }
        val optsEn = optionsEn.ifEmpty { optionsHi }
        val expEn = explanationEn.ifBlank { explanationHi }
        val isHi = preferredLanguage == "hi"

        return QuestionItem(
            id = questionId.hashCode(),
            questionText = if (isHi) textHi else textEn,
            options = if (isHi) optsHi else optsEn,
            correctOptionIndex = correctOptionIndex,
            category = QuestionRepository.getSubjectDisplayName(subjectId),
            explanation = if (isHi) expHi else expEn,
            uid = questionId,
            hi = LocalizedContent(text = textHi, options = optsHi, explanation = expHi),
            en = LocalizedContent(text = textEn, options = optsEn, explanation = expEn)
        )
    }

    companion object {
        private val LEVEL_REGEX = Regex("""L(\d+)|Level\s+(\d+)""", RegexOption.IGNORE_CASE)

        fun fromBookmark(
            bookmark: BookmarkedQuestion,
            cachedEntity: CachedQuestionEntity?,
            converter: StringListConverter = StringListConverter()
        ): ResolvedSavedQuestion {
            val normalizedSubjectId = cachedEntity?.subjectId
                ?: QuestionRepository.normalizeSubjectId(bookmark.subjectId)

            val parsedLevel = cachedEntity?.levelNumber
                ?: LEVEL_REGEX.find(bookmark.subjectTitle)?.let { match ->
                    (match.groupValues[1].ifBlank { match.groupValues[2] }).toIntOrNull()
                }
                ?: 1

            return if (cachedEntity != null) {
                ResolvedSavedQuestion(
                    questionId = bookmark.questionId,
                    subjectId = normalizedSubjectId,
                    levelNumber = parsedLevel,
                    questionTextHi = cachedEntity.questionHi,
                    optionsHi = converter.toStringList(cachedEntity.optionsHiJson),
                    explanationHi = cachedEntity.explanationHi,
                    questionTextEn = cachedEntity.questionEn,
                    optionsEn = converter.toStringList(cachedEntity.optionsEnJson),
                    explanationEn = cachedEntity.explanationEn,
                    correctOptionIndex = cachedEntity.correctOptionIndex,
                    bookmarkedAt = bookmark.bookmarkedAt
                )
            } else {
                val fallbackExp = bookmark.explanation.orEmpty()
                ResolvedSavedQuestion(
                    questionId = bookmark.questionId,
                    subjectId = normalizedSubjectId,
                    levelNumber = parsedLevel,
                    questionTextHi = bookmark.questionText,
                    optionsHi = bookmark.options,
                    explanationHi = fallbackExp,
                    questionTextEn = bookmark.questionText,
                    optionsEn = bookmark.options,
                    explanationEn = fallbackExp,
                    correctOptionIndex = bookmark.correctOptionIndex,
                    bookmarkedAt = bookmark.bookmarkedAt
                )
            }
        }
    }
}
