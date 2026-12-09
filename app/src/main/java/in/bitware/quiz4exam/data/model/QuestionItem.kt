package `in`.bitware.quiz4exam.data.model

/**
 * Typealias for full backwards compatibility across level repositories and components.
 */
typealias Question = QuestionItem

/**
 * Generates a persistent, deterministic 10-digit numeric UID for a question if not explicitly provided.
 * Guaranteed format: 10-digit numeric string (1000000000..9999999999).
 */
fun generateDeterministic10DigitUid(id: Int, category: String, text: String): String {
    var hash = 1125899906842597L
    val cleanKey = "$category:$id:${text.trim().take(40)}"
    for (ch in cleanKey) {
        hash = 31L * hash + ch.code.toLong()
    }
    val positive = hash and 0x7FFFFFFFFFFFFFFFL
    val tenDigitNum = 1_000_000_000L + (positive % 9_000_000_000L)
    return tenDigitNum.toString()
}

/**
 * Structured content for a localized question variant (text, options list, optional explanation).
 */
data class LocalizedContent(
    val text: String,
    val options: List<String>,
    val explanation: String? = null
)

/**
 * Clean data model for a single multiple-choice question item.
 * Supports dual-language (Hindi & English) content with seamless fallback.
 */
data class QuestionItem(
    val id: Int = 0,
    val questionText: String = "",
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int, // 0 for A, 1 for B, 2 for C, 3 for D
    val category: String = "Brain-Matrix",
    val explanation: String = "",
    val uid: String = "",
    val hi: LocalizedContent? = null,
    val en: LocalizedContent? = null
) {
    /**
     * Always returns a valid numeric UID.
     * If [uid] is a numeric string (e.g. 573062860 or 10 digits), returns it; otherwise generates a persistent deterministic 10-digit UID.
     */
    val effectiveUid: String
        get() = if (uid.isNotBlank() && uid.all { it.isDigit() }) {
            uid
        } else {
            val baseText = questionText.ifBlank { en?.text ?: hi?.text ?: id.toString() }
            generateDeterministic10DigitUid(id, category, baseText)
        }

    /**
     * Resolves the question text based on the requested language ("en" or "hi").
     * Seamlessly falls back to alternate language or base questionText.
     */
    fun getEffectiveText(lang: String): String {
        val isHindi = lang.equals("hi", ignoreCase = true)
        return if (isHindi) {
            hi?.text ?: questionText.ifBlank { en?.text ?: "" }
        } else {
            en?.text ?: questionText.ifBlank { hi?.text ?: "" }
        }
    }

    /**
     * Resolves the options list based on the requested language ("en" or "hi").
     * Seamlessly falls back to alternate language or base options.
     */
    fun getEffectiveOptions(lang: String): List<String> {
        val isHindi = lang.equals("hi", ignoreCase = true)
        return if (isHindi) {
            hi?.options?.takeIf { it.isNotEmpty() } ?: options.ifEmpty { en?.options ?: emptyList() }
        } else {
            en?.options?.takeIf { it.isNotEmpty() } ?: options.ifEmpty { hi?.options ?: emptyList() }
        }
    }

    val optionA: String get() = getEffectiveOptions("en").getOrElse(0) { "" }
    val optionB: String get() = getEffectiveOptions("en").getOrElse(1) { "" }
    val optionC: String get() = getEffectiveOptions("en").getOrElse(2) { "" }
    val optionD: String get() = getEffectiveOptions("en").getOrElse(3) { "" }

    fun getOptionLetter(index: Int): String {
        return when (index) {
            0 -> "A"
            1 -> "B"
            2 -> "C"
            3 -> "D"
            else -> ""
        }
    }

    fun getFormattedOption(index: Int?, lang: String = "en"): String {
        val opts = getEffectiveOptions(lang)
        if (index == null || index !in opts.indices) return ""
        val letter = getOptionLetter(index)
        return "$letter. ${opts[index]}"
    }

    fun getEffectiveExplanation(lang: String = "en"): String {
        val isHindi = lang.equals("hi", ignoreCase = true)
        val rawExplanation = if (isHindi) {
            hi?.explanation ?: explanation.ifBlank { en?.explanation ?: "" }
        } else {
            en?.explanation ?: explanation.ifBlank { hi?.explanation ?: "" }
        }
        return rawExplanation.ifBlank {
            if (isHindi) "कोई व्याख्या उपलब्ध नहीं है।" else "No detailed explanation provided."
        }
    }
}
