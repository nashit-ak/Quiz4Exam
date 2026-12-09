package `in`.bitware.quiz4exam

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.graphics.Color as AndroidColor
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.bitware.quiz4exam.ui.screens.ComputerLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.DetailedReviewScreen
import `in`.bitware.quiz4exam.ui.screens.FirstLanguageScreen
import `in`.bitware.quiz4exam.ui.screens.GeneralLanguageLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.GeneralStudiesLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.GovtJobsSubjectsScreen
import `in`.bitware.quiz4exam.ui.screens.HomeScreen
import `in`.bitware.quiz4exam.ui.screens.JharkhandGkLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.QuantMathLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.RegionalLanguageLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.JharkhandSectorScreen
import `in`.bitware.quiz4exam.ui.screens.MedicalHealthSubjectsScreen
import `in`.bitware.quiz4exam.ui.screens.PoliceDefenceSubjectsScreen
import `in`.bitware.quiz4exam.data.model.QuizConfig
import `in`.bitware.quiz4exam.ui.screens.UniversalQuizScreen
import `in`.bitware.quiz4exam.ui.screens.ReasoningLevelsScreen
import `in`.bitware.quiz4exam.ui.screens.ResultScreen
import `in`.bitware.quiz4exam.ui.screens.SavedQuestionsScreen
import `in`.bitware.quiz4exam.ui.screens.SelectStateScreen
import `in`.bitware.quiz4exam.ui.screens.SettingsScreen
import `in`.bitware.quiz4exam.ui.screens.SplashScreen
import `in`.bitware.quiz4exam.ui.screens.TeachingSubjectsScreen
import `in`.bitware.quiz4exam.ui.screens.TechnicalSubjectsScreen
import `in`.bitware.quiz4exam.ui.theme.MyApplicationTheme
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig
import `in`.bitware.quiz4exam.ui.viewmodel.QuizViewModel
import `in`.bitware.quiz4exam.ui.viewmodel.ScreenState
import `in`.bitware.quiz4exam.util.FeedbackManager

class MainActivity : ComponentActivity() {
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // Smooth fade-out transition from system Android 12+ SplashScreen into Compose content
        splashScreen.setOnExitAnimationListener { splashScreenView ->
            try {
                val fadeOut = ObjectAnimator.ofFloat(splashScreenView.view, View.ALPHA, 1f, 0f)
                val iconView = try {
                    splashScreenView.iconView
                } catch (_: Throwable) {
                    null
                }
                val animators = buildList {
                    add(fadeOut)
                    if (iconView != null) {
                        add(ObjectAnimator.ofFloat(iconView, View.SCALE_X, 1f, 1.08f))
                        add(ObjectAnimator.ofFloat(iconView, View.SCALE_Y, 1f, 1.08f))
                    }
                }
                AnimatorSet().apply {
                    playTogether(animators)
                    duration = 280L
                    interpolator = AccelerateDecelerateInterpolator()
                    doOnEnd { splashScreenView.remove() }
                    start()
                }
            } catch (_: Throwable) {
                splashScreenView.remove()
            }
        }

        FeedbackManager.init(this)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhiteBackground
                ) {
                    QuizAppContent(viewModel = viewModel)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        FeedbackManager.release()
    }
}

