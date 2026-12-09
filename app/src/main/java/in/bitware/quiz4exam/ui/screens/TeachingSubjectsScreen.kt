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
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Translate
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
 * Data model for Teaching subjects.
 */
data class TeachingSubjectItem(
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
 * TeachingSubjectsScreen:
 * Displays the 6 subjects for Teaching exams:
 * 1. Child Development & Pedagogy (CDP)
 * 2. Language I (Hindi / Urdu / English)
 * 3. Language II (Regional Language)
 * 4. Environmental Studies (EVS) & Science
 * 5. Mathematics & Pedagogy
 * 6. Social Studies & Jharkhand GK
 */
@Composable
fun TeachingSubjectsScreen(
    currentLanguage: String = "en",
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onSelectSubject: (TeachingSubjectItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val subjects = remember {
        listOf(
            TeachingSubjectItem(
                id = "cdp",
                title = "Child Development & Pedagogy (CDP)",
                hindiTitle = "बाल विकास एवं शिक्षाशास्त्र (CDP)",
                subtitle = "Learning theories, child psychology & teaching methods",
                hindiSubtitle = "अधिगम सिद्धांत, बाल मनोविज्ञान एवं शिक्षण विधियां",
                icon = Icons.Default.Psychology,
                iconColor = Color(0xFF7C3AED),
                iconBgColor = Color(0xFFF3E8FF)
            ),
            TeachingSubjectItem(
                id = "language_1",
                title = "Language I (Hindi / Urdu / English)",
                hindiTitle = "भाषा I (हिंदी / उर्दू / अंग्रेजी)",
                subtitle = "Language proficiency, grammar & comprehension",
                hindiSubtitle = "भाषा दक्षता, व्याकरण एवं गद्यांश समझ",
                icon = Icons.Default.MenuBook,
                iconColor = Color(0xFF0284C7),
                iconBgColor = Color(0xFFE0F2FE)
            ),
            TeachingSubjectItem(
                id = "language_2",
                title = "Language II (Regional Language)",
                hindiTitle = "भाषा II (क्षेत्रीय भाषा)",
                subtitle = "Selected tribal/regional language paper",
                hindiSubtitle = "चयनित जनजातीय/क्षेत्रीय भाषा प्रश्नपत्र",
                icon = Icons.Default.Translate,
                iconColor = Color(0xFFD97706),
                iconBgColor = Color(0xFFFEF3C7)
            ),
            TeachingSubjectItem(
                id = "evs_science",
                title = "Environmental Studies (EVS) & Science",
                hindiTitle = "पर्यावरण अध्ययन (EVS) एवं विज्ञान",
                subtitle = "Ecosystem, basic sciences & environmental pedagogy",
                hindiSubtitle = "पारिस्थितिकी तंत्र, बुनियादी विज्ञान एवं पर्यावरण शिक्षण",
                icon = Icons.Default.Eco,
                iconColor = Color(0xFF059669),
                iconBgColor = Color(0xFFECFDF5)
            ),
            TeachingSubjectItem(
                id = "math_pedagogy",
                title = "Mathematics & Pedagogy",
                hindiTitle = "गणित एवं शिक्षाशास्त्र",
                subtitle = "Numerical concepts, problem solving & math pedagogy",
                hindiSubtitle = "संख्यात्मक अवधारणाएं, समस्या निवारण एवं गणित शिक्षण",
                icon = Icons.Default.Calculate,
                iconColor = Color(0xFF0D9488),
                iconBgColor = Color(0xFFCCFBF1)
            ),
            TeachingSubjectItem(
                id = "social_jharkhand_gk",
                title = "Social Studies & Jharkhand GK",
                hindiTitle = "सामाजिक अध्ययन एवं झारखंड सामान्य ज्ञान",
                subtitle = "History, geography, civics & Jharkhand state profile",
                hindiSubtitle = "इतिहास, भूगोल, नागरिक शास्त्र एवं झारखंड राज्य प्रोफाइल",
                icon = Icons.Default.LocalLibrary,
                iconColor = Color(0xFFE11D48),
                iconBgColor = Color(0xFFFFE4E6)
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
                .testTag("teaching_subjects_list"),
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
                        text = if (currentLanguage == "hi") "शिक्षण परीक्षा विषय" else "Teaching Exam Subjects",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimaryNavy,
                            fontSize = 24.sp,
                            lineHeight = 30.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        modifier = Modifier.testTag("teaching_subjects_heading")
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
