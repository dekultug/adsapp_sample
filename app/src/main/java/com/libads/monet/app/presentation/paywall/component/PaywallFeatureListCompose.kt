package com.libads.monet.app.presentation.paywall.component

import androidx.compose.foundation.background
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.app.presentation.paywall.model.PAYWALL_FEATURE_TYPE
import com.libads.monet.app.presentation.paywall.model.getResLabel
import com.libads.monet.app.ui.theme.Color7157D9

private val CHECK_SIZE = 20.dp

@Preview(showBackground = true)
@Composable
fun PaywallFeatureList(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        PAYWALL_FEATURE_TYPE.entries.forEach { feature ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(CHECK_SIZE)
                        .background(color = Color7157D9, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    ImageResource(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_tick_black),
                        colorFilter = ColorFilter.tint(Color.White),
                        modifier = Modifier.padding(4.dp)
                    )
                }
                Text(
                    text = stringResource(feature.getResLabel()),
                    style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textPrimary, fontSize = 14.sp),
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
        }
    }
}