@Composable
fun QuizAppContent(viewModel: QuizViewModel) {
    val context = LocalContext.current
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val levels by viewModel.levels.collectAsStateWithLifecycle()
    val currentStreak by viewModel.currentStreak.collectAsStateWithLifecycle()
    val todayPoints by viewModel.todayPoints.collectAsStateWithLifecycle()
    val bookmarkCount by viewModel.bookmarkCount.collectAsStateWithLifecycle()
    val remainingTimeSeconds by viewModel.remainingTimeSeconds.collectAsStateWithLifecycle()
    val soundEnabled by viewModel.soundEnabled.collectAsStateWithLifecycle()
    val vibrationEnabled by viewModel.vibrationEnabled.collectAsStateWithLifecycle()
    val dailyRemindersEnabled by viewModel.dailyRemindersEnabled.collectAsStateWithLifecycle()
    val offlineBankState by viewModel.offlineBankState.collectAsStateWithLifecycle()
    val dailyTarget = viewModel.dailyTarget

    // Keep status bar tint & icons crisp: white icons over #0066FF Top Bar / Splash, dark icons on light FirstLanguage screen
    val isLightStatusBarScreen = screenState is ScreenState.FirstLanguage
    SideEffect {
        val activity = context as? ComponentActivity ?: return@SideEffect
        activity.enableEdgeToEdge(
            statusBarStyle = if (isLightStatusBarScreen) {
                SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
            } else {
                SystemBarStyle.dark(AndroidColor.TRANSPARENT)
            }
        )
    }

    // Toast listener for alerts like time up or select option
    LaunchedEffect(Unit) {
        viewModel.toastEvent.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    when (val state = screenState) {
        is ScreenState.Splash -> {
            SplashScreen(
                currentLanguage = currentLanguage,
                onSplashComplete = {
                    viewModel.onSplashComplete()
                }
            )
        }

        is ScreenState.FirstLanguage -> {
            FirstLanguageScreen(
                onSelectLanguage = { lang ->
                    viewModel.selectFirstLanguage(lang)
                }
            )
        }

        is ScreenState.Home -> {
            HomeScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                savedQuestionsCount = bookmarkCount,
                onOpenSettings = { viewModel.openSettings() },
                onOpenSavedQuestions = { viewModel.openSavedQuestions() },
                onSelectCentralExam = { /* Handled with coming soon */ },
                onSelectStateExam = { viewModel.openSelectState() },
                onSelectReasoning = { viewModel.openReasoning() }
            )
        }

        is ScreenState.SelectState -> {
            BackHandler {
                viewModel.goHome()
            }
            SelectStateScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.goHome() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectJharkhand = {
                    viewModel.openJharkhandSector()
                },
                onSelectState = { stateName ->
                    if (stateName.equals("Jharkhand", ignoreCase = true)) {
                        viewModel.openJharkhandSector()
                    } else {
                        Toast.makeText(context, "$stateName state syllabus & mock tests ready!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }

        is ScreenState.JharkhandSector -> {
            BackHandler {
                viewModel.openSelectState()
            }
            JharkhandSectorScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openSelectState() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSector = { sector ->
                    when (sector.id) {
                        "govt_jobs" -> viewModel.openGovtJobsSubjects()
                        "police_defence" -> viewModel.openPoliceDefenceSubjects()
                        "teaching" -> viewModel.openTeachingSubjects()
                        "medical_health" -> viewModel.openMedicalHealthSubjects()
                        "technical_others" -> viewModel.openTechnicalSubjects()
                        else -> Toast.makeText(context, "${sector.title} coming soon!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }

        is ScreenState.GovtJobsSubjects -> {
            BackHandler {
                viewModel.openJharkhandSector()
            }
            GovtJobsSubjectsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openJharkhandSector() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSubject = { subject ->
                    when (subject.id) {
                        "jharkhand_gk" -> viewModel.openJharkhandGkLevels()
                        "general_studies" -> viewModel.openGeneralStudiesLevels()
                        "general_language" -> viewModel.openGeneralLanguageLevels()
                        "regional_language" -> viewModel.openRegionalLanguageLevels()
                        "quant_maths" -> viewModel.openQuantMathLevels()
                        "reasoning" -> viewModel.openReasoningFromGovtJobs()
                        "computer_it" -> viewModel.openComputerLevels()
                        else -> Toast.makeText(context, "${subject.title} - practice questions coming soon!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }

        is ScreenState.PoliceDefenceSubjects -> {
            BackHandler {
                viewModel.openJharkhandSector()
            }
            PoliceDefenceSubjectsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openJharkhandSector() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSubject = { subject ->
                    Toast.makeText(context, "${subject.title} - practice questions coming soon!", Toast.LENGTH_SHORT).show()
                }
            )
        }

        is ScreenState.TeachingSubjects -> {
            BackHandler {
                viewModel.openJharkhandSector()
            }
            TeachingSubjectsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openJharkhandSector() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSubject = { subject ->
                    Toast.makeText(context, "${subject.title} - practice questions coming soon!", Toast.LENGTH_SHORT).show()
                }
            )
        }

        is ScreenState.MedicalHealthSubjects -> {
            BackHandler {
                viewModel.openJharkhandSector()
            }
            MedicalHealthSubjectsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openJharkhandSector() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSubject = { subject ->
                    Toast.makeText(context, "${subject.title} - practice questions coming soon!", Toast.LENGTH_SHORT).show()
                }
            )
        }

        is ScreenState.TechnicalSubjects -> {
            BackHandler {
                viewModel.openJharkhandSector()
            }
            TechnicalSubjectsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onBack = { viewModel.openJharkhandSector() },
                onOpenSettings = { viewModel.openSettings() },
                onSelectSubject = { subject ->
                    Toast.makeText(context, "${subject.title} - practice questions coming soon!", Toast.LENGTH_SHORT).show()
                }
            )
        }

        is ScreenState.ReasoningLevels -> {
            BackHandler {
                if (state.isFromGovtJobs) {
                    viewModel.openGovtJobsSubjects()
                } else {
                    viewModel.goHome()
                }
            }
            ReasoningLevelsScreen(
                currentLanguage = currentLanguage,
                levels = levels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                isGovtJobsContext = state.isFromGovtJobs,
                onSelectLevel = { levelNum ->
                    viewModel.startQuiz(levelNum, subjectCategory = "Mental Ability")
                },
                onBackToHome = {
                    if (state.isFromGovtJobs) {
                        viewModel.openGovtJobsSubjects()
                    } else {
                        viewModel.goHome()
                    }
                },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.JharkhandGkLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val jharkhandLevels by viewModel.jharkhandGkLevels.collectAsStateWithLifecycle()
            JharkhandGkLevelsScreen(
                currentLanguage = currentLanguage,
                levels = jharkhandLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startJharkhandGkQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.GeneralStudiesLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val gsLevels by viewModel.generalStudiesLevels.collectAsStateWithLifecycle()
            GeneralStudiesLevelsScreen(
                currentLanguage = currentLanguage,
                levels = gsLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startGeneralStudiesQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.GeneralLanguageLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val languageLevels by viewModel.generalLanguageLevels.collectAsStateWithLifecycle()
            GeneralLanguageLevelsScreen(
                currentLanguage = currentLanguage,
                levels = languageLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startGeneralLanguageQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.RegionalLanguageLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val regionalLevels by viewModel.regionalLanguageLevels.collectAsStateWithLifecycle()
            RegionalLanguageLevelsScreen(
                currentLanguage = currentLanguage,
                levels = regionalLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startRegionalLanguageQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.QuantMathLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val mathLevels by viewModel.quantMathLevels.collectAsStateWithLifecycle()
            QuantMathLevelsScreen(
                currentLanguage = currentLanguage,
                levels = mathLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startQuantMathQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.ComputerLevels -> {
            BackHandler {
                viewModel.openGovtJobsSubjects()
            }
            val compLevels by viewModel.computerLevels.collectAsStateWithLifecycle()
            ComputerLevelsScreen(
                currentLanguage = currentLanguage,
                levels = compLevels,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                onSelectLevel = { levelNum ->
                    viewModel.startComputerQuiz(levelNum)
                },
                onBack = { viewModel.openGovtJobsSubjects() },
                onOpenSettings = { viewModel.openSettings() }
            )
        }

        is ScreenState.Quiz -> {
            val isSavedRevision = state.subjectCategory == "Saved Questions"
            val isJharkhandGk = state.subjectCategory == "Jharkhand GK"
            val isGeneralStudies = state.subjectCategory == "General Studies"
            val isGeneralLanguage = state.subjectCategory == "General Language"
            val isRegionalLanguage = state.subjectCategory == "Regional Language"
            val isQuantMath = state.subjectCategory == "Quantitative Aptitude"
            val isComputer = state.subjectCategory == "Computer Knowledge"
            BackHandler {
                when {
                    isSavedRevision -> viewModel.openSavedQuestions()
                    isJharkhandGk -> viewModel.openJharkhandGkLevels()
                    isGeneralStudies -> viewModel.openGeneralStudiesLevels()
                    isGeneralLanguage -> viewModel.openGeneralLanguageLevels()
                    isRegionalLanguage -> viewModel.openRegionalLanguageLevels()
                    isQuantMath -> viewModel.openQuantMathLevels()
                    isComputer -> viewModel.openComputerLevels()
                    else -> viewModel.openReasoning()
                }
            }
            val subjectId = when (state.subjectCategory) {
                "Saved Questions" -> "saved_questions"
                "Jharkhand GK" -> "jharkhand_gk"
                "General Studies" -> "general_studies"
                "General Language" -> "general_language"
                "Regional Language" -> "regional_language"
                "Quantitative Aptitude" -> "quant_maths"
                "Computer Knowledge" -> "computer_it"
                else -> "reasoning"
            }
            val subjectTitle = when (state.subjectCategory) {
                "Saved Questions" -> if (currentLanguage == "hi") "सहेजे गए प्रश्न" else "Saved Questions"
                "Jharkhand GK" -> "Jharkhand GK - L${state.levelNumber}"
                "General Studies" -> "General Studies - L${state.levelNumber}"
                "General Language" -> "Hindi & Eng - L${state.levelNumber}"
                "Regional Language" -> "Regional Lang - L${state.levelNumber}"
                "Quantitative Aptitude" -> "Quant Maths - L${state.levelNumber}"
                "Computer Knowledge" -> "Computer - L${state.levelNumber}"
                else -> "Brain-Matrix"
            }
            val theme = SubjectThemeConfig.getThemeForSubject(subjectId)

            val quizConfig = QuizConfig(
                subjectId = subjectId,
                subjectTitle = subjectTitle,
                levelNumber = state.levelNumber,
                primaryColor = theme?.primaryColor ?: `in`.bitware.quiz4exam.ui.theme.RoyalBlue,
                containerColor = theme?.containerColor ?: `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite,
                timerDurationMinutes = 10,
                questions = state.questions,
                subjectName = state.subjectCategory,
                flowId = state.subjectCategory
            )
            UniversalQuizScreen(
                quizConfig = quizConfig,
                viewModel = viewModel
            )
        }

        is ScreenState.Result -> {
            val isSavedRevision = state.subjectCategory == "Saved Questions"
            val isJharkhandGk = state.subjectCategory == "Jharkhand GK"
            val isGeneralStudies = state.subjectCategory == "General Studies"
            val isGeneralLanguage = state.subjectCategory == "General Language"
            val isRegionalLanguage = state.subjectCategory == "Regional Language"
            val isQuantMath = state.subjectCategory == "Quantitative Aptitude"
            val isComputer = state.subjectCategory == "Computer Knowledge"
            BackHandler {
                when {
                    isSavedRevision -> viewModel.openSavedQuestions()
                    isJharkhandGk -> viewModel.openJharkhandGkLevels()
                    isGeneralStudies -> viewModel.openGeneralStudiesLevels()
                    isGeneralLanguage -> viewModel.openGeneralLanguageLevels()
                    isRegionalLanguage -> viewModel.openRegionalLanguageLevels()
                    isQuantMath -> viewModel.openQuantMathLevels()
                    isComputer -> viewModel.openComputerLevels()
                    else -> viewModel.openReasoning()
                }
            }
            ResultScreen(
                currentLanguage = currentLanguage,
                levelNumber = state.levelNumber,
                score = state.score,
                totalQuestions = state.totalQuestions,
                pointsEarned = state.pointsEarned,
                totalAccumulatedPoints = state.totalAccumulatedPoints,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                categoryName = when (state.subjectCategory) {
                    "Saved Questions" -> if (currentLanguage == "hi") "सहेजे गए प्रश्न" else "Saved Questions"
                    "Jharkhand GK" -> if (currentLanguage == "hi") "झारखंड सामान्य ज्ञान" else "Jharkhand GK"
                    "General Studies" -> if (currentLanguage == "hi") "सामान्य अध्ययन" else "General Studies"
                    "General Language" -> if (currentLanguage == "hi") "सामान्य हिंदी एवं अंग्रेजी" else "General Hindi & English"
                    "Regional Language" -> if (currentLanguage == "hi") "क्षेत्रीय एवं जनजातीय भाषा" else "Regional / Tribal Language"
                    "Quantitative Aptitude" -> if (currentLanguage == "hi") "मात्रात्मक अभियोग्यता एवं गणित" else "Quantitative Aptitude & Mathematics"
                    "Computer Knowledge" -> if (currentLanguage == "hi") "कंप्यूटर ज्ञान एवं सूचना प्रौद्योगिकी" else "Computer Knowledge & Information Tech"
                    else -> if (currentLanguage == "hi") "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning"
                },
                subjectId = state.subjectId,
                timeTakenSeconds = state.timeTakenSeconds,
                isNextLevelUnlocked = state.isNextLevelUnlocked,
                isPassed = state.isPassed,
                hasNextLevel = state.hasNextLevel,
                questions = state.questions,
                userAnswers = state.userAnswers,
                onNextLevel = {
                    viewModel.startNextLevel(state.levelNumber, state.subjectCategory)
                },
                onRetry = {
                    viewModel.retryQuiz()
                },
                onOpenDetailedReview = {
                    viewModel.openDetailedReview()
                },
                onBackToLevels = {
                    when {
                        isSavedRevision -> viewModel.openSavedQuestions()
                        isJharkhandGk -> viewModel.openJharkhandGkLevels()
                        isGeneralStudies -> viewModel.openGeneralStudiesLevels()
                        isGeneralLanguage -> viewModel.openGeneralLanguageLevels()
                        isRegionalLanguage -> viewModel.openRegionalLanguageLevels()
                        isQuantMath -> viewModel.openQuantMathLevels()
                        isComputer -> viewModel.openComputerLevels()
                        else -> viewModel.openReasoning()
                    }
                },
                onOpenSettings = {
                    viewModel.openSettings()
                }
            )
        }

        is ScreenState.DetailedReview -> {
            BackHandler {
                viewModel.backFromDetailedReview()
            }
            DetailedReviewScreen(
                currentLanguage = currentLanguage,
                levelNumber = state.levelNumber,
                questions = state.questions,
                userAnswers = state.userAnswers,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                categoryName = when (state.subjectCategory) {
                    "Saved Questions" -> if (currentLanguage == "hi") "सहेजे गए प्रश्न" else "Saved Questions"
                    "Jharkhand GK" -> if (currentLanguage == "hi") "झारखंड सामान्य ज्ञान" else "Jharkhand GK"
                    "General Studies" -> if (currentLanguage == "hi") "सामान्य अध्ययन" else "General Studies"
                    "General Language" -> if (currentLanguage == "hi") "सामान्य हिंदी एवं अंग्रेजी" else "General Hindi & English"
                    "Regional Language" -> if (currentLanguage == "hi") "क्षेत्रीय एवं जनजातीय भाषा" else "Regional / Tribal Language"
                    "Quantitative Aptitude" -> if (currentLanguage == "hi") "मात्रात्मक अभियोग्यता एवं गणित" else "Quantitative Aptitude & Mathematics"
                    "Computer Knowledge" -> if (currentLanguage == "hi") "कंप्यूटर ज्ञान एवं सूचना प्रौद्योगिकी" else "Computer Knowledge & Information Tech"
                    else -> if (currentLanguage == "hi") "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning"
                },
                subjectId = state.subjectId,
                onBackToResult = {
                    viewModel.backFromDetailedReview()
                },
                onOpenSettings = {
                    viewModel.openSettings()
                },
                onToggleLanguage = {
                    viewModel.changeLanguage(it)
                }
            )
        }

        is ScreenState.Settings -> {
            BackHandler {
                viewModel.goHome()
            }
            SettingsScreen(
                currentLanguage = currentLanguage,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                soundEnabled = soundEnabled,
                vibrationEnabled = vibrationEnabled,
                dailyRemindersEnabled = dailyRemindersEnabled,
                cachedSubjectsCount = offlineBankState.cachedSubjectsCount,
                cachedQuestionsCount = offlineBankState.cachedQuestionsCount,
                onSoundToggle = { enabled ->
                    viewModel.setSoundEnabled(enabled)
                },
                onVibrationToggle = { enabled ->
                    viewModel.setVibrationEnabled(enabled)
                },
                onDailyRemindersToggle = { enabled ->
                    viewModel.setDailyRemindersEnabled(enabled)
                },
                onLanguageChange = { lang ->
                    viewModel.changeLanguage(lang)
                },
                onBack = {
                    viewModel.goHome()
                }
            )
        }

        is ScreenState.SavedQuestions -> {
            BackHandler {
                viewModel.goHome()
            }
            SavedQuestionsScreen(
                viewModel = viewModel,
                onBack = {
                    viewModel.goHome()
                },
                onOpenSettings = {
                    viewModel.openSettings()
                }
            )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    androidx.compose.material3.Text(text = "Hello $name!", modifier = modifier)
}

