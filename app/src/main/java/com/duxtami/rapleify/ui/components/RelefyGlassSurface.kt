package com.duxtami.rapleify.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun isRelefyDark(): Boolean = MaterialTheme.colorScheme.background.luminance() < 0.5f

/**
 * Full-screen luminous radial orb canvas behind every translucent Liquid Glass card
 * and behind the AGSL shader floating glass capsule navigation bar.
 */
@Composable
fun RelefyAmbientBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val isDark = isRelefyDark()
    val isAmoled = isDark && cs.background == Color.Black

    val orbPrimary = cs.primary.copy(alpha = when {
        isAmoled -> 0.24f
        isDark -> 0.32f
        else -> 0.24f
    })
    val orbCyan = Color(0xFF42D6F5).copy(alpha = when {
        isAmoled -> 0.16f
        isDark -> 0.22f
        else -> 0.20f
    })
    val orbViolet = Color(0xFF8B6BFF).copy(alpha = when {
        isAmoled -> 0.18f
        isDark -> 0.24f
        else -> 0.18f
    })

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(cs.background)
            .drawBehind {
                val w = size.width
                val h = size.height
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(orbPrimary, Color.Transparent),
                        center = Offset(w * 0.10f, h * 0.08f),
                        radius = w * 0.98f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(orbCyan, Color.Transparent),
                        center = Offset(w * 0.94f, h * 0.32f),
                        radius = w * 0.88f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(orbViolet, Color.Transparent),
                        center = Offset(w * 0.28f, h * 0.86f),
                        radius = w * 0.95f,
                    ),
                )
            },
    ) {
        content()
    }
}

/**
 * Translucent Liquid Glass surface modifier with top-to-bottom sheen fill
 * and diagonal specular rim highlight (API 24+ smooth 60/120fps).
 */
@Composable
fun Modifier.relefyGlass(
    shape: Shape = RoundedCornerShape(24.dp),
    tint: Color? = null,
    strong: Boolean = false,
    elevation: Dp = 0.dp,
    borderWidth: Dp = 1.dp,
): Modifier {
    val cs = MaterialTheme.colorScheme
    val isDark = isRelefyDark()

    val baseTint = tint ?: if (isDark) {
        cs.surfaceContainerHigh.copy(alpha = if (strong) 0.72f else 0.50f)
    } else {
        Color.White.copy(alpha = if (strong) 0.82f else 0.62f)
    }

    val topGlow = if (isDark) {
        Color.White.copy(alpha = if (strong) 0.18f else 0.12f)
    } else {
        Color.White.copy(alpha = if (strong) 0.96f else 0.86f)
    }

    val fillBrush = Brush.verticalGradient(
        colors = listOf(
            Color(
                red = (baseTint.red * 0.82f + topGlow.red * 0.18f).coerceIn(0f, 1f),
                green = (baseTint.green * 0.82f + topGlow.green * 0.18f).coerceIn(0f, 1f),
                blue = (baseTint.blue * 0.82f + topGlow.blue * 0.18f).coerceIn(0f, 1f),
                alpha = baseTint.alpha,
            ),
            baseTint,
            baseTint.copy(alpha = (baseTint.alpha * 0.88f).coerceIn(0f, 1f)),
        ),
    )

    val rimBrush = Brush.linearGradient(
        colors = if (isDark) {
            listOf(
                Color.White.copy(alpha = if (strong) 0.36f else 0.25f),
                Color.White.copy(alpha = 0.08f),
                cs.primary.copy(alpha = if (strong) 0.26f else 0.16f),
            )
        } else {
            listOf(
                Color.White.copy(alpha = 0.96f),
                cs.primary.copy(alpha = 0.18f),
                Color.White.copy(alpha = 0.62f),
            )
        },
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )

    val shadowColor = if (isDark) Color.Black.copy(alpha = 0.48f) else cs.primary.copy(alpha = 0.16f)

    return this
        .then(
            if (elevation > 0.dp) {
                Modifier.shadow(
                    elevation = elevation,
                    shape = shape,
                    ambientColor = shadowColor,
                    spotColor = shadowColor,
                )
            } else {
                Modifier
            },
        )
        .clip(shape)
        .background(brush = fillBrush, shape = shape)
        .border(width = borderWidth, brush = rimBrush, shape = shape)
}
