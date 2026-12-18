package com.libads.monet.app.presentation.intro.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.app.ui.theme.ColorC7C7C6

private val DOT_SIZE = 6.dp
private val DOT_SELECTED_WIDTH = 24.dp

@Preview
@Composable
fun IntroDots(
    count: Int = 7,
    current: Int = 0,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(count) { index ->
            val selected = index == current
            Box(
                modifier = Modifier
                    .size(height = DOT_SIZE, width = if (selected) DOT_SELECTED_WIDTH else DOT_SIZE)
                    .background(color = if (selected) Color7157D9 else ColorC7C7C6, shape = CircleShape)
            )
        }
    }
}
