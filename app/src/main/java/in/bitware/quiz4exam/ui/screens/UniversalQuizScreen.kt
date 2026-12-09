package `in`.bitware.quiz4exam.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import `in`.bitware.quiz4exam.data.model.QuizConfig
import `in`.bitware.quiz4exam.data.model.QuizResult
import `in`.bitware.quiz4exam.ui.viewmodel.QuizViewModel

typealias UniversalQuizViewModel = `in`.bitware.quiz4exam.ui.screens.quiz.UniversalQuizViewModel

/**
 * UniversalQuizScreen forwarder in ui/screens for full backward compatibility across the navigation graph.
 */
@Composable
fun UniversalQuizScreen(
    quizConfig: QuizConfig,
    viewModel: UniversalQuizViewModel,
    modifier: Modifier = Modifier
) {
    `in`.bitware.quiz4exam.ui.screens.quiz.UniversalQuizScreen(
        quizConfig = quizConfig,
        viewModel = viewModel,
        modifier = modifier
    )
}

@Composable
fun UniversalQuizScreen(
    config: QuizConfig,
    onQuizFinish: (QuizResult) -> Unit,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    onOpenSettings: (() -> Unit)? = null,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    currentLanguage: String = "en",
    onToggleLanguage: ((String) -> Unit)? = null
) {
    `in`.bitware.quiz4exam.ui.screens.quiz.UniversalQuizScreen(
        config = config,
        onQuizFinish = onQuizFinish,
        modifier = modifier,
        onBack = onBack,
        onOpenSettings = onOpenSettings,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        currentLanguage = currentLanguage,
        onToggleLanguage = onToggleLanguage
    )
}
