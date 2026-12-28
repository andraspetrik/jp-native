package io.github.andraspetrik.jpnative.core

import platform.UIKit.UIDevice

internal actual val platformName: String =
    UIDevice.currentDevice.run { "$systemName $systemVersion" }
