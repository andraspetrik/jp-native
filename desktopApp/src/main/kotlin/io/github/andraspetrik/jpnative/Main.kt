package io.github.andraspetrik.jpnative

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.github.andraspetrik.jpnative.ui.App

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "jp-native") {
        App()
    }
}
