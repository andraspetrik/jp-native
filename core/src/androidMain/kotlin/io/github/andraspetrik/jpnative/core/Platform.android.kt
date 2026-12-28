package io.github.andraspetrik.jpnative.core

import android.os.Build

internal actual val platformName: String = "Android ${Build.VERSION.SDK_INT}"
