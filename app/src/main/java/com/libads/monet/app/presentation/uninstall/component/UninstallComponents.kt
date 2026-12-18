package com.libads.monet.app.presentation.uninstall.component

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.R as FlowR
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.SimpleTextField
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.Color7157D9

private val OUTLINE_SHAPE = RoundedCornerShape(24.dp)
private val BOX_SIZE = 20.dp
private val BOX_SHAPE = RoundedCornerShape(5.dp)
private val INPUT_HEIGHT = 92.dp
private val INPUT_SHAPE = RoundedCornerShape(16.dp)

@Composable
fun BackButton(modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    ImageResource(
        imageVector = ImageVector.vectorResource(R.drawable.ic_direct_left),
        colorFilter = ColorFilter.tint(AppTheme.colors.textPrimary),
        modifier = modifier
            .size(40.dp)
            .safeClick(shape = CircleShape) { onClick() }
            .padding(8.dp)
    )
}

@Composable
fun UninstallActions(
    @StringRes outlineTextRes: Int,
    @StringRes textRes: Int,
    modifier: Modifier = Modifier,
    outlineEnabled: Boolean = true,
    onOutlineClick: () -> Unit = {},
    onTextClick: () -> Unit = {},
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = stringResource(outlineTextRes),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodySmall.copy(
                color = if (outlineEnabled) AppTheme.colors.accent else AppTheme.colors.textTertiary,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 1.dp, color = if (outlineEnabled) Color7157D9 else AppTheme.colors.textTertiary, shape = OUTLINE_SHAPE)
                .then(if (outlineEnabled) Modifier.safeClick(shape = OUTLINE_SHAPE) { onOutlineClick() } else Modifier)
                .padding(vertical = 13.dp)
        )
        Text(
            text = stringResource(textRes),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontWeight = FontWeight.Medium, fontSize = 15.sp),
            modifier = Modifier
                .fillMaxWidth()
                .safeClick { onTextClick() }
                .padding(vertical = 10.dp)
        )
    }
}

@Composable
fun UninstallReasonItem(
    @StringRes labelRes: Int,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .safeClick(shape = RoundedCornerShape(8.dp)) { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(BOX_SIZE)
                .background(color = if (checked) Color7157D9 else Color.Transparent, shape = BOX_SHAPE)
                .border(width = 1.dp, color = if (checked) Color7157D9 else AppTheme.colors.textTertiary, shape = BOX_SHAPE),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                ImageResource(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_tick_black),
                    colorFilter = ColorFilter.tint(Color.White),
                    modifier = Modifier.padding(3.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textPrimary, fontSize = 14.sp, lineHeight = 20.sp)
        )
    }
}

@Composable
fun UninstallOtherInput(
    text: String,
    maxLength: Int,
    modifier: Modifier = Modifier,
    onTextChange: (String) -> Unit = {},
) {
    val colors = AppTheme.colors
    val textStyle = MaterialTheme.typography.bodySmall.copy(color = colors.textPrimary, fontSize = 14.sp, lineHeight = 20.sp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = colors.inputBackground, shape = INPUT_SHAPE)
            .padding(12.dp)
    ) {
        SimpleTextField(
            value = text,
            onValueChange = onTextChange,
            textStyle = textStyle,
            placeholderText = stringResource(FlowR.string.monet_flow_uninstall_other_hint),
            placeholderStyle = textStyle.copy(color = colors.textTertiary),
            cursorBrush = SolidColor(Color7157D9),
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
            isCenter = false,
            modifier = Modifier.height(INPUT_HEIGHT)
        )
        Text(
            text = stringResource(FlowR.string.monet_flow_uninstall_other_counter, text.length, maxLength),
            style = MaterialTheme.typography.labelSmall.copy(color = colors.textTertiary, fontSize = 12.sp),
            modifier = Modifier.align(Alignment.End)
        )
    }
}
