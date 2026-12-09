package `in`.bitware.quiz4exam.ui.screens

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
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.foundation.BorderStroke
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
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
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager

import `in`.bitware.quiz4exam.ui.theme.SubjectThemeConfig
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Explore
import androidx.compose.ui.res.painterResource
import `in`.bitware.quiz4exam.R

/**
 * Data model for Govt Jobs (JPSC / JSSC) subject cards.
 */
data class GovtJobsSubjectItem(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val subtitle: String,
    val hindiSubtitle: String,
    val icon: ImageVector? = null,
    val iconRes: Int? = null,
    val iconColor: Color,
    val iconBgColor: Color
)

/**
 * GovtJobsSubjectsScreen:
 * Displays the 7 core subjects for Govt Jobs (JPSC / JSSC):
 * 1. Jharkhand General Knowledge (Jharkhand GK): Deep Royal Navy (#1565C0)
 * 2. General Studies (GS): Deep Burnt Amber / Rust Dark (#C65102)
 * 3. General Hindi & English (Language Paper): Deep Forest Emerald Green (#1E7E34)
 * 4. Regional / Tribal Language (Paper 2): Rich Deep Magenta / Maroon (#880E4F)
 * 5. Quantitative Aptitude & Mathematics: Deep Dark Teal (#00695C)
 * 6. Mental Ability & Reasoning: Vibrant Deep Violet / Purple (#512DA8)
 * 7. Computer Knowledge & Information Tech: Deep Steel Slate / Cyber Indigo (#1A237E)
 */
