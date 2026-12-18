package com.libads.monet.app.presentation.paywall.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.ColorD7820C
import com.libads.monet.app.ui.theme.ColorE6BB72

private val BUTTON_SHAPE = RoundedCornerShape(50)
private val ARROW_SIZE = 24.dp
private val LOADING_SIZE = 22.dp

@Preview(showBackground = true)
@Composable
fun PaywallContinueButton(
    loading: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(brush = Brush.verticalGradient(listOf(ColorE6BB72, ColorD7820C)), shape = BUTTON_SHAPE)
            .then(if (loading) Modifier else Modifier.safeClick(shape = BUTTON_SHAPE) { onClick() })
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        if (loading) {
            CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(LOADING_SIZE))
        } else {
            Text(
                text = stringResource(R.string.paywall_continue),
                style = MaterialTheme.typography.titleMedium.copy(color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            )
            ImageResource(
                imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_right),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 20.dp)
                    .size(ARROW_SIZE)
            )
        }
    }
}
