package com.libads.monet.app.presentation.paywall.model

import androidx.annotation.StringRes
import com.libads.monet.app.R
import com.libads.monet.flow.billing.PlanPeriod


@StringRes
fun PlanPeriod.getResLabel(): Int = when (this) {
    PlanPeriod.WEEKLY -> R.string.paywall_weekly
    PlanPeriod.YEARLY -> R.string.paywall_yearly
    PlanPeriod.MONTHLY -> R.string.paywall_monthly
}

@StringRes
fun PlanPeriod.getResUnit(): Int = when (this) {
    PlanPeriod.WEEKLY -> R.string.paywall_per_week
    PlanPeriod.YEARLY -> R.string.paywall_per_year
    PlanPeriod.MONTHLY -> R.string.paywall_per_month
}
