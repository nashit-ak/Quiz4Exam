package `in`.bitware.quiz4exam.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.data.model.LevelInfo
import `in`.bitware.quiz4exam.ui.components.ExamTopAppBar
import `in`.bitware.quiz4exam.ui.components.Pressable3DButton
import `in`.bitware.quiz4exam.ui.components.Pressable3DCard
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.RoyalBlue
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager
import kotlinx.coroutines.launch

/**
 * ReasoningLevelsScreen:
 * Displays all 10 levels of 'Mental Ability & Reasoning' (Brain-Matrix) under Govt Jobs (JPSC / JSSC).
 * Level 1 is unlocked by default. Subsequent levels unlock permanently upon scoring >= 5 / 10.
 */
@Composable
fun ReasoningLevelsScreen(
    currentLanguage: String,
    levels: List<LevelInfo>,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    isGovtJobsContext: Boolean = true,
    onSelectLevel: (Int) -> Unit,
    onBackToHome: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val screenTitle = if (isGovtJobsContext) {
        if (currentLanguage == "hi") "मानसिक क्षमता एवं तर्कशक्ति" else "Mental Ability & Reasoning"
    } else {
        AppStrings.reasoningTitle(currentLanguage)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = screenTitle,
                subtitle = if (isGovtJobsContext) (if (currentLanguage == "hi") "JPSC / JSSC स्तर" else "JPSC / JSSC Levels") else null,
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                currentLanguage = currentLanguage,
                onBackClick = onBackToHome,
                onSettingsClick = onOpenSettings
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFFF1F5F9)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("reasoning_levels_list"),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    // Badge Header
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFFEDE7F6),
                        border = BorderStroke(1.dp, Color(0xFFD1C4E9)),
                        modifier = Modifier.padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = if (currentLanguage == "hi") "मानसिक क्षमता (JPSC / JSSC)" else "MENTAL ABILITY & REASONING",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF512DA8),
                                fontSize = 11.sp,
                                letterSpacing = 1.sp
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = if (currentLanguage == "hi") "तर्कशक्ति अभ्यास स्तर" else "Mental Ability Practice Levels",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimaryNavy,
                            fontSize = 22.sp,
                            lineHeight = 28.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        modifier = Modifier.testTag("reasoning_title")
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (currentLanguage == "hi")
                            "प्रत्येक स्तर में 10 महत्वपूर्ण प्रश्न हैं। अगले स्तर को अनलॉक करने के लिए कम से कम 5 अंक (5/10) प्राप्त करें।"
                        else
                            "Each level contains 10 MCQs. Score at least 5 to unlock the next level.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondaryMuted,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    )

                    // Overall Progress Summary Bar
                    val completedCount = levels.count { it.isCompleted }
                    val totalLevels = levels.size.coerceAtLeast(1)
                    val progressRatio = completedCount.toFloat() / totalLevels.toFloat()

                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (currentLanguage == "hi") "पाठ्यक्रम प्रगति" else "Curriculum Progress",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimaryNavy,
                                        fontSize = 13.sp
                                    )
                                )
                                Text(
                                    text = "$completedCount / $totalLevels ${if (currentLanguage == "hi") "पूर्ण" else "Completed"}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF512DA8),
                                        fontSize = 12.sp
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFFEDE7F6))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progressRatio)
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color(0xFF512DA8))
                                )
                            }
                        }
                    }
                }
            }

            items(levels, key = { it.levelNumber }) { level ->
                val isUnlocked = level.isUnlocked
                val isCompleted = level.isCompleted
                val levelLabel = if (currentLanguage == "hi") "स्तर ${level.levelNumber}" else "Level ${level.levelNumber}"

                val cardBg = when {
                    isCompleted -> Color(0xFFF0FDF4)
                    isUnlocked -> Color.White
                    else -> Color(0xFFF8FAFC)
                }

                val borderColor = when {
                    isCompleted -> Color(0xFF86EFAC)
                    isUnlocked -> Color(0xFFE2E8F0)
                    else -> Color(0xFFE2E8F0)
                }

                val titleColor = when {
                    isCompleted -> TextPrimaryNavy
                    isUnlocked -> TextPrimaryNavy
                    else -> Color(0xFF94A3B8)
                }

                if (isUnlocked) {
                    Pressable3DCard(
                        onClick = {
                            SoundManager.playTap()
                            onSelectLevel(level.levelNumber)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("level_button_${level.levelNumber}"),
                        isSelected = isCompleted,
                        shape = RoundedCornerShape(16.dp),
                        containerColor = cardBg,
                        selectedBorderColor = Color(0xFF22C55E),
                        unselectedBorderColor = borderColor,
                        selectedShadowColor = Color(0x3322C55E),
                        unselectedShadowColor = Color(0x1F0F172A),
                        defaultElevation = 3.dp,
                        selectedElevation = 5.dp,
                        pressedElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f, fill = false)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = levelLabel,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = titleColor,
                                            fontSize = 17.sp
                                        )
                                    )

                                    if (isCompleted) {
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = Color(0xFFDCFCE7),
                                            border = BorderStroke(1.dp, Color(0xFF86EFAC))
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = "Completed",
                                                    tint = Color(0xFF16A34A),
                                                    modifier = Modifier.size(13.dp)
                                                )
                                                Spacer(modifier = Modifier.width(3.dp))
                                                Text(
                                                    text = if (currentLanguage == "hi") "उत्तीर्ण" else "PASSED",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        color = Color(0xFF15803D),
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 11.sp
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }

                                if (level.title.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = level.title,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = TextSecondaryMuted,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    )
                                }
                            }

                            if (isCompleted) {
                                Pressable3DButton(
                                    onClick = {
                                        SoundManager.playTap()
                                        onSelectLevel(level.levelNumber)
                                    },
                                    size = 36.dp,
                                    buttonColor = Color(0xFF22C55E),
                                    depthShadowColor = Color(0x4016A34A),
                                    modifier = Modifier.testTag("reasoning_play_btn_${level.levelNumber}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Completed",
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            } else {
                                Pressable3DButton(
                                    onClick = {
                                        SoundManager.playTap()
                                        onSelectLevel(level.levelNumber)
                                    },
                                    size = 36.dp,
                                    buttonColor = Color(0xFF512DA8),
                                    depthShadowColor = Color(0x40311B92),
                                    modifier = Modifier.testTag("reasoning_start_btn_${level.levelNumber}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = "Start",
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    // Locked Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                SoundManager.playTap()
                                scope.launch {
                                    val prevLevel = level.levelNumber - 1
                                    val msg = if (currentLanguage == "hi")
                                        "स्तर ${level.levelNumber} बंद है। इसे खोलने के लिए स्तर $prevLevel में कम से कम 5 उत्तर (5/10) सही दें।"
                                    else
                                        "Level ${level.levelNumber} is locked. Score at least 5 out of 10 in Level $prevLevel to unlock."
                                    snackbarHostState.showSnackbar(msg)
                                }
                            }
                            .testTag("level_button_${level.levelNumber}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = BorderStroke(1.2.dp, borderColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f, fill = false)
                            ) {
                                Text(
                                    text = levelLabel,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = titleColor,
                                        fontSize = 17.sp
                                    )
                                )
                                if (level.title.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = level.title,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = Color(0xFF94A3B8),
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Normal
                                        )
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color(0xFFE2E8F0), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = Color(0xFF94A3B8),
                                    modifier = Modifier.size(17.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
