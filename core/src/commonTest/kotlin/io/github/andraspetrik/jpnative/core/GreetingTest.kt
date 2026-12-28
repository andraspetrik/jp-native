package io.github.andraspetrik.jpnative.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GreetingTest {
    @Test
    fun greetsThePlatform() {
        assertTrue(platformName.isNotBlank())
        assertEquals("Hello, $platformName!", greeting())
    }
}
