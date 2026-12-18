package com.libads.monet.app.presentation.intro.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.libads.monet.app.R

enum class INTRO_TYPE(
    @DrawableRes val bgRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val contentRes: Int
) {
    INTRO_1(R.drawable.bg_intro_tarot, R.string.title_ob_1, R.string.content_ob_1),
    INTRO_2(R.drawable.bg_intro_birth_chart, R.string.title_ob_2, R.string.content_ob_2),
    INTRO_3(R.drawable.bg_intro_ask_ai, R.string.title_ob_3, R.string.content_ob_3),
    INTRO_4(R.drawable.bg_intro_palm, R.string.title_ob_4, R.string.content_ob_4);

}
