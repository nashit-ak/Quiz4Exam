package com.example.ui.screens.review

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.data.model.QuestionItem

/**
 * DetailedReviewScreen forwarder in ui/screens/review package.
 */
@Composable
fun DetailedReviewScreen(
    currentLanguage: String,
    levelNumber: Int,
    questions: List<QuestionItem>,
    userAnswers: Map<Int, Int>,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    categoryName: String? = null,
    subjectId: String = "reasoning",
    onBackToResult: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    com.example.ui.screens.DetailedReviewScreen(
        currentLanguage = currentLanguage,
        levelNumber = levelNumber,
        questions = questions,
        userAnswers = userAnswers,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        categoryName = categoryName,
        subjectId = subjectId,
        onBackToResult = onBackToResult,
        onOpenSettings = onOpenSettings,
        modifier = modifier
    )
}
