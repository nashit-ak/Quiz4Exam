package `in`.bitware.quiz4exam.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.ui.theme.VibrantBlue
import `in`.bitware.quiz4exam.util.FeedbackManager
import `in`.bitware.quiz4exam.util.SoundManager

/**
 * Compact, tactile [ HI | EN ] language toggle pill.
 * Used seamlessly in Universal Quiz, Detailed Review, and Saved Questions screens.
 * Allows switching language instantly with zero screen flicker or progress loss.
 */
@Composable
fun LanguageTogglePill(
    currentLanguage: String,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    activeColor: Color = VibrantBlue
) {
    val isHindi = currentLanguage.equals("hi", ignoreCase = true)

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFF1F5F9),
        border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
        shadowElevation = 0.5.dp,
        modifier = modifier
            .height(30.dp)
            .testTag("language_toggle_pill")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(2.dp)
        ) {
            // HI Segment
            val hiBgColor by animateColorAsState(
                targetValue = if (isHindi) activeColor else Color.Transparent,
                animationSpec = tween(durationMillis = 200),
                label = "hi_bg_anim"
            )
            val hiTextColor by animateColorAsState(
                targetValue = if (isHindi) Color.White else Color(0xFF64748B),
                animationSpec = tween(durationMillis = 200),
                label = "hi_text_anim"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(hiBgColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        if (!isHindi) {
                            FeedbackManager.vibrateLightClick()
                            SoundManager.playTap()
                            onLanguageChange("hi")
                        }
                    }
                    .padding(horizontal = 9.dp, vertical = 3.dp)
                    .testTag("lang_toggle_hi"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "HI",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (isHindi) FontWeight.ExtraBold else FontWeight.SemiBold,
                        color = hiTextColor,
                        fontSize = 11.sp,
                        letterSpacing = 0.5.sp
                    )
                )
            }

            // EN Segment
            val enBgColor by animateColorAsState(
                targetValue = if (!isHindi) activeColor else Color.Transparent,
                animationSpec = tween(durationMillis = 200),
                label = "en_bg_anim"
            )
            val enTextColor by animateColorAsState(
                targetValue = if (!isHindi) Color.White else Color(0xFF64748B),
                animationSpec = tween(durationMillis = 200),
                label = "en_text_anim"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(enBgColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        if (isHindi) {
                            FeedbackManager.vibrateLightClick()
                            SoundManager.playTap()
                            onLanguageChange("en")
                        }
                    }
                    .padding(horizontal = 9.dp, vertical = 3.dp)
                    .testTag("lang_toggle_en"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "EN",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (!isHindi) FontWeight.ExtraBold else FontWeight.SemiBold,
                        color = enTextColor,
                        fontSize = 11.sp,
                        letterSpacing = 0.5.sp
                    )
                )
            }
        }
    }
}
