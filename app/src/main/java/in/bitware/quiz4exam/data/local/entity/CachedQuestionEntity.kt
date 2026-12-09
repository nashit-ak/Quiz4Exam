package `in`.bitware.quiz4exam.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import `in`.bitware.quiz4exam.data.local.StringListConverter
import `in`.bitware.quiz4exam.data.model.LocalizedContent
import `in`.bitware.quiz4exam.data.model.QuestionItem

/**
 * Room entity caching bilingual (Hindi + English) quiz questions permanently on device.
 * Indexed on [subjectId] and composite ([subjectId], [levelNumber]) for sub-50ms lookups.
 */
@Entity(
    tableName = "cached_questions",
    indices = [
        Index(value = ["subjectId"]),
        Index(value = ["subjectId", "levelNumber"])
    ]
)
data class CachedQuestionEntity(
    @PrimaryKey
    val uid: String,
    val subjectId: String,
    val levelNumber: Int,
    val questionOrder: Int = 0,
    val questionId: Int = 0,
    val category: String = "",
    val correctOptionIndex: Int,
    val questionHi: String,
    val optionsHiJson: String,
    val explanationHi: String,
    val questionEn: String,
    val optionsEnJson: String,
    val explanationEn: String
) {
    /**
     * Converts this cached entity into a complete bilingual [QuestionItem] ready for
     * instant HI/EN language toggling with zero additional database reads.
     */
    fun toQuestionItem(
        preferredLanguage: String = "en",
        converter: StringListConverter = StringListConverter()
    ): QuestionItem {
        val optionsHi = converter.toStringList(optionsHiJson)
        val optionsEn = converter.toStringList(optionsEnJson)

        val effectiveHiText = questionHi.ifBlank { questionEn }
        val effectiveHiOptions = optionsHi.ifEmpty { optionsEn }
        val effectiveHiExplanation = explanationHi.ifBlank { explanationEn }

        val effectiveEnText = questionEn.ifBlank { questionHi }
        val effectiveEnOptions = optionsEn.ifEmpty { optionsHi }
        val effectiveEnExplanation = explanationEn.ifBlank { explanationHi }

        val isHi = preferredLanguage.equals("hi", ignoreCase = true)

        return QuestionItem(
            id = questionId,
            questionText = if (isHi) effectiveHiText else effectiveEnText,
            options = if (isHi) effectiveHiOptions else effectiveEnOptions,
            correctOptionIndex = correctOptionIndex,
            category = category.ifBlank { subjectId },
            explanation = if (isHi) effectiveHiExplanation else effectiveEnExplanation,
            uid = uid,
            hi = LocalizedContent(
                text = effectiveHiText,
                options = effectiveHiOptions,
                explanation = effectiveHiExplanation
            ),
            en = LocalizedContent(
                text = effectiveEnText,
                options = effectiveEnOptions,
                explanation = effectiveEnExplanation
            )
        )
    }
}
