package `in`.bitware.quiz4exam.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import `in`.bitware.quiz4exam.R
import `in`.bitware.quiz4exam.ui.components.BitwareBrandingText
import `in`.bitware.quiz4exam.ui.components.ExamTopAppBar
import `in`.bitware.quiz4exam.ui.components.Glass3DButton
import `in`.bitware.quiz4exam.ui.components.Glass3DCard
import `in`.bitware.quiz4exam.ui.components.GlassPillBadge
import `in`.bitware.quiz4exam.ui.components.Pressable3DButton
import `in`.bitware.quiz4exam.ui.components.Pressable3DCard
import `in`.bitware.quiz4exam.ui.components.StreakDashboardModal
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.SoundManager
import `in`.bitware.quiz4exam.util.StreakNotificationManager
import kotlinx.coroutines.launch

/**
 * Pixel-perfect Home Screen implementation matching the exact provided UI design:
 * - Greetings Header: "Welcome Back, Champion! 🚀" and "What would you like to learn today?"
 * - Card 1: Brain-Matrix (Glowing active card with 2dp royal blue border, glowing brain icon,
 *   "Let's Go!" blue pill, active circular forward button,
 *   meta tags: [📄 100 Questions] [📊 Mixed Difficulty] [⚡ Instant Results])
 * - Card 2: State Competitive Exam (India Map, "Soon" badge, disabled arrow,
 *   meta tags: [📖 State-wise Content] [📊 Bilingual Support] [🔒 Coming Soon])
 * - Card 3: Central Competitive Exam (Building silhouette, "Soon" badge, disabled arrow,
 *   meta tags: [📖 Multiple Subjects] [📊 Level-wise] [🔒 Coming Soon])
 * - Motivational Banner: Quote card with "Small steps every day lead to big results."
 *   and "Better You, Brighter Future" graphic badge.
 */
