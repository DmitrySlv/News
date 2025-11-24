package com.dscreate_app.news.presentation.screens.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.dscreate_app.news.R
import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.entity.Language

@Composable
fun Language.toReadableFormat(): String {
    return when(this) {
        Language.ENGLISH -> stringResource(R.string.english)
        Language.RUSSIAN -> stringResource(R.string.russian)
        Language.FRENCH -> stringResource(R.string.french)
        Language.GERMAN -> stringResource(R.string.deutsch)
    }
}

@Composable
fun Interval.toReadableFormat(): String {
    return when(this) {
        Interval.MIN_15 -> stringResource(R.string._15_minutes)
        Interval.MIN_30 -> stringResource(R.string._30_minutes)
        Interval.HOUR_1 -> stringResource(R.string._1_hour)
        Interval.HOUR_2 -> stringResource(R.string._2_hours)
        Interval.HOUR_4 -> stringResource(R.string._4_hours)
        Interval.HOUR_8 -> stringResource(R.string._8_hours)
        Interval.HOUR_24 -> stringResource(R.string._24_hours)
    }
}