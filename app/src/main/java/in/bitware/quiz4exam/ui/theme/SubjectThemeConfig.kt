package `in`.bitware.quiz4exam.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Translate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import `in`.bitware.quiz4exam.R

/**
 * Standardized configuration model for Subject themes, dark high-contrast colors,
 * light tinted background containers, and distinct iconic representations across Quiz4Exam.
 */
data class SubjectTheme(
    val subjectId: String,
    val primaryColor: Color,      // Dark high-contrast color for text & icons (WCAG AAA compliant)
    val containerColor: Color,    // Light tinted background for card/icon pill
    val iconRes: Int? = null,
    val iconVector: ImageVector? = null,
    val iconDescription: String = ""
)

object SubjectThemeConfig {
    /** 1. Jharkhand General Knowledge (Jharkhand GK): Deep Royal Navy */
    val JharkhandGk = SubjectTheme(
        subjectId = "jharkhand_gk",
        primaryColor = Color(0xFF1565C0),     // Deep Royal Navy
        containerColor = Color(0xFFE3F2FD),   // Very subtle tint
        iconVector = Icons.Default.Explore,
        iconDescription = "State Map / Historical Monument emblem"
    )

    /** 2. General Studies (GS): Deep Burnt Amber / Rust Dark */
    val GeneralStudies = SubjectTheme(
        subjectId = "general_studies",
        primaryColor = Color(0xFFC65102),     // Deep Burnt Amber / Rust Dark
        containerColor = Color(0xFFFFF3E0),
        iconVector = Icons.Default.AutoStories,
        iconDescription = "Open Book with Globe / Pillars of Knowledge emblem"
    )

    /** 3. General Hindi & English (Language Paper): Deep Forest Emerald Green */
    val GeneralLanguage = SubjectTheme(
        subjectId = "general_language",
        primaryColor = Color(0xFF1E7E34),     // Deep Forest Emerald Green
        containerColor = Color(0xFFE8F5E9),
        iconVector = Icons.Default.Translate,
        iconDescription = "Bilingual Alphabet Character 'अ / A' dual badge"
    )

    /** 4. Regional / Tribal Language (Paper 2): Rich Deep Magenta / Maroon */
    val RegionalLanguage = SubjectTheme(
        subjectId = "regional_language",
        primaryColor = Color(0xFF880E4F),     // Rich Deep Magenta / Maroon
        containerColor = Color(0xFFFCE4EC),
        iconRes = R.drawable.ic_mandar_drum,
        iconDescription = "Traditional Mandar Drum / Tribal motif"
    )

    /** 5. Quantitative Aptitude & Mathematics: Deep Dark Teal */
    val QuantitativeAptitude = SubjectTheme(
        subjectId = "quant_maths",
        primaryColor = Color(0xFF00695C),     // Deep Dark Teal
        containerColor = Color(0xFFE0F2F1),
        iconVector = Icons.Default.Calculate,
        iconDescription = "Calculator / Mathematical Symbols (∑, √, %, +)"
    )

    /** 6. Mental Ability & Reasoning: Vibrant Deep Violet / Purple */
    val MentalAbility = SubjectTheme(
        subjectId = "reasoning",
        primaryColor = Color(0xFF512DA8),     // Vibrant Deep Violet / Purple
        containerColor = Color(0xFFEDE7F6),
        iconVector = Icons.Default.Psychology,
        iconDescription = "Brain gears / Connected puzzle nodes"
    )

    /** 7. Computer Knowledge & Information Tech: Deep Steel Slate / Cyber Indigo */
    val ComputerKnowledge = SubjectTheme(
        subjectId = "computer_it",
        primaryColor = Color(0xFF1A237E),     // Deep Steel Slate / Cyber Indigo
        containerColor = Color(0xFFE8EAF6),
        iconVector = Icons.Default.Computer,
        iconDescription = "Desktop Monitor with CPU / Terminal Code chip"
    )

    val allThemes: List<SubjectTheme> = listOf(
        JharkhandGk,
        GeneralStudies,
        GeneralLanguage,
        RegionalLanguage,
        QuantitativeAptitude,
        MentalAbility,
        ComputerKnowledge
    )

    fun getTheme(subjectId: String): SubjectTheme {
        return allThemes.firstOrNull { it.subjectId.equals(subjectId, ignoreCase = true) } ?: JharkhandGk
    }

    fun getThemeForSubject(subjectId: String): SubjectTheme {
        return getTheme(subjectId)
    }
}