@Composable
fun HomeScreen(
    currentLanguage: String,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    savedQuestionsCount: Int = 0,
    onOpenSettings: () -> Unit,
    onOpenSavedQuestions: () -> Unit = {},
    onSelectCentralExam: () -> Unit,
    onSelectStateExam: () -> Unit,
    onSelectReasoning: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showStreakProgressModal by remember { mutableStateOf(false) }
    var selectedCard by remember { mutableStateOf<String?>(null) }

    // Safely schedule daily streak notification in the background without launching intrusive blocking dialogs
    LaunchedEffect(Unit) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            try {
                StreakNotificationManager.scheduleDailyStreakReminder(context)
            } catch (_: Throwable) {
                // Safe silent fallback
            }
        }
    }

    if (showStreakProgressModal) {
        StreakDashboardModal(
            currentStreak = currentStreak,
            todayPoints = todayPoints,
            dailyTarget = dailyTarget,
            currentLanguage = currentLanguage,
            onDismiss = { showStreakProgressModal = false }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = AppStrings.appTitle(currentLanguage),
                subtitle = AppStrings.homeAppSubtitle(currentLanguage),
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                currentLanguage = currentLanguage,
                savedQuestionsCount = savedQuestionsCount,
                onSavedQuestionsClick = onOpenSavedQuestions,
                onSettingsClick = onOpenSettings
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF4F7FB))
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MotivationalQuoteBanner(currentLanguage = currentLanguage)
                Spacer(modifier = Modifier.height(10.dp))
                BitwareBrandingText(
                    currentLanguage = currentLanguage,
                    showDevelopedBy = true,
                    modifier = Modifier.testTag("home_branding_by_bitware")
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFFF4F7FB) // Very clean soft grayish-blue background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(top = 18.dp, bottom = 16.dp)
        ) {
            // Greetings Header (Single Line with Rocket)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("greetings_heading")
            ) {
                Text(
                    text = AppStrings.welcomeHeading(currentLanguage),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0F172A),
                        fontSize = 22.sp,
                        letterSpacing = (-0.4).sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "🚀",
                    fontSize = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = AppStrings.welcomeSubtitle(currentLanguage),
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = Color(0xFF64748B),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Normal
                ),
                modifier = Modifier.testTag("greetings_subtitle")
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Card 1: Brain-Matrix (Hero Active Card with Futuristic Sheen Sweep & Pulsing Neon Glow)
            ExamCategoryCard(
                title = AppStrings.brainMatrixTitle(currentLanguage),
                description = AppStrings.brainMatrixSubtitle(currentLanguage),
                iconPainter = painterResource(R.drawable.ic_quiz4exam_logo),
                iconBackgroundColor = Color.Transparent,
                iconSize = 40.dp,
                badgeText = AppStrings.brainMatrixButton(currentLanguage),
                badgeContainerColor = Color(0xFFE0EFFF),
                badgeTextColor = Color(0xFF0066FF),
                actionButtonColor = Color(0xFF0066FF),
                actionContentDescription = AppStrings.brainMatrixTitle(currentLanguage),
                metaItem1 = MetaItem(Icons.Default.Description, AppStrings.brainMatrixTag100(currentLanguage)),
                metaItem2 = MetaItem(Icons.Default.BarChart, AppStrings.brainMatrixTagMixed(currentLanguage)),
                metaItem3 = MetaItem(Icons.Default.Bolt, AppStrings.brainMatrixTagInstant(currentLanguage)),
                isSelected = selectedCard == "brain_matrix",
                enableSheenSweep = true,
                onClick = {
                    selectedCard = "brain_matrix"
                    SoundManager.playTap()
                    onSelectReasoning()
                },
                testTag = "category_reasoning"
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Card 2: State Competitive Exam - Fully active with Jharkhand Map Watermark
            ExamCategoryCard(
                title = AppStrings.stateExamCardTitle(currentLanguage),
                description = AppStrings.stateExamCardSubtitle(currentLanguage),
                iconPainter = painterResource(R.drawable.ic_india_3d_states),
                iconBackgroundColor = Color(0xFFF3F4F6),
                iconSize = 36.dp,
                watermarkPainter = painterResource(R.drawable.ic_jharkhand_watermark),
                badgeText = AppStrings.stateExamCardAction(currentLanguage),
                badgeContainerColor = Color(0xFFE0EFFF),
                badgeTextColor = Color(0xFF0066FF),
                actionButtonColor = Color(0xFF0066FF),
                actionContentDescription = AppStrings.stateExamCardTitle(currentLanguage),
                metaItem1 = MetaItem(Icons.AutoMirrored.Filled.MenuBook, AppStrings.stateExamTagContent(currentLanguage)),
                metaItem2 = MetaItem(Icons.Default.BarChart, AppStrings.stateExamTagBilingual(currentLanguage)),
                metaItem3 = MetaItem(Icons.Default.Explore, AppStrings.stateExamTagExploreNow(currentLanguage)),
                isSelected = selectedCard == "state_exam",
                enableSheenSweep = selectedCard == "state_exam" || selectedCard == null,
                onClick = {
                    selectedCard = "state_exam"
                    SoundManager.playTap()
                    onSelectStateExam()
                },
                testTag = "category_state_exam"
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Card 3: Central Competitive Exam (Clean muted Coming Soon placeholder, non-navigable)
            ExamCategoryCard(
                title = AppStrings.centralExamCardTitle(currentLanguage),
                description = AppStrings.centralExamCardSubtitle(currentLanguage),
                iconPainter = painterResource(R.drawable.ic_central_exam_building),
                iconBackgroundColor = Color(0xFFF1F5F9),
                iconSize = 34.dp,
                badgeText = AppStrings.centralExamStatusComingSoon(currentLanguage),
                badgeContainerColor = Color(0xFFE2E8F0),
                badgeTextColor = Color(0xFF475569),
                actionButtonColor = Color(0xFFCBD5E1),
                actionContentDescription = AppStrings.centralExamStatusComingSoon(currentLanguage),
                metaItem1 = MetaItem(Icons.AutoMirrored.Filled.MenuBook, AppStrings.centralExamTagAllSubjects(currentLanguage)),
                metaItem2 = MetaItem(Icons.Default.BarChart, AppStrings.centralExamTagLevelWise(currentLanguage)),
                metaItem3 = MetaItem(Icons.Default.Lock, AppStrings.centralExamStatusComingSoon(currentLanguage)),
                isSelected = false,
                isComingSoon = true,
                enableSheenSweep = false,
                onClick = {
                    Toast.makeText(
                        context,
                        AppStrings.centralExamSnackbarMessage(currentLanguage),
                        Toast.LENGTH_SHORT
                    ).show()
                },
                testTag = "category_central_exam"
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

data class MetaItem(val icon: ImageVector, val label: String)

/**
 * Standard Category Card with uniform compact dimensions, straight titles, 3D frosted glass sheen,
 * and aspect-ratio-locked vector map watermark.
 */
@Composable
private fun ExamCategoryCard(
    title: String,
    description: String,
    iconPainter: Painter,
    metaItem1: MetaItem,
    metaItem2: MetaItem,
    metaItem3: MetaItem,
    isSelected: Boolean = false,
    isComingSoon: Boolean = false,
    enableSheenSweep: Boolean = false,
    onClick: () -> Unit,
    testTag: String,
    watermarkPainter: Painter? = null,
    iconBackgroundColor: Color = Color(0xFFF3F4F6),
    iconSize: Dp = 36.dp,
    badgeText: String = "Coming Soon",
    badgeContainerColor: Color = Color(0xFFF1F5F9),
    badgeTextColor: Color = Color(0xFF64748B),
    actionButtonColor: Color = Color(0xFFCBD5E1).copy(alpha = 0.6f),
    actionContentDescription: String = "Coming Soon"
) {
    val glassCardGradient = if (isComingSoon) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xF5F8FAFC),
                Color(0xF0F1F5F9)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFAFFFFFF),
                Color(0xF0F8FAFC)
            )
        )
    }

    Glass3DCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        isSelected = if (isComingSoon) false else isSelected,
        enableSheenSweep = if (isComingSoon) false else enableSheenSweep,
        shape = RoundedCornerShape(20.dp),
        containerColor = if (isComingSoon) Color(0xFFF8FAFC) else Color.White.copy(alpha = 0.88f),
        backgroundBrush = glassCardGradient,
        glassRimColor = if (isComingSoon) Color(0xFFE2E8F0) else Color.White.copy(alpha = 0.70f),
        neonGlowColor = Color(0xFF0066FF),
        ambientShadowColor = Color(0x1F0A2540),
        defaultElevation = if (isComingSoon) 2.dp else 6.dp,
        selectedElevation = if (isComingSoon) 2.dp else 8.dp,
        pressedElevation = if (isComingSoon) 2.dp else 2.dp,
        pressedScale = if (isComingSoon) 1f else 0.97f,
        pressedTranslationY = if (isComingSoon) 0.dp else 2.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (isComingSoon) 0.78f else 1f)
        ) {
            // Absolute Background Vector Map Watermark (locked aspect ratio, zero touch interception)
            if (watermarkPainter != null) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(end = 4.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Image(
                        painter = watermarkPainter,
                        contentDescription = null,
                        contentScale = ContentScale.Fit, // aspect ratio locked: viewBox 0 0 496 398 preserved
                        alpha = 0.22f, // subtle white opacity
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(0.50f)
                    )
                }
            }

            // Foreground Card Content: Fixed compact padding 14dp
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                // Top Main Row: Icon box, straight title & description, badge + 34x34 arrow button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left Icon box (52x52, borderRadius 14)
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                color = iconBackgroundColor,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clip(RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = iconPainter,
                            contentDescription = title,
                            modifier = Modifier.size(iconSize),
                            contentScale = ContentScale.Fit
                        )
                    }

                    // Middle (flex: 1, priority width) - straight title & compact description
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 10.dp, end = 8.dp)
                    ) {
                        Text(
                            text = title,
                            maxLines = 1,
                            softWrap = false,
                            style = TextStyle(
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E293B),
                                letterSpacing = (-0.2).sp
                            )
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = description,
                            maxLines = 2,
                            style = TextStyle(
                                fontSize = 11.5.sp,
                                lineHeight = 15.sp,
                                color = Color(0xFF64748B),
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }

                    // Right: Stacked vertically with compact badge on top and circular action arrow button below (28x28)
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.Center
                    ) {
                        GlassPillBadge(
                            text = badgeText,
                            textColor = badgeTextColor,
                            containerColor = badgeContainerColor,
                            borderColor = if (isSelected) Color(0xFF93C5FD) else Color.White.copy(alpha = 0.65f),
                            horizontalPadding = 6.dp,
                            verticalPadding = 2.dp,
                            fontSize = 9.5.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(actionButtonColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isComingSoon) Icons.Default.Lock else Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = actionContentDescription,
                                tint = if (isComingSoon) Color(0xFF64748B) else Color.White,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }
                }

                // Bottom Meta Row Hairline Divider: borderTopWidth: 1, borderTopColor: rgba(0,0,0,0.06), marginTop: 10, paddingTop: 10
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .height(1.dp)
                        .background(Color(0x0F000000))
                )

                // Bottom Meta Row: 3 equal meta badges in a strict horizontal row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetaBadge(metaItem1, modifier = Modifier.weight(1f))
                    MetaBadge(metaItem2, modifier = Modifier.weight(1f))
                    MetaBadge(metaItem3, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

/**
 * Meta Badge in a strict horizontal row.
 * Uses maxLines = 1, softWrap = false without forced ellipsis dots so compact text renders fully.
 */
@Composable
private fun MetaBadge(
    item: MetaItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = null,
            tint = Color(0xFF64748B),
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(3.dp))
        Text(
            text = item.label,
            maxLines = 1,
            softWrap = false,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF64748B)
            )
        )
    }
}

