package `in`.bitware.quiz4exam.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import `in`.bitware.quiz4exam.data.levels.ComputerLevelsRepository
import `in`.bitware.quiz4exam.data.levels.GeneralLanguageLevelsRepository
import `in`.bitware.quiz4exam.data.levels.GeneralStudiesLevelsRepository
import `in`.bitware.quiz4exam.data.levels.JharkhandGkLevelsRepository
import `in`.bitware.quiz4exam.data.levels.QuantMathLevelsRepository
import `in`.bitware.quiz4exam.data.levels.ReasoningLevelsRepository
import `in`.bitware.quiz4exam.data.levels.RegionalLanguageLevelsRepository
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.data.model.LevelProgress
import `in`.bitware.quiz4exam.data.model.Question
import `in`.bitware.quiz4exam.data.repository.QuizProgressRepository
import `in`.bitware.quiz4exam.data.repository.UserPreferencesRepository
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.FeedbackManager
import `in`.bitware.quiz4exam.util.SoundManager
import `in`.bitware.quiz4exam.util.StreakNotificationManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import `in`.bitware.quiz4exam.data.local.entity.CachedSubjectEntity
import `in`.bitware.quiz4exam.data.model.BookmarkedQuestion
import `in`.bitware.quiz4exam.data.model.QuestionItem
import `in`.bitware.quiz4exam.data.model.ResolvedSavedQuestion
import `in`.bitware.quiz4exam.data.repository.BookmarkRepository
import `in`.bitware.quiz4exam.data.repository.OfflineBankState
import `in`.bitware.quiz4exam.data.repository.QuestionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.mapLatest

