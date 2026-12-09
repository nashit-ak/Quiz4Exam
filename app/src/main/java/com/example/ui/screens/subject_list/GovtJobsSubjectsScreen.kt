package com.example.ui.screens.subject_list

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ui.screens.GovtJobsSubjectItem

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
    com.example.ui.screens.GovtJobsSubjectsScreen(
        currentLanguage = currentLanguage,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        onBack = onBack,
        onOpenSettings = onOpenSettings,
        onSelectSubject = onSelectSubject,
        modifier = modifier
    )
}
