package com.example.ui.screens.level_list

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.data.model.LevelInfo

@Composable
fun JharkhandGkLevelsScreen(
    currentLanguage: String,
    levels: List<LevelInfo>,
    currentStreak: Int,
    todayPoints: Int,
    dailyTarget: Int,
    onSelectLevel: (Int) -> Unit,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    com.example.ui.screens.JharkhandGkLevelsScreen(
        currentLanguage = currentLanguage,
        levels = levels,
        currentStreak = currentStreak,
        todayPoints = todayPoints,
        dailyTarget = dailyTarget,
        onSelectLevel = onSelectLevel,
        onBack = onBack,
        onOpenSettings = onOpenSettings,
        modifier = modifier
    )
}
