package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SurfacePureWhite

/**
 * Standardized configuration payload for launching a quiz session across all modules.
 * Strictly implements the Universal Quiz Architecture.
 */
data class QuizConfig(
    val subjectId: String,
    val subjectTitle: String,
    val levelNumber: Int,
    val primaryColor: Color = NavyPrimary,
    val containerColor: Color = SurfacePureWhite,
    val timerDurationMinutes: Int = 10,
    val questions: List<QuestionItem>,
    val timerDurationSeconds: Int = timerDurationMinutes * 60,
    val subjectName: String = subjectTitle,
    val flowId: String = subjectId
)
