package com.libads.monet.app.presentation.language.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.flow.common.extension.compose.runTimedProgress
import com.libads.monet.app.ui.theme.Color2C57C6
import com.libads.monet.app.ui.theme.Color7157D9

@Preview(showBackground = true)
@Composable
fun LanguagePrepareProgress(
    modifier: Modifier = Modifier,
    durationMs: Int = 3000,
    onFinished: () -> Unit = {}
) {
    var progress by remember { mutableFloatStateOf(0f) }
    val currentOnFinished by rememberUpdatedState(onFinished)

    LaunchedEffect(durationMs) {
        runTimedProgress(durationMs) { progress = it }
        currentOnFinished()
    }

    LinearProgressIndicator(
        progress = { progress },
        modifier = modifier
            .fillMaxWidth()
            .height(4.dp),
        color = Color7157D9,
        trackColor = Color7157D9.copy(alpha = 0.2f)
    )
}
