package `in`.bitware.quiz4exam.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.rounded.BugReport
import androidx.core.content.ContextCompat
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.BuildConfig
import `in`.bitware.quiz4exam.ui.components.AboutAppDialog
import `in`.bitware.quiz4exam.ui.components.BitwareBrandingText
import `in`.bitware.quiz4exam.ui.components.ExamTopAppBar
import `in`.bitware.quiz4exam.ui.components.PrivacyPolicyDialog
import `in`.bitware.quiz4exam.ui.components.TermsAndConditionsDialog
import `in`.bitware.quiz4exam.ui.theme.CardBorder
import `in`.bitware.quiz4exam.ui.theme.IceBlue
import `in`.bitware.quiz4exam.ui.theme.NavyPrimary
import `in`.bitware.quiz4exam.ui.theme.OffWhiteBackground
import `in`.bitware.quiz4exam.ui.theme.SuccessBg
import `in`.bitware.quiz4exam.ui.theme.SuccessBorder
import `in`.bitware.quiz4exam.ui.theme.SuccessGreen
import `in`.bitware.quiz4exam.ui.theme.SurfacePureWhite
import `in`.bitware.quiz4exam.ui.theme.TextPrimaryNavy
import `in`.bitware.quiz4exam.ui.theme.TextSecondaryMuted
import `in`.bitware.quiz4exam.util.AppStrings
import `in`.bitware.quiz4exam.util.AppSupportActions
import `in`.bitware.quiz4exam.util.SoundManager

