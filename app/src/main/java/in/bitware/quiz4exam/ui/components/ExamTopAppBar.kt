package `in`.bitware.quiz4exam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.R
import `in`.bitware.quiz4exam.ui.theme.BrandBlue
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Top App Bar with full Safe Area Insets support.
 * Background color strictly set to #0066FF.
 * Features:
 * - Unified Quiz4Exam logo & flexible title/subtitle (`weight(1f)`) preventing clipping on 360dp screens
 * - Compact Streak pill (`🔥 0d • 0/15` / `🔥 0दि • 0/15`)
 * - Optional Badged Bookmark icon button immediately to the left of the Settings gear icon
 */
@Composable
fun ExamTopAppBar(
    title: String = "Quiz4Exam",
    subtitle: String? = null,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    currentLanguage: String = "en",
    savedQuestionsCount: Int = 0,
    onSavedQuestionsClick: (() -> Unit)? = null,
    onBackClick: (() -> Unit)? = null,
    onSettingsClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var showStreakDialog by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = BrandBlue, // Exact #0066FF Brand Blue
        shadowElevation = 3.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(
                    WindowInsets.safeDrawing.only(
                        WindowInsetsSides.Horizontal + WindowInsetsSides.Top
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 64.dp)
                    .padding(start = 10.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Optional Back Navigation Button
                if (onBackClick != null) {
                    IconButton(
                        onClick = {
                            SoundManager.playTap()
                            onBackClick()
                        },
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("top_bar_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = AppStrings.back(currentLanguage),
                            tint = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(2.dp))
                } else {
                    Spacer(modifier = Modifier.width(4.dp))
                }

                // Official App Logo: Identical to Brain-Matrix icon (#0066FF rounded square + crisp white cap + subtle 1dp border)
                AppLogo(
                    size = 36.dp,
                    cornerRadius = 10.dp,
                    iconSize = 22.dp,
                    containerColor = BrandBlue,
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                    iconResId = R.drawable.ic_graduation_cap_white,
                    elevation = 0.dp,
                    modifier = Modifier.testTag("top_bar_logo")
                )

                Spacer(modifier = Modifier.width(10.dp))

                // Screen Title and optional Subtitle: weight(1f) ensures balanced fit on 360dp screens
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 6.dp)
                ) {
                    Text(
                        text = formatQuiz4ExamHeading(
                            text = title,
                            baseColor = Color.White,
                            goldColor = GoldenFourColor
                        ),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = if (subtitle != null) 16.5.sp else 17.5.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.testTag("top_bar_title")
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.88f),
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Normal
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("top_bar_subtitle")
                        )
                    }
                }

                // Compact Streak Pill: "🔥 0d • 0/15" (EN) / "🔥 0दि • 0/15" (HI)
                val cappedPoints = todayPoints.coerceAtMost(dailyTarget)
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.Black.copy(alpha = 0.22f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
                    modifier = Modifier
                        .height(30.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable {
                            SoundManager.playTap()
                            showStreakDialog = true
                        }
                        .testTag("top_bar_streak_widget")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = AppStrings.compactStreakPillText(
                                lang = currentLanguage,
                                streak = currentStreak,
                                points = cappedPoints,
                                target = dailyTarget
                            ),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                fontSize = 12.sp
                            ),
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // Action Icons: Bookmark (with optional count badge) + Settings Gear
                if (onSavedQuestionsClick != null || onSettingsClick != null) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (onSavedQuestionsClick != null) {
                            IconButton(
                                onClick = {
                                    SoundManager.playTap()
                                    onSavedQuestionsClick()
                                },
                                modifier = Modifier
                                    .size(44.dp)
                                    .testTag("top_bar_bookmark_button")
                            ) {
                                BadgedBox(
                                    badge = {
                                        if (savedQuestionsCount > 0) {
                                            Badge(
                                                containerColor = Color(0xFFFFD54F),
                                                contentColor = Color(0xFF0F172A),
                                                modifier = Modifier.testTag("top_bar_bookmark_badge")
                                            ) {
                                                Text(
                                                    text = if (savedQuestionsCount > 99) "99+" else "$savedQuestionsCount",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.ExtraBold
                                                )
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (savedQuestionsCount > 0) {
                                            Icons.Rounded.Bookmark
                                        } else {
                                            Icons.Rounded.BookmarkBorder
                                        },
                                        contentDescription = AppStrings.savedQuestionsTitle(currentLanguage),
                                        tint = Color.White,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                        }

                        if (onSettingsClick != null) {
                            IconButton(
                                onClick = {
                                    SoundManager.playTap()
                                    onSettingsClick()
                                },
                                modifier = Modifier
                                    .size(44.dp)
                                    .testTag("top_bar_settings_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = AppStrings.settingsTitle(currentLanguage),
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Premium Streak Dashboard Modal
    if (showStreakDialog) {
        StreakDashboardModal(
            currentStreak = currentStreak,
            todayPoints = todayPoints,
            dailyTarget = dailyTarget,
            currentLanguage = currentLanguage,
            onDismiss = {
                SoundManager.playTap()
                showStreakDialog = false
            }
        )
    }
}
