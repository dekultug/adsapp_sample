package com.libads.monet.app.presentation.paywall.component

import androidx.compose.animation.animateColorAsState
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextMotion
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.presentation.paywall.model.getResLabel
import com.libads.monet.app.presentation.paywall.model.getResUnit
import com.libads.monet.flow.billing.PaywallPlan
import com.libads.monet.flow.billing.PlanPeriod
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.app.ui.theme.ColorD7820C
import com.libads.monet.app.ui.theme.ColorE6BB72

private val CARD_SHAPE = RoundedCornerShape(16.dp)
private val BADGE_SHAPE = RoundedCornerShape(50)
private val CHECK_SIZE = 20.dp
private const val SAVE_BADGE_OFFSET_DP = -11

@Preview(showBackground = true)
@Composable
fun PaywallPlanItem(
    plan: PaywallPlan = PaywallPlan("yearly", PlanPeriod.YEARLY, "$39.99", "$0.77", 85),
    selected: Boolean = true,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val borderColor by animateColorAsState(if (selected) Color7157D9 else AppTheme.colors.outline, label = "plan_border")

    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = AppTheme.colors.surfaceVariant, shape = CARD_SHAPE)
                .border(width = if (selected) 1.dp else 1.dp, color = borderColor, shape = CARD_SHAPE)
                .safeClick(shape = CARD_SHAPE) { onClick() }
                .padding(horizontal = 6.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = stringResource(plan.period.getResLabel()),
                style = MaterialTheme.typography.titleSmall.copy(color = AppTheme.colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            )
            Text(
                text = plan.price,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleLarge.copy(color = AppTheme.colors.accent, fontWeight = FontWeight.Bold, fontSize = 16.sp),
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = stringResource(plan.period.getResUnit()),
                style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontSize = 12.sp)
            )
            Text(
                text = when (val perWeek = plan.pricePerWeek) {
                    null -> stringResource(R.string.paywall_billed_weekly)
                    else -> if (plan.period == PlanPeriod.YEARLY) stringResource(R.string.paywall_only_per_week, perWeek)
                    else stringResource(R.string.paywall_price_per_week, perWeek)
                },
                textAlign = TextAlign.Center,
                maxLines = 1,
                style = MaterialTheme.typography.bodySmall.copy(textMotion = TextMotion.Animated, color = AppTheme.colors.textSecondary, fontSize = 11.sp),
                modifier = Modifier
                    .padding(top = 4.dp)
                    .basicMarquee(iterations = Int.MAX_VALUE)
            )
        }

        plan.savePercent?.let { percent ->
            Text(
                text = stringResource(R.string.paywall_save_percent, percent),
                style = MaterialTheme.typography.labelSmall.copy(color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = SAVE_BADGE_OFFSET_DP.dp)
                    .background(brush = Brush.verticalGradient(listOf(ColorE6BB72, ColorD7820C)), shape = BADGE_SHAPE)
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            )
        }

        if (selected) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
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
        }
    }
}
