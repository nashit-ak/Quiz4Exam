package `in`.bitware.quiz4exam.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import `in`.bitware.quiz4exam.R
import `in`.bitware.quiz4exam.ui.theme.BrandBlue

/**
 * Reusable official brand App Logo for Quiz4Exam featuring a rounded-square container
 * and crisp graduation cap vector.
 */
@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    elevation: Dp = 4.dp,
    cornerRadius: Dp = size * 0.28f,
    containerColor: Color = BrandBlue,
    iconSize: Dp = size * 0.58f,
    border: BorderStroke? = null,
    @DrawableRes iconResId: Int = R.drawable.ic_graduation_cap_white,
    iconTint: Color? = null
) {
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .size(size)
            .then(
                if (elevation > 0.dp) {
                    Modifier.shadow(
                        elevation = elevation,
                        shape = shape,
                        ambientColor = Color.Black.copy(alpha = 0.16f),
                        spotColor = Color.Black.copy(alpha = 0.22f)
                    )
                } else {
                    Modifier
                }
            )
            .clip(shape)
            .background(containerColor)
            .then(
                if (border != null) {
                    Modifier.border(border, shape)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = "Quiz4Exam Official Logo",
            contentScale = ContentScale.Fit,
            colorFilter = iconTint?.let { ColorFilter.tint(it) },
            modifier = Modifier.size(iconSize)
        )
    }
}
