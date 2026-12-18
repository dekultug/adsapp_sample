package com.libads.monet.app.presentation.language.model

import androidx.annotation.StringRes
import com.libads.monet.app.R
import com.libads.monet.flow.language.LanguageStep as LANGUAGE_STEP


@StringRes
fun LANGUAGE_STEP.getResDescription(isFromSplash: Boolean): Int = when (this) {
    LANGUAGE_STEP.PREPARING -> R.string.language_preparing
    LANGUAGE_STEP.PICK -> R.string.language_select_hint
    LANGUAGE_STEP.LOADING -> R.string.language_applying
    LANGUAGE_STEP.CONFIRM -> if (isFromSplash) R.string.language_confirm_hint else R.string.language_select_hint
}
