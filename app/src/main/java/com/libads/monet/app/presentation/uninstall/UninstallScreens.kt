package com.libads.monet.app.presentation.uninstall

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.R as FlowR
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.app.presentation.uninstall.component.BackButton
import com.libads.monet.app.presentation.uninstall.component.UninstallActions
import com.libads.monet.app.presentation.uninstall.component.UninstallOtherInput
import com.libads.monet.app.presentation.uninstall.component.UninstallReasonItem
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.themedRes
import com.libads.monet.flow.uninstall.UninstallConfirmActions
import com.libads.monet.flow.uninstall.UninstallConfirmUiState
import com.libads.monet.flow.uninstall.UninstallReasonActions
import com.libads.monet.flow.uninstall.UninstallReasonUiState

private const val ILLUSTRATION_WIDTH_FRACTION = 0.78f

@Composable
fun UninstallConfirmScreen(state: UninstallConfirmUiState, actions: UninstallConfirmActions) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        BackButton(onClick = actions.back, modifier = Modifier.padding(start = 8.dp, top = 8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            ImageResource(
                painter = painterResource(themedRes(R.drawable.bg_uninstall, R.drawable.bg_uninstall_dark)),
                modifier = Modifier.fillMaxWidth(ILLUSTRATION_WIDTH_FRACTION)
            )
            Text(
                text = stringResource(FlowR.string.monet_flow_uninstall_confirm_message),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium.copy(color = AppTheme.colors.textPrimary, fontSize = 16.sp, lineHeight = 24.sp)
            )
        }
        state.nativeAd?.invoke()
        UninstallActions(
            outlineTextRes = FlowR.string.monet_flow_uninstall_keep,
            textRes = FlowR.string.monet_flow_uninstall_anyway,
            onOutlineClick = actions.keep,
            onTextClick = actions.uninstallAnyway,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun UninstallReasonScreen(state: UninstallReasonUiState, actions: UninstallReasonActions) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        BackButton(onClick = actions.back, modifier = Modifier.padding(start = 8.dp, top = 8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = stringResource(FlowR.string.monet_flow_uninstall_reason_title),
                style = MaterialTheme.typography.titleMedium.copy(
                    color = AppTheme.colors.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    lineHeight = 30.sp
                ),
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )
            state.reasons.forEach { reason ->
                UninstallReasonItem(
                    labelRes = reason.label,
                    checked = reason.id in state.selected,
                    onClick = { actions.toggle(reason) }
                )
            }
            if (state.isOtherSelected) {
                UninstallOtherInput(
                    text = state.otherText,
                    maxLength = state.otherMaxLength,
                    onTextChange = actions.changeOtherText,
                    modifier = Modifier.padding(start = 34.dp, top = 4.dp, bottom = 12.dp)
                )
            }
        }
        UninstallActions(
            outlineTextRes = FlowR.string.monet_flow_uninstall_action,
            textRes = FlowR.string.monet_flow_uninstall_cancel,
            outlineEnabled = state.canSubmit,
            onOutlineClick = actions.uninstall,
            onTextClick = actions.cancel,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
