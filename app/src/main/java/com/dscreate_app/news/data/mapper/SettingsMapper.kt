package com.dscreate_app.news.data.mapper

import com.dscreate_app.news.domain.entity.RefreshConfig
import com.dscreate_app.news.domain.entity.Settings

fun Settings.toRefreshConfig(): RefreshConfig {
    return RefreshConfig(language, interval, wifiOnly)
}