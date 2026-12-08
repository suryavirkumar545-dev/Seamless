package com.lagradost.cloudstream3.utils

import android.content.Context
import android.content.pm.PackageManager
import androidx.tvprovider.media.tv.TvContractCompat

fun isTvProviderAvailable(context: Context): Boolean {
    return context.packageManager.resolveContentProvider(TvContractCompat.AUTHORITY, 0) != null
}
