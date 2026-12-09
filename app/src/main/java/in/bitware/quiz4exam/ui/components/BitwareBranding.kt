package `in`.bitware.quiz4exam.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Reusable professional branding text component displaying 'By Bitware' or
 * localized 'Developed by Bitware' / 'Bitware द्वारा निर्मित'.
 */
@Composable
fun BitwareBrandingText(
    modifier: Modifier = Modifier,
    textColor: Color = Color(0xFF64748B),
    fontSize: TextUnit = 12.5.sp,
    showAccentDot: Boolean = true,
    dotColor: Color = Color(0xFF0066FF),
    currentLanguage: String = "en",
    showDevelopedBy: Boolean = false
) {
    val label = if (showDevelopedBy) {
        if (currentLanguage == "hi") "Bitware द्वारा निर्मित" else "Developed by Bitware"
    } else {
        if (currentLanguage == "hi") "Bitware द्वारा" else "By Bitware"
    }

    Row(
        modifier = modifier.testTag("branding_by_bitware"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        if (showAccentDot) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .background(dotColor.copy(alpha = 0.85f), CircleShape)
            )
            Spacer(modifier = Modifier.width(6.dp))
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = fontSize,
                letterSpacing = 0.5.sp,
                color = textColor
            )
        )
    }
}
