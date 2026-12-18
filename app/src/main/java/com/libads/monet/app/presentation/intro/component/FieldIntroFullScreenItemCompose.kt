package com.libads.monet.app.presentation.intro.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.libads.monet.app.R
import com.libads.monet.flow.intro.FullAdSlot
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.Color7157D9

private val NEXT_BUTTON_SIZE = 28.dp

@Composable
fun FieldIntroFullScreenItem(
    slot: FullAdSlot,
    onNextAction: () -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxSize()) {
        slot.Content(modifier = Modifier.fillMaxSize(), shimmerLayout = R.layout.shimmer_native_full)

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 26.dp, end = 20.dp)
                .background(color = Color7157D9, shape = CircleShape)
                .safeClick(shape = CircleShape) { onNextAction() },
            contentAlignment = Alignment.Center
        ) {
            ImageResource(
                imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_next),
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier.size(NEXT_BUTTON_SIZE)
            )
        }
    }
}