@Composable
fun GovtJobsSubjectsScreen(
    currentLanguage: String = "en",
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onSelectSubject: (GovtJobsSubjectItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val subjects = remember {
        listOf(
            GovtJobsSubjectItem(
                id = "jharkhand_gk",
                title = "Jharkhand General Knowledge (Jharkhand GK)",
                hindiTitle = "झारखंड सामान्य ज्ञान (Jharkhand GK)",
                subtitle = "History, Geography, Culture, Economy & Current Affairs of Jharkhand",
                hindiSubtitle = "झारखंड का इतिहास, भूगोल, संस्कृति, अर्थव्यवस्था एवं समसामयिकी",
                icon = Icons.Default.Explore,
                iconColor = SubjectThemeConfig.JharkhandGk.primaryColor,
                iconBgColor = SubjectThemeConfig.JharkhandGk.containerColor
            ),
            GovtJobsSubjectItem(
                id = "general_studies",
                title = "General Studies (GS)",
                hindiTitle = "सामान्य अध्ययन (GS)",
                subtitle = "Indian History, Polity, Economy & General Science",
                hindiSubtitle = "भारतीय इतिहास, राजव्यवस्था, अर्थव्यवस्था एवं सामान्य विज्ञान",
                icon = Icons.Default.AutoStories,
                iconColor = SubjectThemeConfig.GeneralStudies.primaryColor,
                iconBgColor = SubjectThemeConfig.GeneralStudies.containerColor
            ),
            GovtJobsSubjectItem(
                id = "general_language",
                title = "General Hindi & English (Language Paper)",
                hindiTitle = "सामान्य हिंदी एवं अंग्रेजी (भाषा पत्र)",
                subtitle = "Grammar, Comprehension & Vocabulary",
                hindiSubtitle = "व्याकरण, गद्यांश समझ एवं शब्दावली",
                icon = Icons.Default.Translate,
                iconColor = SubjectThemeConfig.GeneralLanguage.primaryColor,
                iconBgColor = SubjectThemeConfig.GeneralLanguage.containerColor
            ),
            GovtJobsSubjectItem(
                id = "regional_language",
                title = "Regional / Tribal Language (Paper 2)",
                hindiTitle = "क्षेत्रीय / जनजातीय भाषा (पत्र 2)",
                subtitle = "Nagpuri, Khortha, Kurmali, Santhali, Mundari, etc.",
                hindiSubtitle = "नागपुरी, खोरठा, कुरमाली, संथाली, मुंडारी आदि",
                iconRes = R.drawable.ic_mandar_drum,
                iconColor = SubjectThemeConfig.RegionalLanguage.primaryColor,
                iconBgColor = SubjectThemeConfig.RegionalLanguage.containerColor
            ),
            GovtJobsSubjectItem(
                id = "quant_maths",
                title = "Quantitative Aptitude & Mathematics",
                hindiTitle = "मात्रात्मक अभियोग्यता एवं गणित",
                subtitle = "Arithmetic, Algebra, Geometry & Data Interpretation",
                hindiSubtitle = "अंकगणित, बीजगणित, रेखागणित एवं डेटा व्याख्या",
                icon = Icons.Default.Calculate,
                iconColor = SubjectThemeConfig.QuantitativeAptitude.primaryColor,
                iconBgColor = SubjectThemeConfig.QuantitativeAptitude.containerColor
            ),
            GovtJobsSubjectItem(
                id = "reasoning",
                title = "Mental Ability & Reasoning",
                hindiTitle = "मानसिक क्षमता एवं तर्कशक्ति",
                subtitle = "Verbal, Non-Verbal & Logical Reasoning",
                hindiSubtitle = "मौखिक, गैर-मौखिक एवं तार्किक तर्कशक्ति",
                icon = Icons.Default.Psychology,
                iconColor = SubjectThemeConfig.MentalAbility.primaryColor,
                iconBgColor = SubjectThemeConfig.MentalAbility.containerColor
            ),
            GovtJobsSubjectItem(
                id = "computer_it",
                title = "Computer Knowledge & Information Tech",
                hindiTitle = "कंप्यूटर ज्ञान एवं सूचना प्रौद्योगिकी",
                subtitle = "Fundamentals, MS Office, Internet & Cyber Security",
                hindiSubtitle = "मौलिक अवधारणाएं, एमएस ऑफिस, इंटरनेट एवं साइबर सुरक्षा",
                icon = Icons.Default.Computer,
                iconColor = SubjectThemeConfig.ComputerKnowledge.primaryColor,
                iconBgColor = SubjectThemeConfig.ComputerKnowledge.containerColor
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
        containerColor = Color(0xFFF1F5F9) // Light, desaturated gray/slate background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("govt_jobs_subjects_list"),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Section matching photo mockup
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    // Pill Badge in soft blue above title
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
                        text = AppStrings.govtJobsSubjectsHeaderTitle(currentLanguage),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimaryNavy,
                            fontSize = 24.sp,
                            lineHeight = 30.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        modifier = Modifier.testTag("govt_jobs_subjects_heading")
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

            // Subject Cards
            items(subjects, key = { it.id }) { subject ->
                SubjectCard(
                    subject = subject,
                    currentLanguage = currentLanguage,
                    onClick = {
                        SoundManager.playTap()
                        onSelectSubject(subject)
                    }
                )
            }

            // Clean bottom spacing
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

/**
 * Subject card item with pure white container, soft multi-layered drop shadow elevation,
 * subtle #E2E8F0 border, soft tinted icon container, bold title, descriptive 2-line subtitle,
 * tactile 3D card response, and chevron arrow.
 */
@Composable
private fun SubjectCard(
    subject: GovtJobsSubjectItem,
    currentLanguage: String,
    onClick: () -> Unit
) {
    val titleText = if (currentLanguage == "hi") subject.hindiTitle else subject.title
    val subtitleText = if (currentLanguage == "hi") subject.hindiSubtitle else subject.subtitle

    Pressable3DCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("subject_card_${subject.id}"),
        shape = RoundedCornerShape(16.dp),
        containerColor = Color.White,
        unselectedBorderColor = Color(0xFFE2E8F0),
        unselectedShadowColor = Color(0x280F172A), // Soft multi-layered slate drop shadow
        defaultElevation = 3.dp,
        pressedElevation = 1.dp
    ) { _ ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Stylized soft rounded icon container (matching the uploaded design style)
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(subject.iconBgColor)
                    .border(
                        width = 1.2.dp,
                        color = subject.iconColor.copy(alpha = 0.25f),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (subject.iconRes != null) {
                    Icon(
                        painter = painterResource(id = subject.iconRes),
                        contentDescription = subject.title,
                        tint = subject.iconColor,
                        modifier = Modifier.size(28.dp)
                    )
                } else if (subject.icon != null) {
                    Icon(
                        imageVector = subject.icon,
                        contentDescription = subject.title,
                        tint = subject.iconColor,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Subject Title & Subtitle descriptions
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = titleText,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = subject.iconColor, // High-contrast subject primary color meeting WCAG AAA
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

            // Modern chevron action button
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