/**
 * Motivational Quote Banner matching the bottom card of the screenshot:
 * - Pale grayish-blue pill card.
 * - Left quotation marks “ with italic quote: "Small steps every day lead to big results."
 * - Thin line divider.
 * - Right leaves icon with "Better You / Brighter Future".
 */
@Composable
private fun MotivationalQuoteBanner(currentLanguage: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("motivational_banner"),
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFFEEF5FC),
        border = BorderStroke(1.dp, Color(0xFFE2EBF5))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left Quote Section
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.FormatQuote,
                    contentDescription = "Quote",
                    tint = Color(0xFF7FA8D6),
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(
                        text = AppStrings.footerQuoteLine1(currentLanguage),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF2B4764),
                            fontSize = 13.5.sp
                        )
                    )
                    Text(
                        text = AppStrings.footerQuoteLine2(currentLanguage),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF2B4764),
                            fontSize = 13.5.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Center subtle divider line
            Box(
                modifier = Modifier
                    .width(22.dp)
                    .height(1.dp)
                    .background(Color(0xFFCBD5E1))
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Right Leaves & Brand Motto
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Spa,
                    contentDescription = "Growth",
                    tint = Color(0xFF7FA8D6),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = AppStrings.footerMottoBetterYou(currentLanguage),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF64748B),
                            fontWeight = FontWeight.Normal,
                            fontSize = 10.sp,
                            lineHeight = 12.sp
                        )
                    )
                    Text(
                        text = AppStrings.footerMottoBrighterFuture(currentLanguage),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF64748B),
                            fontWeight = FontWeight.Normal,
                            fontSize = 10.sp,
                            lineHeight = 12.sp
                        )
                    )
                }
            }
        }
    }
}
