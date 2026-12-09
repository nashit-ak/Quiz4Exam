package `in`.bitware.quiz4exam.ui.screens.quiz

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.bitware.quiz4exam.data.model.QuestionItem
import `in`.bitware.quiz4exam.data.model.QuizConfig
import `in`.bitware.quiz4exam.data.model.QuizResult
import `in`.bitware.quiz4exam.ui.components.AppLogo
import `in`.bitware.quiz4exam.ui.components.StreakBadge
import `in`.bitware.quiz4exam.ui.components.StreakDashboardModal
import `in`.bitware.quiz4exam.ui.components.LanguageTogglePill
import `in`.bitware.quiz4exam.ui.components.TimerPill
import `in`.bitware.quiz4exam.ui.components.UniversalQuizCard
import androidx.compose.runtime.rememberCoroutineScope
import `in`.bitware.quiz4exam.data.repository.BookmarkRepository
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.RoyalBlue
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.ui.theme.VibrantBlue
import `in`.bitware.quiz4exam.ui.viewmodel.QuizViewModel
import `in`.bitware.quiz4exam.ui.viewmodel.ScreenState
import `in`.bitware.quiz4exam.util.AppConstants
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.FeedbackManager
import `in`.bitware.quiz4exam.util.SoundManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import android.widget.Toast

typealias UniversalQuizViewModel = QuizViewModel

/**
 * Universal, reusable Quiz Screen strictly implementing the single architecture:
 *
 * 1. Top App Bar:
 *    - Back navigation arrow.
 *    - Title showing current Subject & Level.
 *    - Streak counter badge ("🔥 X Days") & Settings gear icon.
 * 2. Sub-Header:
 *    - Left pill: "Question X/10".
 *    - Right pill: "⏱ Time Left: MM:SS" (Countdown from config duration).
 *    - Thin linear progress bar beneath.
 * 3. Question Card:
 *    - Top row: Light grey UID text on the left, Flag/Report icon button on the right.
 *    - Question body text: High-contrast, clean bold typography.
 * 4. Options Section:
 *    - 4 radio-button selection cards with proper padding and clear selection state.
 * 5. Bottom Navigation:
 *    - Secondary "Skip" (or "Prev") button on left.
 *    - Primary filled "Next →" button on right.
 */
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
    var sessionLanguage by remember(currentLanguage) { mutableStateOf(currentLanguage) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var remainingSeconds by remember { mutableIntStateOf(config.timerDurationMinutes * 60) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() }

    // Countdown timer
    LaunchedEffect(key1 = config) {
        while (remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
        }
        // Auto-finish on timer expiration
        val correctCount = config.questions.indices.count { idx ->
            userAnswers[idx] == config.questions[idx].correctOptionIndex
        }
        val isPassed = correctCount >= 5
        val timeTaken = (config.timerDurationMinutes * 60 - remainingSeconds).coerceAtLeast(0)
        onQuizFinish(
            QuizResult(
                subjectId = config.subjectId,
                subjectTitle = config.subjectTitle,
                levelNumber = config.levelNumber,
                score = correctCount,
                totalQuestions = config.questions.size,
                isPassed = isPassed,
                pointsEarned = correctCount * 3,
                userAnswers = userAnswers.toMap(),
                timeTakenSeconds = timeTaken
            )
        )
    }

    val currentQuestion = config.questions.getOrNull(currentIndex) ?: return
    val selectedAnswer = userAnswers[currentIndex]

    val context = LocalContext.current
    val bookmarkRepo = remember { BookmarkRepository.getInstance(context) }
    val isBookmarked by bookmarkRepo.isBookmarked(currentQuestion.effectiveUid)
        .collectAsStateWithLifecycle(initialValue = false)
    val scope = rememberCoroutineScope()

    UniversalQuizContent(
        currentLanguage = sessionLanguage,
        levelNumber = config.levelNumber,
        question = currentQuestion,
        currentIndex = currentIndex,
        totalCount = config.questions.size,
        remainingSeconds = remainingSeconds,
        selectedAnswerIndex = selectedAnswer,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        quizTitle = config.subjectTitle,
        subjectName = config.subjectName,
        primaryColor = config.primaryColor,
        containerColor = config.containerColor,
        isBookmarked = isBookmarked,
        onToggleBookmark = {
            scope.launch {
                val nowSaved = bookmarkRepo.toggleBookmark(
                    questionId = currentQuestion.effectiveUid,
                    question = currentQuestion,
                    subjectId = config.subjectId,
                    subjectTitle = config.subjectTitle
                )
                val toastMsg = if (nowSaved) {
                    AppStrings.questionBookmarkedToast(currentLanguage)
                } else {
                    AppStrings.bookmarkRemovedToast(currentLanguage)
                }
                Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
            }
        },
        onSelectAnswer = { index ->
            userAnswers[currentIndex] = index
        },
        onNextQuestion = {
            if (currentIndex < config.questions.size - 1) {
                currentIndex++
            } else {
                val correctCount = config.questions.indices.count { idx ->
                    userAnswers[idx] == config.questions[idx].correctOptionIndex
                }
                val isPassed = correctCount >= 5
                val timeTaken = (config.timerDurationMinutes * 60 - remainingSeconds).coerceAtLeast(0)
                onQuizFinish(
                    QuizResult(
                        subjectId = config.subjectId,
                        subjectTitle = config.subjectTitle,
                        levelNumber = config.levelNumber,
                        score = correctCount,
                        totalQuestions = config.questions.size,
                        isPassed = isPassed,
                        pointsEarned = correctCount * 3,
                        userAnswers = userAnswers.toMap(),
                        timeTakenSeconds = timeTaken
                    )
                )
            }
        },
        onSkipQuestion = {
            if (currentIndex < config.questions.size - 1) {
                currentIndex++
            } else {
                val correctCount = config.questions.indices.count { idx ->
                    userAnswers[idx] == config.questions[idx].correctOptionIndex
                }
                val isPassed = correctCount >= 5
                val timeTaken = (config.timerDurationMinutes * 60 - remainingSeconds).coerceAtLeast(0)
                onQuizFinish(
                    QuizResult(
                        subjectId = config.subjectId,
                        subjectTitle = config.subjectTitle,
                        levelNumber = config.levelNumber,
                        score = correctCount,
                        totalQuestions = config.questions.size,
                        isPassed = isPassed,
                        pointsEarned = correctCount * 3,
                        userAnswers = userAnswers.toMap(),
                        timeTakenSeconds = timeTaken
                    )
                )
            }
        },
        onPreviousQuestion = {
            if (currentIndex > 0) currentIndex--
        },
        onBackToLevels = { onBack?.invoke() },
        onOpenSettings = { onOpenSettings?.invoke() },
        onToggleLanguage = { newLang ->
            sessionLanguage = newLang
            onToggleLanguage?.invoke(newLang)
        },
        modifier = modifier
    )
}

