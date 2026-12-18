package com.libads.monet.app.presentation.welcome.component

import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.app.ui.theme.ColorFF5F7E

private val ACTION_HEIGHT = 40.dp
private val LOADING_SIZE = 24.dp

@Preview(showBackground = true)
@Composable
fun WelcomeTopAction(
    modifier: Modifier = Modifier,
    showNext: Boolean = true,
    onNext: () -> Unit = {}
) {
    Crossfade(
        targetState = showNext,
        modifier = modifier,
        label = "welcome_top_action"
    ) { visible ->
        Box(
            modifier = Modifier.height(height = ACTION_HEIGHT).padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            if (visible) {
                Row(
                    modifier = Modifier
                        .safeClick(shape = RoundedCornerShape(50)) { onNext() }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = stringResource(R.string.welcome_next),
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = AppTheme.colors.accent,
                            fontSize = 16.sp
                        ),
                    )

                    Spacer(modifier = Modifier.size(4.dp))

                    ImageResource(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_next),
                        colorFilter = ColorFilter.tint(
                            Color7157D9
                        )
                    )
                }
            } else {
                CircularProgressIndicator(
                    modifier = Modifier.size(LOADING_SIZE),
                    color = Color7157D9,
                    trackColor = Color7157D9.copy(alpha = 0.2f),
                    strokeWidth = 3.dp
                )
            }
        }
    }
}
