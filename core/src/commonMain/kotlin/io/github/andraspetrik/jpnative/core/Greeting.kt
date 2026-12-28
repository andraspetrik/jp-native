package io.github.andraspetrik.jpnative.core

internal expect val platformName: String

fun greeting(): String = "Hello, $platformName!"