/**
 * Standardized Quiz Screen Component for [QuizViewModel] integration.
 */
@Composable
fun UniversalQuizScreen(
    quizConfig: QuizConfig,
    viewModel: UniversalQuizViewModel,
    modifier: Modifier = Modifier
) {
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val remainingSeconds by viewModel.remainingTimeSeconds.collectAsStateWithLifecycle()
    val currentStreak by viewModel.currentStreak.collectAsStateWithLifecycle()
    val todayPoints by viewModel.todayPoints.collectAsStateWithLifecycle()
    val dailyTarget = viewModel.dailyTarget
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()

    val quizState = screenState as? ScreenState.Quiz
    val currentIndex = quizState?.currentQuestionIndex ?: 0
    val currentQuestion = quizConfig.questions.getOrNull(currentIndex)
        ?: quizState?.questions?.getOrNull(currentIndex)

    if (currentQuestion == null) return

    val selectedAnswerIndex = quizState?.userAnswers?.get(currentIndex)

    val isHi = currentLanguage == "hi"
    val barTitle = when (quizConfig.subjectName) {
        "Saved Questions" -> AppStrings.savedQuestionsTitle(currentLanguage)
        "Reasoning", "Brain-Matrix" -> "Brain-Matrix"
        "Jharkhand GK" -> if (isHi) "झारखंड GK - L${quizConfig.levelNumber}" else "Jharkhand GK - L${quizConfig.levelNumber}"
        "General Studies" -> if (isHi) "सामान्य अध्ययन - L${quizConfig.levelNumber}" else "General Studies - L${quizConfig.levelNumber}"
        "General Language" -> if (isHi) "हिंदी व अंग्रेजी - L${quizConfig.levelNumber}" else "Hindi & Eng - L${quizConfig.levelNumber}"
        "Regional Language" -> if (isHi) "क्षेत्रीय भाषा - L${quizConfig.levelNumber}" else "Regional Lang - L${quizConfig.levelNumber}"
        "Quantitative Aptitude" -> if (isHi) "गणित - L${quizConfig.levelNumber}" else "Quant Maths - L${quizConfig.levelNumber}"
        "Computer Knowledge" -> if (isHi) "कंप्यूटर - L${quizConfig.levelNumber}" else "Computer - L${quizConfig.levelNumber}"
        else -> "${quizConfig.subjectName} - L${quizConfig.levelNumber}"
    }

    val isBookmarked by viewModel.isQuestionBookmarked(currentQuestion.effectiveUid)
        .collectAsStateWithLifecycle(initialValue = false)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    UniversalQuizContent(
        currentLanguage = currentLanguage,
        levelNumber = quizConfig.levelNumber,
        question = currentQuestion,
        currentIndex = currentIndex,
        totalCount = quizConfig.questions.size,
        remainingSeconds = remainingSeconds,
        selectedAnswerIndex = selectedAnswerIndex,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        quizTitle = barTitle,
        subjectName = quizConfig.subjectName,
        primaryColor = quizConfig.primaryColor,
        containerColor = quizConfig.containerColor,
        isBookmarked = isBookmarked,
        onToggleBookmark = {
            scope.launch {
                val nowSaved = viewModel.toggleBookmark(
                    questionId = currentQuestion.effectiveUid,
                    question = currentQuestion,
                    subjectId = quizConfig.subjectId,
                    subjectTitle = quizConfig.subjectTitle
                )
                val toastMsg = if (nowSaved) {
                    AppStrings.questionBookmarkedToast(currentLanguage)
                } else {
                    AppStrings.bookmarkRemovedToast(currentLanguage)
                }
                Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
            }
        },
        onSelectAnswer = { viewModel.selectAnswer(it) },
        onNextQuestion = { viewModel.nextQuestion() },
        onSkipQuestion = { viewModel.skipQuestion() },
        onPreviousQuestion = { viewModel.previousQuestion() },
        onBackToLevels = {
            when {
                quizConfig.subjectName == "Saved Questions" -> viewModel.openSavedQuestions()
                quizConfig.subjectName == "Jharkhand GK" -> viewModel.openJharkhandGkLevels()
                quizConfig.subjectName == "General Studies" -> viewModel.openGeneralStudiesLevels()
                quizConfig.subjectName == "General Language" -> viewModel.openGeneralLanguageLevels()
                quizConfig.subjectName == "Regional Language" -> viewModel.openRegionalLanguageLevels()
                quizConfig.subjectName == "Quantitative Aptitude" -> viewModel.openQuantMathLevels()
                quizConfig.subjectName == "Computer Knowledge" -> viewModel.openComputerLevels()
                else -> viewModel.openReasoning()
            }
        },
        onOpenSettings = { viewModel.openSettings() },
        onToggleLanguage = { viewModel.changeLanguage(it) },
        modifier = modifier
    )
}

