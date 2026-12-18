package com.libads.monet.app.presentation.splash.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.tooling.preview.Preview
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.app.ui.theme.ColorA593FF
import com.libads.monet.app.ui.theme.ColorE6BB72
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private const val STAR_COUNT = 110
private const val SPARKLE_COUNT = 18
private const val TWINKLE_PERIOD_MS = 4000
private const val SHOOTING_PERIOD_MS = 3600
private const val SHOOTING_ACTIVE = 0.28f
private const val GLOW_PERIOD_MS = 2600
private const val RING_CENTER_Y = 0.24f
private const val STAR_AREA_HEIGHT = 0.9f
private const val DUST_COUNT = 26
private const val DUST_PERIOD_MS = 9000
private const val SEED = 7

private class Star(val x: Float, val y: Float, val radius: Float, val phase: Float, val sparkle: Boolean, val warm: Boolean)

private class ShootingStar(val startX: Float, val startY: Float, val delay: Float)

private val STARS: List<Star> = Random(SEED).let { random ->
    List(STAR_COUNT + SPARKLE_COUNT) { index ->
        val sparkle = index >= STAR_COUNT
        Star(
            x = random.nextFloat(),
            y = random.nextFloat() * STAR_AREA_HEIGHT,
            radius = if (sparkle) 7f + random.nextFloat() * 7f else 1.2f + random.nextFloat() * 2.2f,
            phase = random.nextFloat(),
            sparkle = sparkle,
            warm = random.nextFloat() < 0.4f
        )
    }
}

private val SHOOTING_STARS = listOf(
    ShootingStar(startX = 0.95f, startY = 0.05f, delay = 0f),
    ShootingStar(startX = 0.7f, startY = 0.02f, delay = 0.33f),
    ShootingStar(startX = 1.05f, startY = 0.3f, delay = 0.66f),
    ShootingStar(startX = 0.55f, startY = 0.12f, delay = 0.85f),
)

private class Dust(val x: Float, val y: Float, val radius: Float, val speed: Float, val phase: Float)

private val DUST: List<Dust> = Random(SEED + 1).let { random ->
    List(DUST_COUNT) {
        Dust(
            x = random.nextFloat(),
            y = random.nextFloat(),
            radius = 1.5f + random.nextFloat() * 2.5f,
            speed = 0.6f + random.nextFloat() * 0.8f,
            phase = random.nextFloat()
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun SplashStarfield(modifier: Modifier = Modifier) {
    val isDark = AppTheme.colors.isDark
    val coolColor = if (isDark) Color.White else Color7157D9
    val warmColor = ColorE6BB72
    val glowColor = if (isDark) ColorA593FF else ColorE6BB72

    val transition = rememberInfiniteTransition(label = "splash_stars")
    val twinkle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(TWINKLE_PERIOD_MS, easing = LinearEasing)),
        label = "twinkle"
    )
    val shooting by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(SHOOTING_PERIOD_MS, easing = LinearEasing)),
        label = "shooting"
    )
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(DUST_PERIOD_MS, easing = LinearEasing)),
        label = "drift"
    )
    val glow by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.75f,
        animationSpec = infiniteRepeatable(tween(GLOW_PERIOD_MS), RepeatMode.Reverse),
        label = "glow"
    )
    val sparklePath = remember { Path() }

    Canvas(modifier = modifier.fillMaxSize()) {
        drawCenterGlow(glowColor, glow)
        STARS.forEach { star ->
            val alpha = starAlpha(twinkle, star.phase)
            val color = if (star.warm) warmColor else coolColor
            val center = Offset(star.x * size.width, star.y * size.height)
            if (star.sparkle) drawSparkle(sparklePath, center, star.radius * density, color, alpha)
            else drawCircle(color.copy(alpha = alpha), radius = star.radius * density, center = center)
        }
        DUST.forEach { drawDust(it, drift, if (it.phase < 0.5f) warmColor else coolColor) }
        SHOOTING_STARS.forEach { drawShootingStar(it, shooting, coolColor) }
    }
}

private fun starAlpha(progress: Float, phase: Float): Float =
    0.25f + 0.75f * ((sin(((progress + phase) * 2f * PI).toFloat()) + 1f) / 2f)

private fun DrawScope.drawCenterGlow(color: Color, alpha: Float) {
    val center = Offset(size.width / 2f, size.height * RING_CENTER_Y)
    val radius = size.width * 0.42f
    drawCircle(
        brush = Brush.radialGradient(listOf(color.copy(alpha = alpha * 0.6f), Color.Transparent), center = center, radius = radius),
        radius = radius,
        center = center
    )
}

private fun DrawScope.drawSparkle(path: Path, center: Offset, radius: Float, color: Color, alpha: Float) {
    val r = radius * (0.7f + 0.3f * alpha)
    val waist = r * 0.18f
    path.reset()
    path.moveTo(center.x, center.y - r)
    path.lineTo(center.x + waist, center.y - waist)
    path.lineTo(center.x + r, center.y)
    path.lineTo(center.x + waist, center.y + waist)
    path.lineTo(center.x, center.y + r)
    path.lineTo(center.x - waist, center.y + waist)
    path.lineTo(center.x - r, center.y)
    path.lineTo(center.x - waist, center.y - waist)
    path.close()
    drawPath(path, color.copy(alpha = alpha))
    drawCircle(Color.White.copy(alpha = alpha * 0.8f), radius = waist, center = center)
}

private fun DrawScope.drawShootingStar(star: ShootingStar, progress: Float, color: Color) {
    val local = ((progress + 1f - star.delay) % 1f) / SHOOTING_ACTIVE
    if (local > 1f) return
    val angle = (PI * 0.78).toFloat()
    val travel = size.width * 0.75f
    val tail = size.width * 0.32f
    val head = Offset(
        star.startX * size.width + cos(angle) * travel * local,
        star.startY * size.height + sin(angle) * travel * local
    )
    val tailEnd = Offset(head.x - cos(angle) * tail, head.y - sin(angle) * tail)
    val fade = sin((local * PI).toFloat())
    drawLine(
        brush = Brush.linearGradient(listOf(color.copy(alpha = fade), Color.Transparent), start = head, end = tailEnd),
        start = head,
        end = tailEnd,
        strokeWidth = 2.6f * density,
        cap = StrokeCap.Round
    )
    drawCircle(color.copy(alpha = fade * 0.35f), radius = 6f * density, center = head)
    drawCircle(color.copy(alpha = fade), radius = 2.4f * density, center = head)
}

private fun DrawScope.drawDust(dust: Dust, progress: Float, color: Color) {
    val local = (progress * dust.speed + dust.phase) % 1f
    val y = ((dust.y - local * 0.35f) + 1f) % 1f
    val alpha = sin((local * PI).toFloat()) * 0.7f
    val center = Offset(dust.x * size.width, y * size.height)
    drawCircle(color.copy(alpha = alpha * 0.3f), radius = dust.radius * 2.5f * density, center = center)
    drawCircle(color.copy(alpha = alpha), radius = dust.radius * density, center = center)
}
