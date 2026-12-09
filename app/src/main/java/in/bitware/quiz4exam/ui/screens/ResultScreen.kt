package `in`.bitware.quiz4exam.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.data.model.Question
import `in`.bitware.quiz4exam.ui.components.CrackersCelebrationEffect
import `in`.bitware.quiz4exam.ui.components.StreakBadge
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.FeedbackManager
import `in`.bitware.quiz4exam.util.SoundManager
import java.util.Locale

/**
 * Universal Scorecard / Result Screen strictly implementing the specifications:
 * - Header: Dynamic Subject Theme Color background, Subject Name & Level indicator.
 * - Result Card: Score badge ("8 / 10 Correct"), Accuracy percentage, Completion time taken,
 *   and Pass/Fail status banner ("Level Passed! Level 2 Unlocked 🎉" vs "Needs Practice").
 * - Action Buttons: "Review Answers", "Reattempt Quiz", and "Next Level" (enabled only if passed).
 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    currentLanguage: String,
    levelNumber: Int,
    score: Int,
    totalQuestions: Int = 10,
    pointsEarned: Int = score * 3,
    totalAccumulatedPoints: Int = 0,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    categoryName: String? = null,
    subjectId: String = "reasoning",
    timeTakenSeconds: Int = 0,
    isNextLevelUnlocked: Boolean = false,
    isPassed: Boolean = false,
    hasNextLevel: Boolean = true,
    questions: List<Question> = emptyList(),
    userAnswers: Map<Int, Int> = emptyMap(),
    onNextLevel: () -> Unit,
    onRetry: () -> Unit,
    onOpenDetailedReview: () -> Unit,
    onBackToLevels: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = SubjectThemeConfig.getThemeForSubject(subjectId)
    val isHi = currentLanguage == "hi"



    val displaySubjectTitle = when (subjectId) {
        "jharkhand_gk" -> if (isHi) "झारखंड सामान्य ज्ञान (Jharkhand GK)" else "Jharkhand General Knowledge (Jharkhand GK)"
        "general_studies" -> if (isHi) "सामान्य अध्ययन (GS)" else "General Studies (GS)"
        "general_language" -> if (isHi) "सामान्य हिंदी एवं अंग्रेजी" else "General Hindi & English (Language Paper)"
        "regional_language" -> if (isHi) "क्षेत्रीय / जनजातीय भाषा" else "Regional / Tribal Language (Paper 2)"
        "quant_maths" -> if (isHi) "मात्रात्मक अभियोग्यता एवं गणित" else "Quantitative Aptitude & Mathematics"
        "computer_it" -> if (isHi) "कंप्यूटर ज्ञान एवं सूचना प्रौद्योगिकी" else "Computer Knowledge & IT"
        else -> categoryName ?: (if (isHi) "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning")
    }

    val timeFormatted = remember(timeTakenSeconds) {
        val minutes = timeTakenSeconds / 60
        val seconds = timeTakenSeconds % 60
        String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
    }

    val accuracyPercentage = remember(score, totalQuestions) {
        val total = totalQuestions.coerceAtLeast(1)
        (score * 100) / total
    }

    // Trigger level_clear chime + celebratory double vibration if passed, or soft buzzer/error vibration if failed
    LaunchedEffect(isPassed) {
        if (isPassed) {
            FeedbackManager.triggerLevelClear()
        } else {
            FeedbackManager.triggerWrong()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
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
                                text = if (levelNumber <= 0 || subjectId == "saved_questions") {
                                    AppStrings.savedRevisionCompleted(currentLanguage)
                                } else {
                                    if (isHi) "स्तर $levelNumber पूर्ण" else "Level $levelNumber Completed"
                                },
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
                                onBackToLevels()
                            },
                            modifier = Modifier.testTag("result_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Levels",
                                tint = Color.White
                            )
                        }
                    },
                    actions = {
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Banner Card with Subject Accent
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("result_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                    border = BorderStroke(1.5.dp, if (isPassed) Color(0xFFFFD700) else Color(0xFFFCA5A5)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Badge Icon (Trophy if passed, Practice icon if failed)
                        if (isPassed) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(Color(0xFFFFD700), Color(0xFFFF9100))
                                        ),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = "Trophy",
                                    tint = Color.White,
                                    modifier = Modifier.size(44.dp)
                                )
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(Color(0xFFEF5350), Color(0xFFC62828))
                                        ),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Needs Practice",
                                    tint = Color.White,
                                    modifier = Modifier.size(44.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Title
                        Text(
                            text = if (isPassed) {
                                if (isHi) "शानदार प्रदर्शन! स्तर उत्तीर्ण 🎉" else "Level Completed Successfully! 🎉"
                            } else {
                                if (isHi) "स्तर अधूरा — पुनः प्रयास करें" else "Level Incomplete — Needs Practice"
                            },
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isPassed) TextPrimaryNavy else Color(0xFFC62828),
                                fontSize = 21.sp
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.testTag("result_completed_title")
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Subject & Level Indicator tag
                        val isSavedRevision = levelNumber <= 0 || subjectId == "saved_questions"
                        Text(
                            text = if (isSavedRevision) {
                                "$displaySubjectTitle • ${AppStrings.savedQuestionsSubtitle(currentLanguage)}"
                            } else {
                                "$displaySubjectTitle • ${AppStrings.levelText(currentLanguage)} $levelNumber"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = theme.primaryColor,
                                fontSize = 13.sp
                            ),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Pass/Fail status banner
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isPassed) Color(0xFFDCFCE7) else Color(0xFFFEF2F2),
                            border = BorderStroke(1.dp, if (isPassed) Color(0xFF86EFAC) else Color(0xFFFECACA)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("result_modal_status_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isPassed) Icons.Default.LockOpen else Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = if (isPassed) Color(0xFF15803D) else Color(0xFFB91C1C),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = if (isSavedRevision) {
                                        if (isPassed) {
                                            AppStrings.savedRevisionBannerPassed(currentLanguage)
                                        } else {
                                            AppStrings.savedRevisionBannerRetry(currentLanguage)
                                        }
                                    } else if (isPassed) {
                                        if (hasNextLevel) {
                                            if (isHi) "स्तर उत्तीर्ण! स्तर ${levelNumber + 1} अनलॉक हो गया 🎉" else "Level Passed! Level ${levelNumber + 1} Unlocked 🎉"
                                        } else {
                                            if (isHi) "बधाई! सभी स्तर सफलतापूर्वक पूर्ण हुए! 🏆" else "Level Passed! All Levels Mastered! 🏆"
                                        }
                                    } else {
                                        if (isHi) "अगला स्तर खोलने के लिए 5/10 सही करें (पुनः प्रयास करें)" else "Try Again to Unlock Next Level (Need 5/10 to pass)"
                                    },
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isPassed) Color(0xFF15803D) else Color(0xFFB91C1C),
                                        fontSize = 13.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        // Score & Metrics Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // 1. Score Badge ("8 / 10 Correct")
                            Surface(
                                modifier = Modifier.weight(1f),
                                color = if (isPassed) Color(0xFFF0FDF4) else Color(0xFFFEF2F2),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (isPassed) Color(0xFFBBF7D0) else Color(0xFFFECACA))
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "$score / $totalQuestions",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (isPassed) Color(0xFF15803D) else Color(0xFFB91C1C),
                                            fontSize = 18.sp
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = if (isHi) "सही उत्तर" else "Correct",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = TextSecondaryMuted,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }

                            // 2. Accuracy Percentage
                            Surface(
                                modifier = Modifier.weight(1f),
                                color = theme.containerColor,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, theme.primaryColor.copy(alpha = 0.3f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "$accuracyPercentage%",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = theme.primaryColor,
                                            fontSize = 18.sp
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = if (isHi) "सटीकता" else "Accuracy",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = TextSecondaryMuted,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }

                            // 3. Time Taken
                            Surface(
                                modifier = Modifier.weight(1f),
                                color = Color(0xFFF8FAFC),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = timeFormatted,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = TextPrimaryNavy,
                                            fontSize = 18.sp
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = if (isHi) "समय" else "Time Taken",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = TextSecondaryMuted,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Points earned highlight badge
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFFFBEB),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Color(0xFFFDE68A))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isHi) "इस स्तर से अर्जित अंक" else "Points Earned in Level",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF92400E),
                                        fontSize = 12.sp
                                    )
                                )
                                Text(
                                    text = "+$pointsEarned Points",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFB45309),
                                        fontSize = 14.sp
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ACTION BUTTONS SECTION
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // 1. Primary Action: "Next Level" (if passed & hasNext) or "Reattempt Quiz" (if failed)
                    if (isPassed && isNextLevelUnlocked && hasNextLevel) {
                        Button(
                            onClick = {
                                FeedbackManager.triggerClick()
                                onNextLevel()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = theme.primaryColor),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("result_dialog_next_level_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (isHi) "अगला स्तर (स्तर ${levelNumber + 1}) खेलें" else "Next Level (Level ${levelNumber + 1})",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    } else if (!isPassed) {
                        Button(
                            onClick = {
                                FeedbackManager.triggerClick()
                                onRetry()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = theme.primaryColor),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("fail_try_again_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isHi) "पुनः प्रयास करें (Reattempt Quiz)" else "Reattempt Quiz",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                )
                            }
                        }
                    }

                    // 2. "Review Answers" (Opens Detailed Question Review)
                    OutlinedButton(
                        onClick = {
                            FeedbackManager.triggerClick()
                            onOpenDetailedReview()
                        },
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, theme.primaryColor),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = theme.primaryColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("result_dialog_review_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Visibility,
                                contentDescription = null,
                                tint = theme.primaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHi) "उत्तरों की समीक्षा करें (Review Answers)" else "Review Answers",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = theme.primaryColor,
                                    fontSize = 15.sp
                                )
                            )
                        }
                    }

                    // 3. Secondary Reattempt Quiz (when already passed) or Back to Level List
                    if (isPassed) {
                        OutlinedButton(
                            onClick = {
                                FeedbackManager.triggerClick()
                                onRetry()
                            },
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("reattempt_quiz_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = TextSecondaryMuted,
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHi) "वर्तमान स्तर पुनः खेलें" else "Reattempt Current Level",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = TextSecondaryMuted,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp
                                )
                            )
                        }
                    }

                    // 4. Back to Levels Button
                    OutlinedButton(
                        onClick = {
                            FeedbackManager.triggerClick()
                            onBackToLevels()
                        },
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                            .testTag("result_dialog_back_button")
                    ) {
                        Text(
                            text = if (isHi) "सभी स्तरों पर वापस जाएं" else "Back to Level List",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = TextSecondaryMuted,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        )
                    }
                }
            }
        }

        // Festive Celebration Effects overlaid on pass
        if (isPassed) {
            CrackersCelebrationEffect(modifier = Modifier.fillMaxSize())
        }
    }
}
