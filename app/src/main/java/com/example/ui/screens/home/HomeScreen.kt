package com.example.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(
    currentLanguage: String,
    currentStreak: Int = 0,
    todayPoints: Int = 0,
    dailyTarget: Int = 15,
    onOpenSettings: () -> Unit,
    onSelectCentralExam: () -> Unit,
    onSelectStateExam: () -> Unit,
    onSelectReasoning: () -> Unit,
    modifier: Modifier = Modifier
) {
    com.example.ui.screens.HomeScreen(
        currentLanguage = currentLanguage,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        onOpenSettings = onOpenSettings,
        onSelectCentralExam = onSelectCentralExam,
        onSelectStateExam = onSelectStateExam,
        onSelectReasoning = onSelectReasoning,
        modifier = modifier
    )
}
