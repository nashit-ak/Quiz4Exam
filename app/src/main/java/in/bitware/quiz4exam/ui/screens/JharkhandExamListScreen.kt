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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.ui.components.ExamTopAppBar
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Screen displaying the exact 20 Jharkhand State Competitive Exams.
 * All 20 items are currently locked and displayed with a faded "Coming Soon" status.
 */
@Composable
fun JharkhandExamListScreen(
    currentLanguage: String = "en",
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Exact 20 exams list provided in specifications
    val jharkhandExams = listOf(
        "JPSC Civil Services",
        "JSSC CGL (Combined Graduate Level)",
        "Jharkhand Police Constable",
        "Jharkhand SI (Sub-Inspector)",
        "JTET (Jharkhand Teacher Eligibility Test)",
        "JSSC PGT (Post Graduate Teacher)",
        "JSSC TGT (Trained Graduate Teacher)",
        "Jharkhand Excise Constable",
        "JSSC Junior Engineer (JE)",
        "Jharkhand High Court Clerk",
        "JSSC Municipal Service Exam",
        "JSSC Matric Level Exam",
        "JSSC Intermediate Level Exam",
        "Jharkhand Lab Assistant",
        "Jharkhand Industrial Instructor (JIIOCE)",
        "Jharkhand Diploma Level Exam",
        "Jharkhand Paramedical Staff",
        "Jharkhand Forest Guard",
        "Jharkhand Home Guard",
        "JPSC Assistant Engineer (AE)"
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = if (currentLanguage == "hi") "झारखंड परीक्षाएं" else "Jharkhand Exams",
                subtitle = if (currentLanguage == "hi") "झारखंड प्रतियोगी परीक्षाएं" else "Target Exam Series",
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
        containerColor = OffWhiteBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("jharkhand_exam_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Section
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 4.dp, height = 24.dp)
                                .background(NavyPrimary, RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Jharkhand Exams",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimaryNavy,
                                fontSize = 22.sp
                            ),
                            modifier = Modifier.testTag("jharkhand_screen_title")
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (currentLanguage == "hi")
                            "झारखंड राज्य की सभी 20 प्रमुख परीक्षाएं • मॉक टेस्ट जल्द उपलब्ध"
                        else
                            "20 State Competitive Exams • Mock Tests & Syllabus Coming Soon",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondaryMuted,
                            fontSize = 13.sp
                        ),
                        modifier = Modifier.padding(start = 14.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // 20 Exam Cards (Locked & Disabled)
            itemsIndexed(jharkhandExams, key = { index, examName -> "$index-$examName" }) { index, examName ->
                JharkhandLockedExamCard(
                    examNumber = index + 1,
                    examName = examName,
                    modifier = Modifier.testTag("jharkhand_exam_card_$index")
                )
            }

            // Bottom Spacing
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

/**
 * Locked, disabled Exam Card with subtle faded styling, Coming Soon badge, and Lock icon.
 */
@Composable
private fun JharkhandLockedExamCard(
    examNumber: Int,
    examName: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .alpha(0.85f), // Slightly faded to indicate locked/coming soon status
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left Index Badge & Details
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Index Indicator Box
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(Color(0xFFEDF2F7), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = examNumber.toString(),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF64748B),
                            fontSize = 13.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Exam Title & Subtitle Badge
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = examName,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF334155),
                            fontSize = 15.sp,
                            lineHeight = 20.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Subtitle / "Coming Soon" Badge
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFEDF2F7),
                        border = BorderStroke(0.5.dp, Color(0xFFCBD5E1))
                    ) {
                        Text(
                            text = "Coming Soon",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF94A3B8),
                                fontSize = 10.5.sp
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Right Lock Icon (Muted)
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color(0xFFEDF2F7), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Locked",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
