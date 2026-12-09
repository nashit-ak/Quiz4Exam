package `in`.bitware.quiz4exam.data.model

/**
 * Standardized outcome emitted when completing or submitting a quiz in UniversalQuizScreen.
 */
data class QuizResult(
    val subjectId: String,
    val subjectTitle: String,
    val levelNumber: Int,
    val score: Int,
    val totalQuestions: Int,
    val isPassed: Boolean,
    val pointsEarned: Int,
    val userAnswers: Map<Int, Int> = emptyMap(),
    val timeTakenSeconds: Int = 0
)