/**
 * Unified visual implementation of the standard Quiz UI layout across all quiz flows.
 */
@Composable
fun UniversalQuizContent(
    currentLanguage: String,
    levelNumber: Int,
    question: QuestionItem,
    currentIndex: Int,
    totalCount: Int,
    remainingSeconds: Int,
    selectedAnswerIndex: Int?,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    quizTitle: String? = null,
    subjectName: String = "Reasoning",
    primaryColor: Color = VibrantBlue,
    containerColor: Color = SurfacePureWhite,
    isBookmarked: Boolean = false,
    onToggleBookmark: (() -> Unit)? = null,
    onSelectAnswer: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onSkipQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit = {},
    onBackToLevels: () -> Unit,
    onOpenSettings: () -> Unit,
    onToggleLanguage: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isLastQuestion = currentIndex == totalCount - 1
    val isFirstQuestion = currentIndex == 0

    // Offline Question Report System State
    var showReportDialog by remember { mutableStateOf(false) }
    var selectedReportOption by remember { mutableStateOf<String?>(null) }
    var reportCommentText by remember { mutableStateOf("") }
    var showStreakDialog by remember { mutableStateOf(false) }

    // Instant local selection state synced with question index and parent selection
    var localSelectedOption by remember(currentIndex, selectedAnswerIndex) {
        mutableStateOf(selectedAnswerIndex)
    }

    val reportOptions = listOf(
        "Wrong Answer / Options",
        "Typographical / Spelling Error",
        "Incorrect Explanation",
        "Other"
    )

    // Standardized Question Issue Report Dialog
    if (showReportDialog) {
        val isOtherSelected = selectedReportOption == "Other"
        val canSubmit = when {
            selectedReportOption == null -> false
            isOtherSelected -> reportCommentText.trim().isNotEmpty()
            else -> true
        }

        AlertDialog(
            onDismissRequest = {
                showReportDialog = false
                selectedReportOption = null
                reportCommentText = ""
            },
            properties = DialogProperties(usePlatformDefaultWidth = false),
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(0.92f)
                .testTag("report_question_dialog"),
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = AppStrings.reportIssueTitle(currentLanguage),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimaryNavy,
                            fontSize = 18.sp
                        )
                    )
                    IconButton(
                        onClick = {
                            showReportDialog = false
                            selectedReportOption = null
                            reportCommentText = ""
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.Gray
                        )
                    }
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                ) {
                    reportOptions.forEach { option ->
                        val isSelected = selectedReportOption == option
                        val localizedLabel = when (option) {
                            "Wrong Answer / Options" -> AppStrings.reportOptionWrongAnswer(currentLanguage)
                            "Typographical / Spelling Error" -> AppStrings.reportOptionTypo(currentLanguage)
                            "Incorrect Explanation" -> AppStrings.reportOptionIncorrectExplanation(currentLanguage)
                            else -> AppStrings.reportOptionOther(currentLanguage)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable {
                                    selectedReportOption = option
                                    if (!isOtherSelected) {
                                        reportCommentText = ""
                                    }
                                }
                                .testTag("report_option_$option"),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFEFF6FF) else Color(0xFFF8FAFC)
                            ),
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) VibrantBlue else Color(0xFFE2E8F0)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) VibrantBlue else Color.White)
                                        .border(
                                            width = 1.5.dp,
                                            color = if (isSelected) VibrantBlue else Color(0xFFCBD5E1),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = localizedLabel,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = if (isSelected) VibrantBlue else Color(0xFF1E293B),
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 14.sp
                                    )
                                )
                            }
                        }
                    }

                    if (isOtherSelected) {
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = reportCommentText,
                            onValueChange = { reportCommentText = it },
                            placeholder = {
                                Text(
                                    text = AppStrings.reportCommentPlaceholder(currentLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = VibrantBlue,
                                unfocusedBorderColor = Color(0xFFCBD5E1)
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(95.dp)
                                .testTag("report_comment_input"),
                            maxLines = 3
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val issueType = selectedReportOption ?: "Other"
                        val optionalUserComment = reportCommentText.trim()
                        val questionUid = question.effectiveUid
                        val resolvedSubject = if (question.category.isNotBlank() && question.category != "Brain-Matrix") {
                            question.category
                        } else {
                            subjectName.ifBlank { "Brain-Matrix" }
                        }

                        AppConstants.sendQuestionIssueReport(
                            context = context,
                            subjectName = resolvedSubject,
                            levelNumber = levelNumber,
                            questionUID = questionUid,
                            questionText = question.questionText,
                            selectedIssueType = issueType,
                            optionalUserComment = optionalUserComment
                        )

                        showReportDialog = false
                        selectedReportOption = null
                        reportCommentText = ""
                    },
                    enabled = canSubmit,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VibrantBlue,
                        disabledContainerColor = Color(0xFFCBD5E1)
                    ),
                    modifier = Modifier.testTag("report_submit_button")
                ) {
                    Text(
                        text = AppStrings.reportSend(currentLanguage),
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showReportDialog = false
                        selectedReportOption = null
                        reportCommentText = ""
                    },
                    modifier = Modifier.testTag("report_cancel_button")
                ) {
                    Text(
                        text = AppStrings.reportCancel(currentLanguage),
                        color = TextSecondaryMuted,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = Color.White
        )
    }

    if (showStreakDialog) {
        StreakDashboardModal(
            currentStreak = currentStreak,
            todayPoints = todayPoints,
            dailyTarget = dailyTarget,
            onDismiss = { showStreakDialog = false }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = OffWhiteBackground,
        topBar = {
            // Standard Top App Bar:
            // Primary Blue background, Left back navigation arrow, Center graduation cap & title, Right Streak Pill & Settings gear
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = RoyalBlue,
                shadowElevation = 3.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(
                            WindowInsets.safeDrawing.only(
                                WindowInsetsSides.Horizontal + WindowInsetsSides.Top
                            )
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                SoundManager.playTap()
                                onBackToLevels()
                            },
                            modifier = Modifier
                                .size(42.dp)
                                .testTag("top_bar_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.width(4.dp))

                        // Center: Graduation cap icon next to clean title
                        AppLogo(
                            size = 30.dp,
                            elevation = 1.dp,
                            modifier = Modifier.testTag("top_bar_logo")
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        val displayTitle = quizTitle ?: when (subjectName) {
                            "Jharkhand GK" -> "Jharkhand GK - L$levelNumber"
                            "General Studies" -> "General Studies - L$levelNumber"
                            "General Language" -> "Hindi & Eng - L$levelNumber"
                            "Regional Language" -> "Regional Lang - L$levelNumber"
                            "Quantitative Aptitude" -> "Quant Maths - L$levelNumber"
                            "Computer Knowledge" -> "Computer - L$levelNumber"
                            else -> "Brain-Matrix"
                        }

                        Text(
                            text = displayTitle,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.5.sp
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("top_bar_title")
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        // Right: Pill-shaped streak counter badge
                        StreakBadge(
                            streakDays = currentStreak,
                            todayPoints = todayPoints,
                            targetPoints = dailyTarget,
                            onClick = { showStreakDialog = true }
                        )

                        Spacer(modifier = Modifier.width(2.dp))

                        // Settings gear icon
                        IconButton(
                            onClick = {
                                SoundManager.playTap()
                                onOpenSettings()
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .testTag("top_bar_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            // Standard Bottom Navigation Controls matching Brain-Matrix layout:
            // Left: Outlined secondary pill/rounded button: "Skip" (or "Prev").
            // Right: Filled primary blue pill/rounded button: "Next →".
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quiz_bottom_bar"),
                color = SurfacePureWhite,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, CardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(
                            WindowInsets.safeDrawing.only(
                                WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isFirstQuestion) {
                        OutlinedButton(
                            onClick = {
                                FeedbackManager.triggerClick()
                                onSkipQuestion()
                            },
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(1.5.dp, Color(0xFFCBD5E1)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = TextSecondaryMuted
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("quiz_skip_button")
                        ) {
                            Text(
                                text = AppStrings.skip(currentLanguage),
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color(0xFF475569)
                                )
                            )
                        }
                    } else {
                        OutlinedButton(
                            onClick = {
                                FeedbackManager.triggerClick()
                                onPreviousQuestion()
                            },
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(1.5.dp, Color(0xFFCBD5E1)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = TextSecondaryMuted
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("quiz_prev_button")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFF475569)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = AppStrings.previous(currentLanguage),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = Color(0xFF475569)
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Button(
                        onClick = {
                            FeedbackManager.triggerClick()
                            onNextQuestion()
                        },
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalBlue,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isLastQuestion) AppStrings.submit(currentLanguage) else "${AppStrings.next(currentLanguage)} →",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.5.sp,
                                    color = Color.White
                                )
                            )
                            if (!isLastQuestion) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            // Sub-Header & Progress:
            // Left: Rounded pill container displaying the question index: "Question 1/10"
            // Right: Rounded pill container showing countdown timer: "⏱ Time Left: 09:59"
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                ) {
                    Text(
                        text = AppStrings.questionProgress(currentLanguage, currentIndex + 1, totalCount),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimaryNavy,
                            fontSize = 14.5.sp
                        ),
                        modifier = Modifier
                            .padding(horizontal = 14.dp, vertical = 7.dp)
                            .testTag("quiz_progress_text")
                    )
                }

                // In-Quiz [ HI | EN ] Language Toggle Pill
                if (onToggleLanguage != null) {
                    LanguageTogglePill(
                        currentLanguage = currentLanguage,
                        onLanguageChange = onToggleLanguage
                    )
                }

                // Right pill: Countdown timer
                TimerPill(
                    remainingSeconds = remainingSeconds,
                    currentLanguage = currentLanguage
                )
            }

            // Thin horizontal progress bar directly below the sub-header
            val rawProgress = if (totalCount > 0) (currentIndex + 1).toFloat() / totalCount.toFloat() else 0f
            val animatedProgress by animateFloatAsState(
                targetValue = rawProgress.coerceIn(0f, 1f),
                animationSpec = ProgressIndicatorDefaults.ProgressAnimationSpec,
                label = "quiz_progress_bar"
            )
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .testTag("quiz_linear_progress_bar"),
                color = VibrantBlue,
                trackColor = Color(0xFFE2E8F0),
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Standard Question Card & 4 Option Cards using UniversalQuizCard
            UniversalQuizCard(
                question = question,
                selectedAnswerIndex = localSelectedOption,
                onSelectAnswer = { index ->
                    localSelectedOption = index
                    FeedbackManager.triggerOptionSelected()
                    onSelectAnswer(index)
                },
                onReportClick = {
                    showReportDialog = true
                },
                isBookmarked = isBookmarked,
                onToggleBookmark = onToggleBookmark,
                currentLanguage = currentLanguage,
                primaryColor = primaryColor,
                containerColor = containerColor
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
