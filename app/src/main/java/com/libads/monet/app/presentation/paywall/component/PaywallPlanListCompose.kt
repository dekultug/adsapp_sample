package com.libads.monet.app.presentation.paywall.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.flow.billing.PaywallPlan
import com.libads.monet.flow.billing.PlanPeriod

@Preview(showBackground = true)
@Composable
fun PaywallPlanList(
    plans: List<PaywallPlan> = emptyList(),
    selectedPeriod: PlanPeriod = PlanPeriod.YEARLY,
    modifier: Modifier = Modifier,
    onSelect: (PlanPeriod) -> Unit = {}
) {
    Row(
        modifier = modifier
            .padding(top = 12.dp)
            .height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        plans.forEach { plan ->
            PaywallPlanItem(
                plan = plan,
                selected = plan.period == selectedPeriod,
                onClick = { onSelect(plan.period) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }
    }
}
