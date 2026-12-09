package `in`.bitware.quiz4exam.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.ui.components.ExamTopAppBar
import `in`.bitware.quiz4exam.ui.components.Pressable3DCard
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Data model for Police & Defence subjects.
 */
data class PoliceDefenceSubjectItem(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val subtitle: String,
    val hindiSubtitle: String,
    val icon: ImageVector,
    val iconColor: Color,
    val iconBgColor: Color
)

/**
 * PoliceDefenceSubjectsScreen:
 * Displays the 5 subjects for Police & Defence:
 * 1. Jharkhand GK & Current Affairs
 * 2. Regional & Tribal Language
 * 3. General Hindi
 * 4. Numerical Ability & Mathematics
 * 5. General Science & Mental Ability
 */
@Composable
fun PoliceDefenceSubjectsScreen(
    currentLanguage: String = "en",
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onSelectSubject: (PoliceDefenceSubjectItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val subjects = remember {
        listOf(
            PoliceDefenceSubjectItem(
                id = "jharkhand_gk",
                title = "Jharkhand GK & Current Affairs",
                hindiTitle = "झारखंड सामान्य ज्ञान एवं समसामयिकी",
                subtitle = "State history, geography, regional facts & state events",
                hindiSubtitle = "राज्य का इतिहास, भूगोल, क्षेत्रीय तथ्य एवं समसामयिक घटनाएं",
                icon = Icons.Default.Map,
                iconColor = Color(0xFF0284C7),
                iconBgColor = Color(0xFFE0F2FE)
            ),
            PoliceDefenceSubjectItem(
                id = "regional_language",
                title = "Regional & Tribal Language",
                hindiTitle = "क्षेत्रीय एवं जनजातीय भाषा",
                subtitle = "Khortha, Nagpuri, Panchpargania, Kurmali, etc.",
                hindiSubtitle = "खोरठा, नागपुरी, पंचपरगनिया, कुरमाली आदि",
                icon = Icons.Default.Chat,
                iconColor = Color(0xFF7C3AED),
                iconBgColor = Color(0xFFF3E8FF)
            ),
            PoliceDefenceSubjectItem(
                id = "general_hindi",
                title = "General Hindi",
                hindiTitle = "सामान्य हिंदी",
                subtitle = "Grammar, comprehension, muhavare & vocabulary",
                hindiSubtitle = "व्याकरण, गद्यांश समझ, मुहावरे एवं शब्दकोश",
                icon = Icons.Default.MenuBook,
                iconColor = Color(0xFFD97706),
                iconBgColor = Color(0xFFFEF3C7)
            ),
            PoliceDefenceSubjectItem(
                id = "numerical_ability",
                title = "Numerical Ability & Mathematics",
                hindiTitle = "संख्यात्मक अभियोग्यता एवं गणित",
                subtitle = "Basic arithmetic, percentages, profit-loss & ratio",
                hindiSubtitle = "अंकगणित, प्रतिशत, लाभ-हानि एवं अनुपात",
                icon = Icons.Default.Calculate,
                iconColor = Color(0xFF059669),
                iconBgColor = Color(0xFFECFDF5)
            ),
            PoliceDefenceSubjectItem(
                id = "general_science_reasoning",
                title = "General Science & Mental Ability",
                hindiTitle = "सामान्य विज्ञान एवं मानसिक क्षमता",
                subtitle = "Everyday science, reasoning & logical puzzles",
                hindiSubtitle = "दैनिक विज्ञान, तर्कशक्ति एवं तार्किक पहेलियां",
                icon = Icons.Default.Psychology,
                iconColor = Color(0xFFDC2626),
                iconBgColor = Color(0xFFFEF2F2)
            )
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = if (currentLanguage == "hi") "राज्य प्रतियोगी परीक्षा" else "State Exams",
                subtitle = if (currentLanguage == "hi") "झारखंड विषय" else "Jharkhand Subjects",
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                currentLanguage = currentLanguage,
                onBackClick = {
                    SoundManager.playTap()
                    onBack()
                },
                onSettingsClick = {
                    SoundManager.playTap()
                    onOpenSettings()
                }
            )
        },
        containerColor = Color(0xFFF1F5F9)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("police_defence_subjects_list"),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFFE0EDFF),
                        border = BorderStroke(1.dp, Color(0xFFBAE6FD)),
                        modifier = Modifier.padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = if (currentLanguage == "hi") "झारखंड राज्य परीक्षा" else "JHARKHAND STATE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary,
                                fontSize = 11.sp,
                                letterSpacing = 1.sp
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = if (currentLanguage == "hi") "पुलिस एवं रक्षा विषय" else "Police & Defence Subjects",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimaryNavy,
                            fontSize = 24.sp,
                            lineHeight = 30.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        modifier = Modifier.testTag("police_defence_subjects_heading")
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = AppStrings.govtJobsSubjectsHeaderSubtitle(currentLanguage),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondaryMuted,
                            fontSize = 14.sp
                        )
                    )
                }
            }

            items(subjects, key = { it.id }) { subject ->
                val titleText = if (currentLanguage == "hi") subject.hindiTitle else subject.title
                val subtitleText = if (currentLanguage == "hi") subject.hindiSubtitle else subject.subtitle

                Pressable3DCard(
                    onClick = {
                        SoundManager.playTap()
                        onSelectSubject(subject)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("subject_card_${subject.id}"),
                    shape = RoundedCornerShape(16.dp),
                    containerColor = Color.White,
                    unselectedBorderColor = Color(0xFFE2E8F0),
                    unselectedShadowColor = Color(0x280F172A),
                    defaultElevation = 2.dp,
                    pressedElevation = 1.dp
                ) { _ ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(subject.iconBgColor)
                                .border(
                                    width = 1.dp,
                                    color = subject.iconColor.copy(alpha = 0.18f),
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = subject.icon,
                                contentDescription = subject.title,
                                tint = subject.iconColor,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = titleText,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimaryNavy,
                                    fontSize = 15.sp,
                                    lineHeight = 20.sp
                                )
                            )

                            Spacer(modifier = Modifier.height(3.dp))

                            Text(
                                text = subtitleText,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondaryMuted,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp
                                )
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF1F5F9)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Select ${subject.title}",
                                tint = Color(0xFF64748B),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
