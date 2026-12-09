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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Shield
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
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.FeedbackManager
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Representation of one of the 5 broad Jharkhand exam sectors.
 */
/**
 * Representation of one of the 5 broad Jharkhand exam sectors with complete bilingual localization.
 */
data class JharkhandSectorItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val sectorNumber: Int,
    val icon: ImageVector,
    val accentColor: Color,
    val iconBgColor: Color,
    val title: String = titleEn,
    val hindiTitle: String = titleHi
)

/**
 * JharkhandSectorScreen:
 * Displays a clean, modern, scrollable list containing exactly 5 broad sectors:
 * 1. Govt Jobs (JPSC / JSSC)
 * 2. Police & Defence
 * 3. Teaching
 * 4. Medical & Health
 * 5. Technical & Others
 *
 * Each card features:
 * - Rounded corners with subtle shadow and border matching the app theme.
 * - Distinct relevant vector icon in a stylish tinted container.
 * - Tactile 3D press response with smooth spring physics via Pressable3DCard.
 * - Directional right-arrow action button.
 * - Pure English in EN mode, Pure Hindi in HI mode.
 */
@Composable
fun JharkhandSectorScreen(
    currentLanguage: String = "en",
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onSelectSector: (JharkhandSectorItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val sectors = remember {
        listOf(
            JharkhandSectorItem(
                id = "govt_jobs",
                titleEn = "Govt Jobs (JPSC / JSSC)",
                titleHi = "सरकारी नौकरियां (जेपीएससी / जेएसएससी)",
                subtitleEn = "JPSC, JSSC CGL & State Exams",
                subtitleHi = "जेपीएससी, जेएसएससी सीजीएल एवं राज्य परीक्षाएं",
                sectorNumber = 1,
                icon = Icons.Default.AccountBalance,
                accentColor = Color(0xFF0066FF), // Royal Blue
                iconBgColor = Color(0xFFEFF6FF)
            ),
            JharkhandSectorItem(
                id = "police_defence",
                titleEn = "Police & Defence",
                titleHi = "पुलिस एवं रक्षा",
                subtitleEn = "Jharkhand Police, SI & Excise Constable",
                subtitleHi = "झारखंड पुलिस, दरोगा एवं उत्पाद सिपाही",
                sectorNumber = 2,
                icon = Icons.Default.Shield,
                accentColor = Color(0xFFDC2626), // Crimson Red
                iconBgColor = Color(0xFFFEF2F2)
            ),
            JharkhandSectorItem(
                id = "teaching",
                titleEn = "Teaching",
                titleHi = "शिक्षण",
                subtitleEn = "JTET, PGT, TGT & Assistant Teacher",
                subtitleHi = "जेटेट, पीजीटी, टीजीटी एवं सहायक आचार्य",
                sectorNumber = 3,
                icon = Icons.Default.School,
                accentColor = Color(0xFF059669), // Emerald Green
                iconBgColor = Color(0xFFECFDF5)
            ),
            JharkhandSectorItem(
                id = "medical_health",
                titleEn = "Medical & Health",
                titleHi = "चिकित्सा एवं स्वास्थ्य",
                subtitleEn = "ANM, GNM, Staff Nurse & Lab Technician",
                subtitleHi = "एएनएम, जीएनएम, स्टाफ नर्स एवं लैब तकनीशियन",
                sectorNumber = 4,
                icon = Icons.Default.MedicalServices,
                accentColor = Color(0xFF0284C7), // Medical Sky Blue
                iconBgColor = Color(0xFFF0F9FF)
            ),
            JharkhandSectorItem(
                id = "technical_others",
                titleEn = "Technical & Others",
                titleHi = "तकनीकी एवं अन्य",
                subtitleEn = "Junior Engineer, ITI Instructor & Mining",
                subtitleHi = "कनिष्ठ अभियंता, आईटीआई अनुदेशक एवं खनन",
                sectorNumber = 5,
                icon = Icons.Default.Engineering,
                accentColor = Color(0xFF7C3AED), // Tech Purple
                iconBgColor = Color(0xFFF5F3FF)
            )
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = AppStrings.selectSectorTitle(currentLanguage),
                subtitle = AppStrings.jharkhandExamsSubtitle(currentLanguage),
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
        containerColor = Color(0xFFF8FAFC)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("jharkhand_sector_list"),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    // Pill Badge
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFFE0EDFF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBAE6FD)),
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
                        text = AppStrings.chooseSectorHeading(currentLanguage),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimaryNavy,
                            fontSize = 22.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        modifier = Modifier.testTag("jharkhand_sector_heading")
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = AppStrings.chooseSectorSubheading(currentLanguage),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondaryMuted,
                            fontSize = 14.sp
                        )
                    )
                }
            }

            // 5 Broad Sector Cards
            items(sectors, key = { it.id }) { sector ->
                SectorCard(
                    sector = sector,
                    currentLanguage = currentLanguage,
                    onClick = {
                        FeedbackManager.vibrateLightClick()
                        SoundManager.playTap()
                        onSelectSector(sector)
                    }
                )
            }

            // Extra bottom spacing for clean padding
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

/**
 * Individual Sector Card with tactile 3D feedback, custom category vector icon,
 * clean typography, and right directional chevron.
 */
@Composable
private fun SectorCard(
    sector: JharkhandSectorItem,
    currentLanguage: String,
    onClick: () -> Unit
) {
    Pressable3DCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sector_card_${sector.id}"),
        shape = RoundedCornerShape(16.dp),
        containerColor = Color.White,
        unselectedBorderColor = CardBorder,
        defaultElevation = 2.dp,
        pressedElevation = 1.dp
    ) { _ ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val isHindi = currentLanguage.equals("hi", ignoreCase = true)
            val primaryTitle = if (isHindi) sector.titleHi else sector.titleEn
            val subtitle = if (isHindi) sector.subtitleHi else sector.subtitleEn

            // Icon Container with Category Accent Color
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(sector.iconBgColor)
                    .border(
                        width = 1.dp,
                        color = sector.accentColor.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = sector.icon,
                    contentDescription = primaryTitle,
                    tint = sector.accentColor,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Sector Title & Localized Subtitle (Strictly language-matched, no hardcoded mixed subtitles)
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = primaryTitle,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimaryNavy,
                        fontSize = 16.sp
                    )
                )

                if (subtitle.isNotBlank()) {
                    Spacer(modifier = Modifier.height(2.5.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextSecondaryMuted,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            lineHeight = 16.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Action Chevron / Right Arrow Button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Navigate to ${sector.title}",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