sealed interface ScreenState {
    data object Splash : ScreenState
    data object FirstLanguage : ScreenState
    data object Home : ScreenState
    data object Settings : ScreenState
    data object SavedQuestions : ScreenState
    data class ReasoningLevels(val isFromGovtJobs: Boolean = false) : ScreenState
    data object SelectState : ScreenState
    data object JharkhandSector : ScreenState
    data object GovtJobsSubjects : ScreenState
    data object PoliceDefenceSubjects : ScreenState
    data object TeachingSubjects : ScreenState
    data object MedicalHealthSubjects : ScreenState
    data object TechnicalSubjects : ScreenState
    data object JharkhandGkLevels : ScreenState
    data object GeneralStudiesLevels : ScreenState
    data object GeneralLanguageLevels : ScreenState
    data object RegionalLanguageLevels : ScreenState
    data object QuantMathLevels : ScreenState
    data object ComputerLevels : ScreenState
    data class Quiz(
        val levelNumber: Int,
        val questions: List<Question>,
        val currentQuestionIndex: Int = 0,
        val userAnswers: Map<Int, Int> = emptyMap(),
        val subjectCategory: String = "Reasoning"
    ) : ScreenState
    data class Result(
        val levelNumber: Int,
        val score: Int,
        val totalQuestions: Int = 10,
        val pointsEarned: Int = 0,
        val totalAccumulatedPoints: Int = 0,
        val isNextLevelUnlocked: Boolean = false,
        val isPassed: Boolean = false,
        val hasNextLevel: Boolean = false,
        val questions: List<Question> = emptyList(),
        val userAnswers: Map<Int, Int> = emptyMap(),
        val subjectCategory: String = "Reasoning",
        val subjectId: String = "reasoning",
        val timeTakenSeconds: Int = 0
    ) : ScreenState
    data class DetailedReview(
        val levelNumber: Int,
        val questions: List<Question>,
        val userAnswers: Map<Int, Int>,
        val subjectCategory: String = "Reasoning",
        val subjectId: String = "reasoning"
    ) : ScreenState
}

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val progressRepo = QuizProgressRepository(application)

    private val _currentLanguage = MutableStateFlow(progressRepo.getLanguage() ?: "en")
    val currentLanguage: StateFlow<String> = _currentLanguage.asStateFlow()

    private val _screenState = MutableStateFlow<ScreenState>(ScreenState.Splash)
    val screenState: StateFlow<ScreenState> = _screenState.asStateFlow()

    fun onSplashComplete() {
        _screenState.value = if (progressRepo.getLanguage() == null) {
            ScreenState.FirstLanguage
        } else {
            ScreenState.Home
        }
    }

    val userPreferencesRepo = UserPreferencesRepository(application)
    val levelProgressMap: StateFlow<Map<Int, LevelProgress>> = progressRepo.progressMap
    val totalPoints: StateFlow<Int> = progressRepo.totalPoints
    val soundEnabled: StateFlow<Boolean> = userPreferencesRepo.isSoundEnabled
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)
    val vibrationEnabled: StateFlow<Boolean> = userPreferencesRepo.isVibrationEnabled
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)
    val dailyRemindersEnabled: StateFlow<Boolean> = userPreferencesRepo.isDailyRemindersEnabled
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            StreakNotificationManager.isDailyReminderEnabled(application)
        )
    val currentStreak: StateFlow<Int> = progressRepo.currentStreak
    val todayPoints: StateFlow<Int> = progressRepo.dailyPoints

    val dailyTarget: Int = QuizProgressRepository.DAILY_TARGET_POINTS

    val bookmarkRepo = BookmarkRepository.getInstance(application)
    val bookmarkedQuestions: StateFlow<List<BookmarkedQuestion>> = bookmarkRepo.getAllBookmarkedQuestions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val bookmarkCount: StateFlow<Int> = bookmarkRepo.getBookmarkCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val questionRepo: QuestionRepository = QuestionRepository.getInstance(application)

    /**
     * Reactive bilingual list of bookmarked questions hydrated from Room's cached_questions table
     * so every saved card immediately renders in the active HI/EN language with exact Subject & Level tags.
     */
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val resolvedSavedQuestions: StateFlow<List<ResolvedSavedQuestion>> = bookmarkRepo
        .getAllBookmarkedQuestions()
        .mapLatest { bookmarks ->
            if (bookmarks.isEmpty()) {
                emptyList()
            } else {
                val cachedByUid = questionRepo.getCachedQuestionsByUids(bookmarks.map { it.questionId })
                bookmarks.map { bookmark ->
                    ResolvedSavedQuestion.fromBookmark(
                        bookmark = bookmark,
                        cachedEntity = cachedByUid[bookmark.questionId]
                    )
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val offlineBankState: StateFlow<OfflineBankState> = questionRepo.offlineBankState
    val cachedSubjects: StateFlow<List<CachedSubjectEntity>> = questionRepo.observeSubjects()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private var activeQuizObserverJob: Job? = null

    init {
        FeedbackManager.init(application)
        viewModelScope.launch {
            userPreferencesRepo.isSoundEnabled.collect { enabled ->
                FeedbackManager.setSoundEnabled(enabled)
                SoundManager.setSoundEnabled(enabled)
            }
        }
        viewModelScope.launch {
            userPreferencesRepo.isVibrationEnabled.collect { enabled ->
                FeedbackManager.setVibrationEnabled(enabled)
            }
        }
        // Pre-seed local Room offline question bank (and auto-upgrade on bundleVersion bump)
        viewModelScope.launch(Dispatchers.IO) {
            questionRepo.ensureSeeded()
        }
        progressRepo.checkAndSyncDailyStreakOnOpen()
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            userPreferencesRepo.setSoundEnabled(enabled)
        }
        progressRepo.setSoundEnabled(enabled)
        FeedbackManager.setSoundEnabled(enabled)
        SoundManager.setSoundEnabled(enabled)
        if (enabled) {
            FeedbackManager.triggerClick()
        }
    }

    fun setVibrationEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            userPreferencesRepo.setVibrationEnabled(enabled)
        }
        FeedbackManager.setVibrationEnabled(enabled)
        if (enabled) {
            FeedbackManager.vibrateLightClick()
        }
    }

    fun setDailyRemindersEnabled(enabled: Boolean) {
        val appContext = getApplication<Application>()
        viewModelScope.launch(Dispatchers.IO) {
            userPreferencesRepo.setDailyRemindersEnabled(enabled)
            StreakNotificationManager.setDailyReminderEnabled(appContext, enabled)
        }
        if (enabled) {
            FeedbackManager.triggerClick()
        }
    }

    // Dynamic levels computation
    val levels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.progressMap,
        _currentLanguage
    ) { progressMap, lang ->
        ReasoningLevelsRepository.getAllLevels(
            language = lang,
            isUnlockedCheck = { levelNum -> progressRepo.isLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true }
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        ReasoningLevelsRepository.getAllLevels(
            language = _currentLanguage.value,
            isUnlockedCheck = { progressRepo.isLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isLevelPassed(it) }
        )
    )

    // Dynamic Jharkhand GK levels computation
    val jharkhandGkLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.jharkhandGkProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        JharkhandGkLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isJharkhandGkLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        JharkhandGkLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isJharkhandGkLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isJharkhandGkLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    // Dynamic General Studies (GS) levels computation
    val generalStudiesLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.generalStudiesProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        GeneralStudiesLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isGeneralStudiesLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        GeneralStudiesLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isGeneralStudiesLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isGeneralStudiesLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    // Dynamic General Hindi & English (Language Paper) levels computation
    val generalLanguageLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.generalLanguageProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        GeneralLanguageLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isGeneralLanguageLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        GeneralLanguageLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isGeneralLanguageLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isGeneralLanguageLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    // Dynamic Regional / Tribal Language (Paper 2) levels computation
    val regionalLanguageLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.regionalLanguageProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        RegionalLanguageLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isRegionalLanguageLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        RegionalLanguageLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isRegionalLanguageLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isRegionalLanguageLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    // Dynamic Quantitative Aptitude & Mathematics levels computation
    val quantMathLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.quantMathProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        QuantMathLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isQuantMathLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        QuantMathLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isQuantMathLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isQuantMathLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    // Dynamic Computer Knowledge & Information Tech levels computation
    val computerLevels: StateFlow<List<LevelInfo>> = combine(
        progressRepo.computerProgressMap,
        _currentLanguage
    ) { progressMap, lang ->
        ComputerLevelsRepository.getAllLevels(
            isUnlockedCheck = { levelNum -> progressRepo.isComputerLevelUnlocked(levelNum) },
            isCompletedCheck = { levelNum -> progressMap[levelNum]?.isCompleted == true },
            language = lang
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        ComputerLevelsRepository.getAllLevels(
            isUnlockedCheck = { progressRepo.isComputerLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isComputerLevelPassed(it) },
            language = _currentLanguage.value
        )
    )

    private val _toastEvent = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val toastEvent: SharedFlow<String> = _toastEvent.asSharedFlow()

    companion object {
        const val QUIZ_DURATION_SECONDS = 10 * 60 // 10 minutes continuous timer
    }

    private var timerJob: Job? = null
    private val _remainingTimeSeconds = MutableStateFlow(QUIZ_DURATION_SECONDS)
    val remainingTimeSeconds: StateFlow<Int> = _remainingTimeSeconds.asStateFlow()

    private fun startTimer() {
        timerJob?.cancel()
        _remainingTimeSeconds.value = QUIZ_DURATION_SECONDS
        timerJob = viewModelScope.launch {
            while (isActive && _remainingTimeSeconds.value > 0) {
                delay(1000L)
                if (_remainingTimeSeconds.value > 0) {
                    _remainingTimeSeconds.value -= 1
                }
                if (_remainingTimeSeconds.value <= 0) {
                    _toastEvent.tryEmit(AppStrings.timeUpAlert(_currentLanguage.value))
                    submitQuiz()
                    break
                }
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    // Navigation and Language Actions
    fun selectFirstLanguage(lang: String) {
        SoundManager.playTap()
        progressRepo.setLanguage(lang)
        _currentLanguage.value = lang
        viewModelScope.launch {
            userPreferencesRepo.setAppLanguage(lang)
        }
        _screenState.value = ScreenState.Home
    }

    fun changeLanguage(lang: String) {
        FeedbackManager.vibrateLightClick()
        SoundManager.playTap()
        progressRepo.setLanguage(lang)
        _currentLanguage.value = lang
        viewModelScope.launch {
            userPreferencesRepo.setAppLanguage(lang)
        }

        // Seamlessly update active Quiz questions in-place from bilingual Room cache without losing progress or timer
        val currentQuiz = _screenState.value as? ScreenState.Quiz
        if (currentQuiz != null) {
            val hasCachedBilingual = currentQuiz.questions.all { it.hi != null && it.en != null }
            if (hasCachedBilingual) {
                val relocalized = currentQuiz.questions.map { q ->
                    q.copy(
                        questionText = q.getEffectiveText(lang),
                        options = q.getEffectiveOptions(lang),
                        explanation = q.getEffectiveExplanation(lang)
                    )
                }
                _screenState.value = currentQuiz.copy(questions = relocalized)
            } else {
                val subjectId = QuestionRepository.normalizeSubjectId(currentQuiz.subjectCategory)
                viewModelScope.launch {
                    val reloaded = questionRepo.getQuestionsOfflineFirst(subjectId, currentQuiz.levelNumber, lang)
                    val latest = _screenState.value as? ScreenState.Quiz
                    if (reloaded.isNotEmpty() && latest != null && latest.levelNumber == currentQuiz.levelNumber) {
                        _screenState.value = latest.copy(questions = reloaded)
                    }
                }
            }
        }

        // Seamlessly update active DetailedReview questions in-place without losing answers
        val currentReview = _screenState.value as? ScreenState.DetailedReview
        if (currentReview != null) {
            val hasCachedBilingual = currentReview.questions.all { it.hi != null && it.en != null }
            if (hasCachedBilingual) {
                val relocalized = currentReview.questions.map { q ->
                    q.copy(
                        questionText = q.getEffectiveText(lang),
                        options = q.getEffectiveOptions(lang),
                        explanation = q.getEffectiveExplanation(lang)
                    )
                }
                _screenState.value = currentReview.copy(questions = relocalized)
            } else {
                val subjectId = QuestionRepository.normalizeSubjectId(currentReview.subjectCategory)
                viewModelScope.launch {
                    val reloaded = questionRepo.getQuestionsOfflineFirst(subjectId, currentReview.levelNumber, lang)
                    val latest = _screenState.value as? ScreenState.DetailedReview
                    if (reloaded.isNotEmpty() && latest != null && latest.levelNumber == currentReview.levelNumber) {
                        _screenState.value = latest.copy(questions = reloaded)
                    }
                }
            }
        }
    }

    fun openSettings() {
        SoundManager.playTap()
        _screenState.value = ScreenState.Settings
    }

    fun goHome() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.Home
    }

    fun openReasoning(isFromGovtJobs: Boolean = false) {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.ReasoningLevels(isFromGovtJobs = isFromGovtJobs)
    }

    fun openReasoningFromGovtJobs() {
        openReasoning(isFromGovtJobs = true)
    }

    fun openSelectState() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.SelectState
    }

    fun openJharkhandSector() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.JharkhandSector
    }

    fun openGovtJobsSubjects() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.GovtJobsSubjects
    }

    fun openPoliceDefenceSubjects() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.PoliceDefenceSubjects
    }

    fun openTeachingSubjects() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.TeachingSubjects
    }

    fun openMedicalHealthSubjects() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.MedicalHealthSubjects
    }

    fun openTechnicalSubjects() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.TechnicalSubjects
    }

    fun openJharkhandGkLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.JharkhandGkLevels
    }

    fun openGeneralStudiesLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.GeneralStudiesLevels
    }

    fun openGeneralLanguageLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.GeneralLanguageLevels
    }

    fun openRegionalLanguageLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.RegionalLanguageLevels
    }

    fun openQuantMathLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.QuantMathLevels
    }

    fun openComputerLevels() {
        SoundManager.playTap()
        stopTimer()
        _screenState.value = ScreenState.ComputerLevels
    }

    fun startQuiz(levelNumber: Int, subjectCategory: String = "Reasoning") {
        SoundManager.playTap()
        activeQuizObserverJob?.cancel()
        val subjectId = QuestionRepository.normalizeSubjectId(subjectCategory)

        activeQuizObserverJob = viewModelScope.launch {
            val lang = _currentLanguage.value
            val cachedQuestions = questionRepo.getQuestionsOfflineFirst(
                subjectId = subjectId,
                levelNumber = levelNumber,
                language = lang
            )

            if (cachedQuestions.isNotEmpty()) {
                _screenState.value = ScreenState.Quiz(
                    levelNumber = levelNumber,
                    questions = cachedQuestions,
                    currentQuestionIndex = 0,
                    userAnswers = emptyMap(),
                    subjectCategory = subjectCategory
                )
                startTimer()

                // Observe Room SSOT Flow so silent background sync updates reflect seamlessly without losing progress
                questionRepo.observeQuestions(subjectId, levelNumber, lang).collectLatest { updatedFromDb ->
                    val current = _screenState.value as? ScreenState.Quiz ?: return@collectLatest
                    if (current.levelNumber == levelNumber &&
                        current.subjectCategory == subjectCategory &&
                        updatedFromDb.isNotEmpty()
                    ) {
                        val activeLang = _currentLanguage.value
                        val relocalized = updatedFromDb.map { q ->
                            q.copy(
                                questionText = q.getEffectiveText(activeLang),
                                options = q.getEffectiveOptions(activeLang),
                                explanation = q.getEffectiveExplanation(activeLang)
                            )
                        }
                        if (relocalized != current.questions) {
                            _screenState.value = current.copy(questions = relocalized)
                        }
                    }
                }
            }
        }
    }

    fun startJharkhandGkQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "Jharkhand GK")
    }

    fun startGeneralStudiesQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "General Studies")
    }

    fun startGeneralLanguageQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "General Language")
    }

    fun startRegionalLanguageQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "Regional Language")
    }

    fun startQuantMathQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "Quantitative Aptitude")
    }

    fun startComputerQuiz(levelNumber: Int) {
        startQuiz(levelNumber, subjectCategory = "Computer Knowledge")
    }

    /**
     * Launches the universal Quiz engine with all bookmarked (saved) questions in the active language.
     * Supports dynamic HI/EN switching mid-quiz via hydrated bilingual QuestionItems.
     */
    fun startSavedQuestionsQuiz(questionsToPractice: List<ResolvedSavedQuestion> = resolvedSavedQuestions.value) {
        if (questionsToPractice.isEmpty()) return
        SoundManager.playTap()
        activeQuizObserverJob?.cancel()
        val lang = _currentLanguage.value
        val quizItems = questionsToPractice.map { it.toBilingualQuestionItem(lang) }
        _screenState.value = ScreenState.Quiz(
            levelNumber = 0,
            questions = quizItems,
            currentQuestionIndex = 0,
            userAnswers = emptyMap(),
            subjectCategory = "Saved Questions"
        )
        startTimer()
    }

    fun startNextLevel(currentLevel: Int, subjectCategory: String = "Reasoning") {
        SoundManager.playTap()
        val nextLevel = currentLevel + 1
        startQuiz(nextLevel, subjectCategory = subjectCategory)
    }

    /**
     * Option selection only highlights the choice.
     * Auto-advance on tap is removed; user must tap "Next →".
     */
    fun selectAnswer(selectedIndex: Int) {
        FeedbackManager.triggerOptionSelected()
        val current = _screenState.value as? ScreenState.Quiz ?: return
        val updatedAnswers = current.userAnswers.toMutableMap()
        updatedAnswers[current.currentQuestionIndex] = selectedIndex
        _screenState.value = current.copy(userAnswers = updatedAnswers)
    }

    /**
     * Skips the current question. Advances to the next question,
     * or submits if on the last question.
     */
    fun skipQuestion() {
        SoundManager.playTap()
        val current = _screenState.value as? ScreenState.Quiz ?: return
        val updatedAnswers = current.userAnswers.toMutableMap()
        updatedAnswers.remove(current.currentQuestionIndex)

        if (current.currentQuestionIndex < current.questions.size - 1) {
            _screenState.value = current.copy(
                userAnswers = updatedAnswers,
                currentQuestionIndex = current.currentQuestionIndex + 1
            )
        } else {
            _screenState.value = current.copy(userAnswers = updatedAnswers)
            submitQuiz()
        }
    }

    /**
     * Advances to the next question or submits if on the last question.
     */
    fun nextQuestion() {
        val current = _screenState.value as? ScreenState.Quiz ?: return
        val selectedOption = current.userAnswers[current.currentQuestionIndex]
        if (selectedOption == null) {
            val alertMessage = AppStrings.selectOptionAlert(_currentLanguage.value)
            _toastEvent.tryEmit(alertMessage)
            return
        }
        SoundManager.playTap()
        if (current.currentQuestionIndex == current.questions.size - 1) {
            submitQuiz()
            return
        }
        _screenState.value = current.copy(
            currentQuestionIndex = current.currentQuestionIndex + 1
        )
    }

    /**
     * Goes to the previous question in the quiz.
     */
    fun previousQuestion() {
        SoundManager.playTap()
        val current = _screenState.value as? ScreenState.Quiz ?: return
        if (current.currentQuestionIndex > 0) {
            _screenState.value = current.copy(
                currentQuestionIndex = current.currentQuestionIndex - 1
            )
        }
    }

    /**
     * Submits the quiz, calculates score and points (+3 per correct answer),
     * unlocks Level (N+1) only if score >= 5, updates daily streak, and transitions to Result.
     */
    fun submitQuiz() {
        val current = _screenState.value as? ScreenState.Quiz ?: return
        val timeTaken = (QUIZ_DURATION_SECONDS - _remainingTimeSeconds.value).coerceAtLeast(0)
        stopTimer()

        var calculatedScore = 0
        current.questions.forEachIndexed { index, question ->
            if (current.userAnswers[index] == question.correctOptionIndex) {
                calculatedScore++
            }
        }

        val total = current.questions.size
        val pointsEarned = calculatedScore * ReasoningLevelsRepository.POINTS_PER_CORRECT_ANSWER
        val isSavedRevision = current.subjectCategory == "Saved Questions"
        val isPassed = if (isSavedRevision) {
            total > 0 && calculatedScore * 2 >= total
        } else {
            calculatedScore >= ReasoningLevelsRepository.PASS_MARK_THRESHOLD
        }

        val resolvedSubjectId = when (current.subjectCategory) {
            "Saved Questions" -> "saved_questions"
            "Jharkhand GK" -> "jharkhand_gk"
            "General Studies" -> "general_studies"
            "General Language" -> "general_language"
            "Regional Language" -> "regional_language"
            "Quantitative Aptitude" -> "quant_maths"
            "Computer Knowledge" -> "computer_it"
            else -> "reasoning"
        }

        // Persist attempt locally and increment daily streak if 15 pts reached
        when (current.subjectCategory) {
            "Saved Questions" -> {
                progressRepo.recordRevisionAttempt(score = calculatedScore)
            }
            "Jharkhand GK" -> {
                progressRepo.saveJharkhandGkAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            "General Studies" -> {
                progressRepo.saveGeneralStudiesAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            "General Language" -> {
                progressRepo.saveGeneralLanguageAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            "Regional Language" -> {
                progressRepo.saveRegionalLanguageAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            "Quantitative Aptitude" -> {
                progressRepo.saveQuantMathAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            "Computer Knowledge" -> {
                progressRepo.saveComputerAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
            else -> {
                progressRepo.saveLevelAttempt(
                    levelNumber = current.levelNumber,
                    score = calculatedScore,
                    isPassed = isPassed
                )
            }
        }

        val totalAccumulatedPoints = progressRepo.getTotalPoints()
        val nextLevel = current.levelNumber + 1
        val hasNext = when (current.subjectCategory) {
            "Saved Questions" -> false
            "Jharkhand GK" -> JharkhandGkLevelsRepository.hasNextLevel(current.levelNumber)
            "General Studies" -> GeneralStudiesLevelsRepository.hasNextLevel(current.levelNumber)
            "General Language" -> GeneralLanguageLevelsRepository.hasNextLevel(current.levelNumber)
            "Regional Language" -> RegionalLanguageLevelsRepository.hasNextLevel(current.levelNumber)
            "Quantitative Aptitude" -> QuantMathLevelsRepository.hasNextLevel(current.levelNumber)
            "Computer Knowledge" -> ComputerLevelsRepository.hasNextLevel(current.levelNumber)
            else -> ReasoningLevelsRepository.hasNextLevel(current.levelNumber, _currentLanguage.value)
        }
        val isNextLevelUnlocked = if (hasNext) {
            when (current.subjectCategory) {
                "Jharkhand GK" -> progressRepo.isJharkhandGkLevelUnlocked(nextLevel)
                "General Studies" -> progressRepo.isGeneralStudiesLevelUnlocked(nextLevel)
                "General Language" -> progressRepo.isGeneralLanguageLevelUnlocked(nextLevel)
                "Regional Language" -> progressRepo.isRegionalLanguageLevelUnlocked(nextLevel)
                "Quantitative Aptitude" -> progressRepo.isQuantMathLevelUnlocked(nextLevel)
                "Computer Knowledge" -> progressRepo.isComputerLevelUnlocked(nextLevel)
                else -> progressRepo.isLevelUnlocked(nextLevel)
            }
        } else false

        _screenState.value = ScreenState.Result(
            levelNumber = current.levelNumber,
            score = calculatedScore,
            totalQuestions = total,
            pointsEarned = pointsEarned,
            totalAccumulatedPoints = totalAccumulatedPoints,
            isNextLevelUnlocked = isNextLevelUnlocked,
            isPassed = isPassed,
            hasNextLevel = hasNext,
            questions = current.questions,
            userAnswers = current.userAnswers,
            subjectCategory = current.subjectCategory,
            subjectId = resolvedSubjectId,
            timeTakenSeconds = timeTaken
        )
    }

    fun openDetailedReview() {
        SoundManager.playTap()
        val current = _screenState.value as? ScreenState.Result ?: return
        _screenState.value = ScreenState.DetailedReview(
            levelNumber = current.levelNumber,
            questions = current.questions,
            userAnswers = current.userAnswers,
            subjectCategory = current.subjectCategory,
            subjectId = current.subjectId
        )
    }

    fun backFromDetailedReview() {
        SoundManager.playTap()
        val current = _screenState.value as? ScreenState.DetailedReview ?: return
        // Return to result screen
        var calculatedScore = 0
        current.questions.forEachIndexed { index, question ->
            if (current.userAnswers[index] == question.correctOptionIndex) {
                calculatedScore++
            }
        }
        val isSavedRevision = current.subjectCategory == "Saved Questions"
        val isPassed = if (isSavedRevision) {
            current.questions.isNotEmpty() && calculatedScore * 2 >= current.questions.size
        } else {
            calculatedScore >= ReasoningLevelsRepository.PASS_MARK_THRESHOLD
        }
        val hasNext = when (current.subjectCategory) {
            "Saved Questions" -> false
            "Jharkhand GK" -> JharkhandGkLevelsRepository.hasNextLevel(current.levelNumber)
            "General Studies" -> GeneralStudiesLevelsRepository.hasNextLevel(current.levelNumber)
            "General Language" -> GeneralLanguageLevelsRepository.hasNextLevel(current.levelNumber)
            "Regional Language" -> RegionalLanguageLevelsRepository.hasNextLevel(current.levelNumber)
            "Quantitative Aptitude" -> QuantMathLevelsRepository.hasNextLevel(current.levelNumber)
            "Computer Knowledge" -> ComputerLevelsRepository.hasNextLevel(current.levelNumber)
            else -> ReasoningLevelsRepository.hasNextLevel(current.levelNumber, _currentLanguage.value)
        }
        val isNextUnlocked = if (hasNext) {
            when (current.subjectCategory) {
                "Jharkhand GK" -> progressRepo.isJharkhandGkLevelUnlocked(current.levelNumber + 1)
                "General Studies" -> progressRepo.isGeneralStudiesLevelUnlocked(current.levelNumber + 1)
                "General Language" -> progressRepo.isGeneralLanguageLevelUnlocked(current.levelNumber + 1)
                "Regional Language" -> progressRepo.isRegionalLanguageLevelUnlocked(current.levelNumber + 1)
                "Quantitative Aptitude" -> progressRepo.isQuantMathLevelUnlocked(current.levelNumber + 1)
                "Computer Knowledge" -> progressRepo.isComputerLevelUnlocked(current.levelNumber + 1)
                else -> progressRepo.isLevelUnlocked(current.levelNumber + 1)
            }
        } else false

        _screenState.value = ScreenState.Result(
            levelNumber = current.levelNumber,
            score = calculatedScore,
            totalQuestions = current.questions.size,
            pointsEarned = calculatedScore * ReasoningLevelsRepository.POINTS_PER_CORRECT_ANSWER,
            totalAccumulatedPoints = progressRepo.getTotalPoints(),
            isNextLevelUnlocked = isNextUnlocked,
            isPassed = isPassed,
            hasNextLevel = hasNext,
            questions = current.questions,
            userAnswers = current.userAnswers,
            subjectCategory = current.subjectCategory,
            subjectId = current.subjectId,
            timeTakenSeconds = 0
        )
    }

    fun retryQuiz() {
        SoundManager.playTap()
        when (val current = _screenState.value) {
            is ScreenState.Result -> {
                if (current.subjectCategory == "Saved Questions") {
                    startSavedQuestionsQuiz()
                } else {
                    startQuiz(current.levelNumber, subjectCategory = current.subjectCategory)
                }
            }
            is ScreenState.DetailedReview -> {
                if (current.subjectCategory == "Saved Questions") {
                    startSavedQuestionsQuiz()
                } else {
                    startQuiz(current.levelNumber, subjectCategory = current.subjectCategory)
                }
            }
            else -> {}
        }
    }

    fun getLevels(): List<LevelInfo> {
        return ReasoningLevelsRepository.getAllLevels(
            language = _currentLanguage.value,
            isUnlockedCheck = { progressRepo.isLevelUnlocked(it) },
            isCompletedCheck = { progressRepo.isLevelPassed(it) }
        )
    }

    fun setRemainingTimeForTesting(seconds: Int) {
        _remainingTimeSeconds.value = seconds
        if (seconds <= 0) {
            submitQuiz()
        }
    }

    fun openSavedQuestions() {
        SoundManager.playTap()
        _screenState.value = ScreenState.SavedQuestions
    }

    fun isQuestionBookmarked(questionId: String): Flow<Boolean> {
        return bookmarkRepo.isBookmarked(questionId)
    }

    suspend fun toggleBookmark(
        questionId: String,
        question: QuestionItem,
        subjectId: String = "reasoning",
        subjectTitle: String = "Mental Ability & Reasoning"
    ): Boolean {
        return bookmarkRepo.toggleBookmark(questionId, question, subjectId, subjectTitle)
    }

    fun removeBookmark(questionId: String) {
        viewModelScope.launch {
            bookmarkRepo.removeBookmark(questionId)
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
        FeedbackManager.release()
    }
}
