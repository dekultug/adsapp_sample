package com.libads.monet.app.presentation.a_config.component

import androidx.compose.animation.animateColorAsState
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.libads.monet.app.ui.theme.Color2C57C6

@Composable
fun PagerDotsIndicator(
    count: Int,
    current: Int,
    modifier: Modifier = Modifier,
    selectedColor: Color = Color2C57C6,
    unselectedColor: Color = AppTheme.colors.outline
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        repeat(count) { index ->
            val selected = index == current
            val width by animateDpAsState(if (selected) 20.dp else 8.dp, label = "dotWidth")
            val color by animateColorAsState(if (selected) selectedColor else unselectedColor, label = "dotColor")
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(width)
                    .background(color = color, shape = CircleShape)
            )
        }
    }
}
