package `in`.bitware.quiz4exam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.data.model.QuestionItem
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.VibrantBlue
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.FeedbackManager

/**
 * Standardized Question Container Card and Option Section based strictly on Brain-Matrix specifications.
 * Spec:
 * 3. Question Card:
 *    - Clean white card (#FFFFFF) with subtle elevation/border and rounded corners.
 *    - Top row: Light grey UID text on the left ("UID: xxxxxxxxxx"), Bookmark icon & Flag/Report icon button on the right.
 *    - Question body text: High-contrast, clean bold typography.
 * 4. Options Section:
 *    - 4 radio-button selection cards with proper padding and clear selection state.
 */
@Composable
fun UniversalQuizCard(
    question: QuestionItem,
    selectedAnswerIndex: Int?,
    onSelectAnswer: (Int) -> Unit,
    onReportClick: () -> Unit,
    isBookmarked: Boolean = false,
    onToggleBookmark: (() -> Unit)? = null,
    currentLanguage: String = "en",
    primaryColor: Color = VibrantBlue,
    containerColor: Color = SurfacePureWhite,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Question Container Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("quiz_question_box"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.dp, CardBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Top row: UID constrained on left, non-overlapping Bookmark & Report buttons on right
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "UID: ${question.effectiveUid}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF94A3B8),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 0.5.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 10.dp)
                            .testTag("quiz_question_uid")
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val actionShape = RoundedCornerShape(10.dp)

                        // Bookmark button: distinct 36.dp rounded-square target with accent tint when saved
                        if (onToggleBookmark != null) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(actionShape)
                                    .background(
                                        if (isBookmarked) primaryColor.copy(alpha = 0.14f)
                                        else Color(0xFFF3F4F6)
                                    )
                                    .border(
                                        BorderStroke(
                                            1.dp,
                                            if (isBookmarked) primaryColor.copy(alpha = 0.45f)
                                            else Color(0xFFE5E7EB)
                                        ),
                                        actionShape
                                    )
                                    .clickable(
                                        role = Role.Button,
                                        onClickLabel = if (isBookmarked) "Remove Bookmark" else "Bookmark Question"
                                    ) {
                                        FeedbackManager.triggerClick()
                                        onToggleBookmark()
                                    }
                                    .testTag("quiz_bookmark_button"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (isBookmarked) "Bookmarked" else "Bookmark Question",
                                    tint = if (isBookmarked) primaryColor else Color(0xFF64748B),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        // Report button: distinct 36.dp rounded-square neutral surface with crisp 18.dp flag icon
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
                                    FeedbackManager.triggerClick()
                                    onReportClick()
                                }
                                .testTag("quiz_report_question_button"),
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

                // Question Body
                Text(
                    text = question.getEffectiveText(currentLanguage),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A),
                        fontSize = 18.5.sp,
                        lineHeight = 26.sp
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Options Section (A, B, C, D)
        val optionLetters = listOf("A", "B", "C", "D")
        val effectiveOptions = question.getEffectiveOptions(currentLanguage)
        effectiveOptions.forEachIndexed { index, optionText ->
            val letter = optionLetters.getOrElse(index) { "" }
            val isSelected = selectedAnswerIndex == index
            val optionBg = if (isSelected) Color(0xFFF0F7FF) else Color.White
            val optionBorderColor = if (isSelected) primaryColor else Color(0xFFE2E8F0)
            val borderWidth = if (isSelected) 2.dp else 1.dp

            Surface(
                onClick = {
                    FeedbackManager.vibrateLightClick()
                    onSelectAnswer(index)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .testTag("quiz_option_$index"),
                shape = RoundedCornerShape(14.dp),
                color = optionBg,
                border = BorderStroke(borderWidth, optionBorderColor),
                shadowElevation = 0.dp,
                tonalElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "$letter. $optionText",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                            color = Color(0xFF1E293B),
                            fontSize = 15.sp,
                            lineHeight = 22.sp
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    // Circular radio selector
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) primaryColor else Color.White)
                            .border(
                                width = if (isSelected) 0.dp else 1.5.dp,
                                color = if (isSelected) Color.Transparent else Color(0xFFCBD5E1),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isSelected) {
                            Box(
                                modifier = Modifier
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                        }
                    }
                }
            }
        }
    }
}