@Composable
fun SettingsScreen(
    currentLanguage: String,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    soundEnabled: Boolean = true,
    vibrationEnabled: Boolean = true,
    dailyRemindersEnabled: Boolean = false,
    cachedSubjectsCount: Int = 7,
    cachedQuestionsCount: Int = 700,
    onSoundToggle: (Boolean) -> Unit = {},
    onVibrationToggle: (Boolean) -> Unit = {},
    onDailyRemindersToggle: (Boolean) -> Unit = {},
    onLanguageChange: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val supportUid = remember(context) { AppSupportActions.getOrCreateSupportUid(context) }
    var showPrivacyPolicyDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            onDailyRemindersToggle(true)
            Toast.makeText(
                context,
                AppStrings.dailyRemindersEnabledToast(currentLanguage),
                Toast.LENGTH_SHORT
            ).show()
        } else {
            onDailyRemindersToggle(false)
            Toast.makeText(
                context,
                AppStrings.dailyRemindersPermissionDeniedToast(currentLanguage),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    if (showPrivacyPolicyDialog) {
        PrivacyPolicyDialog(
            currentLanguage = currentLanguage,
            onDismiss = { showPrivacyPolicyDialog = false }
        )
    }

    if (showTermsDialog) {
        TermsAndConditionsDialog(
            currentLanguage = currentLanguage,
            onDismiss = { showTermsDialog = false }
        )
    }

    if (showAboutDialog) {
        AboutAppDialog(
            currentLanguage = currentLanguage,
            cachedQuestionsCount = cachedQuestionsCount,
            cachedSubjectsCount = cachedSubjectsCount,
            onDismiss = { showAboutDialog = false }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ExamTopAppBar(
                title = AppStrings.settingsTitle(currentLanguage),
                currentStreak = currentStreak,
                todayPoints = todayPoints,
                dailyTarget = dailyTarget,
                currentLanguage = currentLanguage,
                onBackClick = onBack
            )
        },
        containerColor = OffWhiteBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Text(
                    text = AppStrings.settingsTitle(currentLanguage),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimaryNavy,
                        fontSize = 26.sp
                    ),
                    modifier = Modifier.testTag("settings_heading")
                )

                Spacer(modifier = Modifier.height(20.dp))

            // Language Selection Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("language_setting_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                border = BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = AppStrings.languageTitle(currentLanguage),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimaryNavy,
                            fontSize = 17.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    LanguageOptionButton(
                        label = "हिंदी",
                        isSelected = currentLanguage == "hi",
                        onClick = {
                            SoundManager.playTap()
                            onLanguageChange("hi")
                        },
                        testTag = "lang_btn_hi"
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    LanguageOptionButton(
                        label = "English",
                        isSelected = currentLanguage == "en",
                        onClick = {
                            SoundManager.playTap()
                            onLanguageChange("en")
                        },
                        testTag = "lang_btn_en"
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Sound Effects Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sound_setting_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                border = BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    color = if (soundEnabled) Color(0xFFEFF6FF) else Color(0xFFF1F5F9),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (soundEnabled) Icons.Default.Notifications else Icons.Default.NotificationsOff,
                                contentDescription = if (soundEnabled) "Sound ON" else "Sound OFF",
                                tint = if (soundEnabled) NavyPrimary else TextSecondaryMuted,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = AppStrings.soundEffectsTitle(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimaryNavy,
                                    fontSize = 16.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = AppStrings.soundEffectsSubtitle(currentLanguage),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondaryMuted,
                                    fontSize = 12.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (soundEnabled) AppStrings.soundOn(currentLanguage) else AppStrings.soundOff(currentLanguage),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (soundEnabled) Color(0xFF16A34A) else TextSecondaryMuted,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp
                                )
                            )
                        }
                    }

                    Switch(
                        checked = soundEnabled,
                        onCheckedChange = { onSoundToggle(it) },
                        modifier = Modifier.testTag("sound_effects_toggle"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = NavyPrimary,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color(0xFFCBD5E1)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Haptic Vibration Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("vibration_setting_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                border = BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    color = if (vibrationEnabled) Color(0xFFEFF6FF) else Color(0xFFF1F5F9),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Vibration,
                                contentDescription = if (vibrationEnabled) "Vibration ON" else "Vibration OFF",
                                tint = if (vibrationEnabled) NavyPrimary else TextSecondaryMuted,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = AppStrings.vibrationTitle(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimaryNavy,
                                    fontSize = 16.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = AppStrings.vibrationSubtitle(currentLanguage),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondaryMuted,
                                    fontSize = 12.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (vibrationEnabled) AppStrings.vibrationOn(currentLanguage) else AppStrings.vibrationOff(currentLanguage),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (vibrationEnabled) Color(0xFF16A34A) else TextSecondaryMuted,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp
                                )
                            )
                        }
                    }

                    Switch(
                        checked = vibrationEnabled,
                        onCheckedChange = { onVibrationToggle(it) },
                        modifier = Modifier.testTag("vibration_effects_toggle"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = NavyPrimary,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color(0xFFCBD5E1)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Daily Streak Reminders Card (with polite Android 13+ runtime POST_NOTIFICATIONS request)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("daily_reminders_setting_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                border = BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    color = if (dailyRemindersEnabled) Color(0xFFEFF6FF) else Color(0xFFF1F5F9),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Alarm,
                                contentDescription = AppStrings.dailyRemindersTitle(currentLanguage),
                                tint = if (dailyRemindersEnabled) NavyPrimary else TextSecondaryMuted,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = AppStrings.dailyRemindersTitle(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimaryNavy,
                                    fontSize = 16.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = AppStrings.dailyRemindersSubtitle(currentLanguage),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondaryMuted,
                                    fontSize = 12.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (dailyRemindersEnabled) {
                                    AppStrings.dailyRemindersOn(currentLanguage)
                                } else {
                                    AppStrings.dailyRemindersOff(currentLanguage)
                                },
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (dailyRemindersEnabled) Color(0xFF16A34A) else TextSecondaryMuted,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp
                                )
                            )
                        }
                    }

                    Switch(
                        checked = dailyRemindersEnabled,
                        onCheckedChange = { enable ->
                            if (!enable) {
                                onDailyRemindersToggle(false)
                            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                val hasPerm = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.POST_NOTIFICATIONS
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasPerm) {
                                    onDailyRemindersToggle(true)
                                    Toast.makeText(
                                        context,
                                        AppStrings.dailyRemindersEnabledToast(currentLanguage),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                }
                            } else {
                                onDailyRemindersToggle(true)
                                Toast.makeText(
                                    context,
                                    AppStrings.dailyRemindersEnabledToast(currentLanguage),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier.testTag("daily_reminders_toggle"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = NavyPrimary,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color(0xFFCBD5E1)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Static 100% Offline Question Bank Status Card
            OfflineQuestionBankCard(
                currentLanguage = currentLanguage
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Rules & Scoring Info Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("scoring_rules_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
                border = BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = NavyPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (currentLanguage == "hi") "क्विज़ नियम व स्कोरिंग" else "Quiz Rules & Scoring",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimaryNavy,
                                fontSize = 16.sp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = if (currentLanguage == "hi")
                            "• प्रत्येक सही उत्तर पर +3 अंक मिलते हैं।\n• दैनिक लक्ष्य: 15 अंक (कम से कम 5 सही उत्तर) प्रतिदिन।\n• दैनिक स्ट्राइक: 15 अंक पूर्ण करने पर स्ट्राइक बढ़ती है।\n• स्तर अनलॉक: स्तर N-1 में कम से कम 5/10 सही होने पर ही स्तर N खुलता है। (अंकों का स्तर खोलने से कोई संबंध नहीं है)।"
                        else
                            "• +3 Points awarded per correct answer.\n• Daily Goal: 15 points (at least 5 correct answers) per calendar day.\n• Daily Streak: Increments by 1 day when achieving 15 points in a day.\n• Pure Skill Progression: Level N unlocks ONLY if you score at least 5 out of 10 in Level (N-1). Points do not unlock levels.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondaryMuted,
                            lineHeight = 22.sp,
                            fontSize = 13.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // App & Support Section Card (Share App, Rate Us, Report an Issue / Support, Privacy Policy, Terms & Conditions, About & Version)
            AppAndSupportSectionCard(
                currentLanguage = currentLanguage,
                cachedQuestionsCount = cachedQuestionsCount,
                cachedSubjectsCount = cachedSubjectsCount,
                onShareApp = {
                    SoundManager.playTap()
                    AppSupportActions.shareApp(context, currentLanguage)
                },
                onRateApp = {
                    SoundManager.playTap()
                    AppSupportActions.rateApp(context, currentLanguage)
                },
                onReportIssue = {
                    SoundManager.playTap()
                    AppSupportActions.sendAppSupportEmail(
                        context = context,
                        userUid = supportUid,
                        appVersion = BuildConfig.VERSION_NAME,
                        currentLanguage = currentLanguage
                    )
                },
                onOpenPrivacyPolicy = {
                    SoundManager.playTap()
                    showPrivacyPolicyDialog = true
                },
                onOpenTermsAndConditions = {
                    SoundManager.playTap()
                    showTermsDialog = true
                },
                onOpenAbout = {
                    SoundManager.playTap()
                    showAboutDialog = true
                }
            )
        }

        // App Version & Developer Credit Footer - pinned strictly to the bottom of the screen
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BitwareBrandingText(
                currentLanguage = currentLanguage,
                showDevelopedBy = true,
                modifier = Modifier.testTag("settings_branding_by_bitware")
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Quiz4Exam • v${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9CA3AF),
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.testTag("app_version_footer")
            )
        }
    }
}
}

@Composable
private fun AppAndSupportSectionCard(
    currentLanguage: String,
    cachedQuestionsCount: Int,
    cachedSubjectsCount: Int,
    onShareApp: () -> Unit,
    onRateApp: () -> Unit,
    onReportIssue: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit,
    onOpenTermsAndConditions: () -> Unit,
    onOpenAbout: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("app_and_support_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
        border = BorderStroke(1.dp, CardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(vertical = 16.dp)) {
            Text(
                text = AppStrings.appAndSupportTitle(currentLanguage),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimaryNavy,
                    fontSize = 16.5.sp
                ),
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .testTag("app_and_support_heading")
            )

            Spacer(modifier = Modifier.height(10.dp))

            SettingsActionRow(
                icon = Icons.Default.Share,
                iconBg = IceBlue,
                iconTint = NavyPrimary,
                title = AppStrings.shareAppTitle(currentLanguage),
                subtitle = AppStrings.shareAppSubtitle(currentLanguage),
                onClick = onShareApp,
                testTag = "settings_share_app_row"
            )

            HorizontalDivider(
                color = CardBorder.copy(alpha = 0.7f),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            SettingsActionRow(
                icon = Icons.Default.Star,
                iconBg = Color(0xFFFEF3C7),
                iconTint = Color(0xFFD97706),
                title = AppStrings.rateUsTitle(currentLanguage),
                subtitle = AppStrings.rateUsSubtitle(currentLanguage),
                onClick = onRateApp,
                testTag = "settings_rate_us_row"
            )

            HorizontalDivider(
                color = CardBorder.copy(alpha = 0.7f),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            SettingsActionRow(
                icon = Icons.Rounded.BugReport,
                iconBg = Color(0xFFFFF7ED),
                iconTint = Color(0xFFEA580C),
                title = AppStrings.reportIssueSupportTitle(currentLanguage),
                subtitle = AppStrings.reportIssueSupportSubtitle(currentLanguage),
                onClick = onReportIssue,
                testTag = "settings_report_support_row"
            )

            HorizontalDivider(
                color = CardBorder.copy(alpha = 0.7f),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            SettingsActionRow(
                icon = Icons.Default.Shield,
                iconBg = SuccessBg,
                iconTint = SuccessGreen,
                title = AppStrings.privacyPolicyTitle(currentLanguage),
                subtitle = AppStrings.privacyPolicySubtitle(currentLanguage),
                onClick = onOpenPrivacyPolicy,
                testTag = "settings_privacy_policy_row"
            )

            HorizontalDivider(
                color = CardBorder.copy(alpha = 0.7f),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            SettingsActionRow(
                icon = Icons.Default.Description,
                iconBg = IceBlue,
                iconTint = NavyPrimary,
                title = AppStrings.termsAndConditions(currentLanguage),
                subtitle = if (currentLanguage == "hi") "ऐप उपयोग के नियम और शर्तें" else "App usage rules & legal terms",
                onClick = onOpenTermsAndConditions,
                testTag = "settings_terms_conditions_row"
            )

            HorizontalDivider(
                color = CardBorder.copy(alpha = 0.7f),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            SettingsActionRow(
                icon = Icons.Default.Info,
                iconBg = Color(0xFFF1F5F9),
                iconTint = TextPrimaryNavy,
                title = AppStrings.aboutAndVersionTitle(currentLanguage),
                subtitle = AppStrings.aboutOfflineBankStatus(
                    lang = currentLanguage,
                    questionCount = cachedQuestionsCount,
                    subjectCount = cachedSubjectsCount
                ),
                trailingBadgeText = "v${BuildConfig.VERSION_NAME}",
                onClick = onOpenAbout,
                testTag = "settings_about_version_row"
            )
        }
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String,
    trailingBadgeText: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color = iconBg, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimaryNavy,
                    fontSize = 15.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = TextSecondaryMuted,
                    fontSize = 12.sp
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        if (trailingBadgeText != null) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = IceBlue,
                border = BorderStroke(1.dp, NavyPrimary.copy(alpha = 0.2f))
            ) {
                Text(
                    text = trailingBadgeText,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = NavyPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF94A3B8),
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun LanguageOptionButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFEEF4FF) else SurfacePureWhite
        ),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.2.dp,
            color = if (isSelected) NavyPrimary else Color(0xFFCBD5E1)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 1.dp else 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (isSelected) NavyPrimary else TextPrimaryNavy,
                    fontSize = 16.sp
                )
            )

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = if (isSelected) NavyPrimary else Color(0xFFF1F5F9),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

/**
 * Clean, static informational status card confirming the built-in 100% offline question bank.
 */
@Composable
private fun OfflineQuestionBankCard(
    currentLanguage: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("offline_question_bank_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfacePureWhite),
        border = BorderStroke(1.dp, SuccessBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(color = SuccessBg, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = AppStrings.offlineBankCardTitle(currentLanguage),
                    tint = SuccessGreen,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = AppStrings.offlineBankCardTitle(currentLanguage),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimaryNavy,
                        fontSize = 16.sp
                    ),
                    modifier = Modifier.testTag("offline_bank_title")
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = AppStrings.offlineBankCardSubtitle(currentLanguage),
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondaryMuted,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier.testTag("offline_bank_subtitle")
                )
            }
        }
    }
}

