package `in`.bitware.quiz4exam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Standardized Streak Badge component.
 * Spec: Pill-shaped streak counter badge ("🔥 X Days") or ("🔥 X Days (X/15 pts)")
 */
@Composable
fun StreakBadge(
    streakDays: Int,
    todayPoints: Int? = null,
    targetPoints: Int = 15,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val displayPts = (todayPoints ?: 0).coerceAtMost(targetPoints)
    val text = "$streakDays Days ($displayPts/$targetPoints pts)"

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF0066FF),
        border = BorderStroke(1.2.dp, Color(0xFFFFD700)),
        shadowElevation = 2.dp,
        modifier = modifier
            .testTag("top_bar_streak_widget")
            .then(
                if (onClick != null) {
                    Modifier.clickable {
                        SoundManager.playTap()
                        onClick()
                    }
                } else Modifier
            )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocalFireDepartment,
                contentDescription = "Streak",
                tint = Color(0xFFFF9900),
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 11.5.sp
                )
            )
        }
    }
}
