package `in`.bitware.quiz4exam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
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
import `in`.bitware.quiz4exam.util.AppStrings

/**
 * Standardized Timer Pill component displaying countdown timer.
 * Spec: Right rounded pill container showing countdown timer: "⏱ Time Left: 09:59"
 */
@Composable
fun TimerPill(
    remainingSeconds: Int,
    currentLanguage: String = "en",
    modifier: Modifier = Modifier
) {
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val timeFormatted = "%02d:%02d".format(minutes, seconds)
    val isUrgent = remainingSeconds <= 60

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isUrgent) Color(0xFFFEE2E2) else Color(0xFFEEF6FF),
        border = BorderStroke(1.dp, if (isUrgent) Color(0xFFFCA5A5) else Color(0xFFBFDBFE)),
        modifier = modifier.testTag("quiz_timer_badge")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Timer,
                contentDescription = "Timer",
                tint = if (isUrgent) Color(0xFFDC2626) else Color(0xFF1976D2),
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = AppStrings.timeLeft(currentLanguage, timeFormatted),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isUrgent) Color(0xFFB91C1C) else Color(0xFF1565C0),
                    fontSize = 13.5.sp
                )
            )
        }
    }
}
