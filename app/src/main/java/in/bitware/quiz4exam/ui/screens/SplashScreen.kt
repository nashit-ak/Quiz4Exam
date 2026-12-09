package `in`.bitware.quiz4exam.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.bitware.quiz4exam.R
import `in`.bitware.quiz4exam.ui.components.BitwareBrandingText
import `in`.bitware.quiz4exam.ui.components.formatQuiz4ExamHeading
import `in`.bitware.quiz4exam.ui.theme.BrandBlue
import `in`.bitware.quiz4exam.util.AppStrings
import kotlinx.coroutines.delay

/**
 * Brand-matched royal-blue/dark Splash Screen continuing seamlessly from the Android 12+
 * system SplashScreen with zero white flash, centered graduation-cap emblem,
 * smooth fade-out transition into Home, and localized Bitware credit.
 */
@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit,
    currentLanguage: String = "en",
    modifier: Modifier = Modifier
) {
    val scaleAnim = remember { Animatable(0.92f) }
    val contentAlpha = remember { Animatable(0f) }
    val screenExitAlpha = remember { Animatable(1f) }
    var hasCompleted by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "splash_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.035f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "splash_pulse_scale"
    )

    LaunchedEffect(Unit) {
        scaleAnim.animateTo(
            targetValue = 1.0f,
            animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing)
        )
    }

    LaunchedEffect(Unit) {
        contentAlpha.animateTo(
            targetValue = 1.0f,
            animationSpec = tween(durationMillis = 360, easing = LinearEasing)
        )
        delay(850L)
        if (!hasCompleted) {
            hasCompleted = true
            screenExitAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing)
            )
            onSplashComplete()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .alpha(screenExitAlpha.value)
            .background(BrandBlue)
            .statusBarsPadding()
            .navigationBarsPadding()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                if (!hasCompleted) {
                    hasCompleted = true
                    onSplashComplete()
                }
            }
            .testTag("splash_screen")
    ) {
        // Centered Brand Emblem, Name & Tagline
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 24.dp)
                .scale(scaleAnim.value * pulseScale)
                .alpha(contentAlpha.value),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(116.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_splash_emblem),
                    contentDescription = "Quiz4Exam Emblem",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(104.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = formatQuiz4ExamHeading(
                    text = "Quiz4Exam",
                    baseColor = Color.White,
                    goldColor = Color(0xFFFBBF24),
                    boldFour = true
                ),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.5).sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = AppStrings.homeAppSubtitle(currentLanguage),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.90f)
                )
            )

            Spacer(modifier = Modifier.height(28.dp))

            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                strokeWidth = 2.4.dp,
                color = Color(0xFFFBBF24),
                trackColor = Color.White.copy(alpha = 0.25f)
            )
        }

        // Bottom Center: Localized Developer Credit
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 28.dp)
                .alpha(contentAlpha.value)
                .testTag("splash_branding_container"),
            contentAlignment = Alignment.Center
        ) {
            BitwareBrandingText(
                textColor = Color.White.copy(alpha = 0.90f),
                fontSize = 13.sp,
                showAccentDot = true,
                dotColor = Color(0xFFFBBF24),
                currentLanguage = currentLanguage,
                showDevelopedBy = true,
                modifier = Modifier.testTag("splash_branding_by_bitware")
            )
        }
    }
}
