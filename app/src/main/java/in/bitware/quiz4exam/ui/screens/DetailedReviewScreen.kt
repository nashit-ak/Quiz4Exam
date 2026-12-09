package `in`.bitware.quiz4exam.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.bitware.quiz4exam.data.repository.BookmarkRepository
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.data.model.Question
import `in`.bitware.quiz4exam.ui.components.LanguageTogglePill
import `in`.bitware.quiz4exam.ui.components.StreakBadge
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppConstants
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Universal Detailed Question Review Screen:
 * - Displays all 10 questions in a scrolling list.
 * - Question UID, Question body, and All 4 options.
 * - Highlight User Selected Answer: Green if correct, Red if incorrect.
 * - Highlight Correct Answer in Green if the user picked the wrong one.
 * - Explanation text box if available in QuestionItem data.
 * - Flag / Report Issue Icon on each question in review wired to bitware.in@gmail.com with subject:
 *   "[Question Issue Report] - Subject: {subjectTitle} | Level: {levelNumber} | UID: {questionUID}"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailedReviewScreen(
    currentLanguage: String,
    levelNumber: Int,
    questions: List<Question>,
    userAnswers: Map<Int, Int>,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    categoryName: String? = null,
    subjectId: String = "reasoning",
    onBackToResult: () -> Unit,
    onOpenSettings: () -> Unit,
    onToggleLanguage: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val theme = SubjectThemeConfig.getThemeForSubject(subjectId)
    val isHi = currentLanguage == "hi"

    var reportingQuestion by remember { mutableStateOf<Question?>(null) }
    var selectedReportOption by remember { mutableStateOf<String?>("Wrong Answer / Options") }
    var reportCommentText by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()
    val bookmarkRepo = remember { BookmarkRepository.getInstance(context) }
    val bookmarkedQuestions by bookmarkRepo.getAllBookmarkedQuestions()
        .collectAsStateWithLifecycle(initialValue = emptyList())
    val bookmarkedUids = remember(bookmarkedQuestions) {
        bookmarkedQuestions.map { it.questionId }.toSet()
    }

    val displaySubjectTitle = when (subjectId) {
        "jharkhand_gk" -> if (isHi) "झारखंड सामान्य ज्ञान" else "Jharkhand GK"
        "general_studies" -> if (isHi) "सामान्य अध्ययन" else "General Studies"
        "general_language" -> if (isHi) "सामान्य हिंदी एवं अंग्रेजी" else "General Hindi & English"
        "regional_language" -> if (isHi) "क्षेत्रीय एवं जनजातीय भाषा" else "Regional / Tribal Language"
        "quant_maths" -> if (isHi) "मात्रात्मक अभियोग्यता" else "Quantitative Aptitude"
        "computer_it" -> if (isHi) "कंप्यूटर ज्ञान" else "Computer Knowledge & IT"
        else -> categoryName ?: (if (isHi) "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning")
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = displaySubjectTitle,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.sp
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = if (isHi) "स्तर $levelNumber विस्तृत समीक्षा" else "Level $levelNumber Detailed Review",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 12.sp
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            SoundManager.playTap()
                            onBackToResult()
                        },
                        modifier = Modifier.testTag("review_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Result",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    if (onToggleLanguage != null) {
                        LanguageTogglePill(
                            currentLanguage = currentLanguage,
                            onLanguageChange = onToggleLanguage
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    StreakBadge(
                        streakDays = currentStreak,
                        todayPoints = todayPoints,
                        targetPoints = dailyTarget
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    IconButton(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = theme.primaryColor,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        containerColor = OffWhiteBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = theme.containerColor,
                    border = BorderStroke(1.dp, theme.primaryColor.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(width = 4.dp, height = 20.dp)
                                    .background(theme.primaryColor, RoundedCornerShape(2.dp))
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHi) "प्रश्नोत्तरी उत्तर समीक्षा" else "Question Review & Explanations",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = theme.primaryColor,
                                    fontSize = 15.sp
                                )
                            )
                        }

                        val correctCount = questions.indices.count { idx ->
                            userAnswers[idx] == questions[idx].correctOptionIndex
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White
                        ) {
                            Text(
                                text = "$correctCount / ${questions.size} ${if (isHi) "सही" else "Correct"}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = theme.primaryColor,
                                    fontSize = 12.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            itemsIndexed(questions, key = { index, _ -> index }) { index, q ->
                val userAnswerIndex = userAnswers[index]
                val isCorrect = userAnswerIndex == q.correctOptionIndex
                val isSkipped = userAnswerIndex == null

                val cardBorderColor = when {
                    isCorrect -> Color(0xFF86EFAC)
                    isSkipped -> Color(0xFFCBD5E1)
                    else -> Color(0xFFFCA5A5)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("review_item_$index"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                    border = BorderStroke(1.5.dp, cardBorderColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // 1. Top Row: Constrained Question UID on left, Status Badge & non-overlapping Action Buttons on right
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "UID: ${q.effectiveUid}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF94A3B8),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.5.sp
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp)
                                    .testTag("question_uid_${q.effectiveUid}")
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                // Status Pill Badge
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = when {
                                        isCorrect -> Color(0xFFDCFCE7)
                                        isSkipped -> Color(0xFFF1F5F9)
                                        else -> Color(0xFFFEE2E2)
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            isCorrect -> Color(0xFF86EFAC)
                                            isSkipped -> Color(0xFFCBD5E1)
                                            else -> Color(0xFFFCA5A5)
                                        }
                                    )
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Icon(
                                            imageVector = when {
                                                isCorrect -> Icons.Default.Check
                                                isSkipped -> Icons.Default.HourglassEmpty
                                                else -> Icons.Default.Close
                                            },
                                            contentDescription = null,
                                            tint = when {
                                                isCorrect -> Color(0xFF15803D)
                                                isSkipped -> Color(0xFF475569)
                                                else -> Color(0xFFB91C1C)
                                            },
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = when {
                                                isCorrect -> if (isHi) "सही (+3)" else "Correct (+3)"
                                                isSkipped -> if (isHi) "छोड़ा गया" else "Skipped"
                                                else -> if (isHi) "गलत (0)" else "Wrong (0)"
                                            },
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = when {
                                                    isCorrect -> Color(0xFF15803D)
                                                    isSkipped -> Color(0xFF475569)
                                                    else -> Color(0xFFB91C1C)
                                                },
                                                fontSize = 11.sp
                                            )
                                        )
                                    }
                                }

                                val isBookmarked = bookmarkedUids.contains(q.effectiveUid)
                                val actionShape = RoundedCornerShape(10.dp)

                                // Bookmark Question Button: non-overlapping 36.dp rounded-square target
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(actionShape)
                                        .background(
                                            if (isBookmarked) theme.primaryColor.copy(alpha = 0.14f)
                                            else Color(0xFFF3F4F6)
                                        )
                                        .border(
                                            BorderStroke(
                                                1.dp,
                                                if (isBookmarked) theme.primaryColor.copy(alpha = 0.45f)
                                                else Color(0xFFE5E7EB)
                                            ),
                                            actionShape
                                        )
                                        .clickable(
                                            role = Role.Button,
                                            onClickLabel = if (isBookmarked) "Remove Bookmark" else "Bookmark Question"
                                        ) {
                                            SoundManager.playTap()
                                            scope.launch {
                                                val nowSaved = bookmarkRepo.toggleBookmark(
                                                    questionId = q.effectiveUid,
                                                    question = q,
                                                    subjectId = subjectId,
                                                    subjectTitle = displaySubjectTitle
                                                )
                                                val toastMsg = if (nowSaved) {
                                                    AppStrings.questionBookmarkedToast(currentLanguage)
                                                } else {
                                                    AppStrings.bookmarkRemovedToast(currentLanguage)
                                                }
                                                Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                        .testTag("review_bookmark_btn_$index"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                        contentDescription = if (isBookmarked) "Bookmarked" else "Bookmark Question",
                                        tint = if (isBookmarked) theme.primaryColor else Color(0xFF64748B),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }

                                // Report Flag Button: non-overlapping 36.dp rounded-square neutral surface
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(actionShape)
                                        .background(Color(0xFFF3F4F6))
                                        .border(BorderStroke(1.dp, Color(0xFFE5E7EB)), actionShape)
                                        .clickable(
                                            role = Role.Button,
                                            onClickLabel = AppStrings.reportQuestion(currentLanguage)
                                        ) {
                                            SoundManager.playTap()
                                            reportingQuestion = q
                                            selectedReportOption = "Wrong Answer / Options"
                                            reportCommentText = ""
                                        }
                                        .testTag("report_issue_btn_$index"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Flag,
                                        contentDescription = AppStrings.reportQuestion(currentLanguage),
                                        tint = Color(0xFF64748B),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        // 2. Question Body Text
                        val qNumPrefix = if (isHi) "प्रश्न ${index + 1}: " else "Q${index + 1}: "
                        Text(
                            text = "$qNumPrefix${q.getEffectiveText(currentLanguage)}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimaryNavy,
                                fontSize = 16.sp,
                                lineHeight = 23.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // 3. All 4 Options with high-contrast highlighting
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val effectiveOptions = q.getEffectiveOptions(currentLanguage)
                            effectiveOptions.forEachIndexed { optIndex, optText ->
                                val optionLetter = q.getOptionLetter(optIndex)
                                val isUserSelected = (userAnswerIndex == optIndex)
                                val isCorrectOption = (optIndex == q.correctOptionIndex)

                                val optBgColor = when {
                                    isUserSelected && isCorrectOption -> Color(0xFFDCFCE7) // User picked correct
                                    isUserSelected && !isCorrectOption -> Color(0xFFFEE2E2) // User picked wrong
                                    !isUserSelected && isCorrectOption && !isCorrect -> Color(0xFFF0FDF4) // Correct answer reveal
                                    else -> Color(0xFFF8FAFC) // Neutral
                                }

                                val optBorderColor = when {
                                    isUserSelected && isCorrectOption -> Color(0xFF16A34A)
                                    isUserSelected && !isCorrectOption -> Color(0xFFDC2626)
                                    !isUserSelected && isCorrectOption && !isCorrect -> Color(0xFF22C55E)
                                    else -> Color(0xFFE2E8F0)
                                }

                                val badgeBgColor = when {
                                    isUserSelected && isCorrectOption -> Color(0xFF16A34A)
                                    isUserSelected && !isCorrectOption -> Color(0xFFDC2626)
                                    !isUserSelected && isCorrectOption && !isCorrect -> Color(0xFF22C55E)
                                    else -> Color(0xFFE2E8F0)
                                }

                                val badgeTextColor = when {
                                    (isUserSelected && isCorrectOption) || (isUserSelected && !isCorrectOption) || (!isUserSelected && isCorrectOption && !isCorrect) -> Color.White
                                    else -> Color(0xFF475569)
                                }

                                val optTextColor = when {
                                    isUserSelected && isCorrectOption -> Color(0xFF14532D)
                                    isUserSelected && !isCorrectOption -> Color(0xFF7F1D1D)
                                    !isUserSelected && isCorrectOption && !isCorrect -> Color(0xFF15803D)
                                    else -> Color(0xFF334155)
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(10.dp),
                                    color = optBgColor,
                                    border = BorderStroke(1.2.dp, optBorderColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Option Letter Badge (A, B, C, D)
                                        Box(
                                            modifier = Modifier
                                                .size(26.dp)
                                                .background(badgeBgColor, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (isUserSelected && isCorrectOption) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = null,
                                                    tint = Color.White,
                                                    modifier = Modifier.size(15.dp)
                                                )
                                            } else if (isUserSelected && !isCorrectOption) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = null,
                                                    tint = Color.White,
                                                    modifier = Modifier.size(15.dp)
                                                )
                                            } else if (!isUserSelected && isCorrectOption && !isCorrect) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = null,
                                                    tint = Color.White,
                                                    modifier = Modifier.size(15.dp)
                                                )
                                            } else {
                                                Text(
                                                    text = optionLetter,
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        color = badgeTextColor,
                                                        fontSize = 12.sp
                                                    )
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(10.dp))

                                        // Option Text
                                        Text(
                                            text = optText,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontWeight = if (isUserSelected || isCorrectOption) FontWeight.Bold else FontWeight.Normal,
                                                color = optTextColor,
                                                fontSize = 14.sp
                                            ),
                                            modifier = Modifier.weight(1f)
                                        )

                                        // Tag / Indicator Label on Right
                                        if (isUserSelected && isCorrectOption) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = Color(0xFF16A34A)
                                            ) {
                                                Text(
                                                    text = if (isHi) "आपका उत्तर ✓" else "Your Answer ✓",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 10.sp
                                                    ),
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        } else if (isUserSelected && !isCorrectOption) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = Color(0xFFDC2626)
                                            ) {
                                                Text(
                                                    text = if (isHi) "आपका उत्तर ✗" else "Your Answer ✗",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 10.sp
                                                    ),
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        } else if (!isUserSelected && isCorrectOption && !isCorrect) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = Color(0xFF15803D)
                                            ) {
                                                Text(
                                                    text = if (isHi) "सही उत्तर ✓" else "Correct Answer ✓",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 10.sp
                                                    ),
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // 4. Explanation Box (if available in QuestionItem data)
                        val explanation = q.getEffectiveExplanation(currentLanguage)
                        if (explanation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFFF1F5F9),
                                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Lightbulb,
                                            contentDescription = null,
                                            tint = theme.primaryColor,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (isHi) "व्याख्या" else "Explanation",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = theme.primaryColor,
                                                fontSize = 12.sp
                                            )
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = explanation,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = TextPrimaryNavy,
                                            fontSize = 13.sp,
                                            lineHeight = 19.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Flag / Report Issue Modal Dialog
    reportingQuestion?.let { questionToReport ->
        val reportOptions = listOf(
            "Wrong Answer / Options",
            "Spelling or Grammar Error",
            "Translation Inaccurate",
            "Other Question Issue"
        )

        AlertDialog(
            onDismissRequest = { reportingQuestion = null },
            title = {
                Text(
                    text = if (isHi) "प्रश्न रिपोर्ट करें (UID: ${questionToReport.effectiveUid})" else "Report Question Issue",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimaryNavy
                    )
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isHi) "समस्या का प्रकार चुनें:" else "Select the issue type:",
                        style = MaterialTheme.typography.labelMedium.copy(color = TextSecondaryMuted)
                    )

                    reportOptions.forEach { opt ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedReportOption = opt }
                                .padding(vertical = 4.dp)
                        ) {
                            RadioButton(
                                selected = (selectedReportOption == opt),
                                onClick = { selectedReportOption = opt },
                                colors = RadioButtonDefaults.colors(selectedColor = theme.primaryColor)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextPrimaryNavy)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    OutlinedTextField(
                        value = reportCommentText,
                        onValueChange = { reportCommentText = it },
                        label = { Text(if (isHi) "अतिरिक्त टिप्पणी (वैकल्पिक)" else "Additional comments (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = theme.primaryColor,
                            focusedLabelColor = theme.primaryColor
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val issueType = selectedReportOption ?: "Other Question Issue"
                        val optionalUserComment = reportCommentText.trim()
                        val questionUid = questionToReport.effectiveUid
                        val resolvedSubjectTitle = displaySubjectTitle

                        AppConstants.sendQuestionIssueReport(
                            context = context,
                            subjectName = resolvedSubjectTitle,
                            levelNumber = levelNumber,
                            questionUID = questionUid,
                            questionText = questionToReport.questionText,
                            selectedIssueType = issueType,
                            optionalUserComment = optionalUserComment
                        )

                        Toast.makeText(
                            context,
                            if (isHi) "रिपोर्ट ईमेल तैयार किया गया (bitware.in@gmail.com)" else "Opening email to bitware.in@gmail.com",
                            Toast.LENGTH_SHORT
                        ).show()

                        reportingQuestion = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = theme.primaryColor)
                ) {
                    Text(if (isHi) "भेजें" else "Submit Report")
                }
            },
            dismissButton = {
                TextButton(onClick = { reportingQuestion = null }) {
                    Text(if (isHi) "रद्द करें" else "Cancel", color = TextSecondaryMuted)
                }
            }
        )
    }
}
