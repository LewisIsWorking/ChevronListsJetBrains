/**
 * ReadingModeTest.kt
 * Plain JUnit 4 tests for the reading-mode content check.
 */
package com.lewisisworking.chevronlists

import org.junit.Test
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue

class ReadingModeTest {

    @Test fun `blank files have no reading content`() {
        assertFalse(hasReadingContent(listOf("", "plain notes"), "-"))
    }

    @Test fun `a section header has reading content`() {
        assertTrue(hasReadingContent(listOf("> Today"), "-"))
    }

    @Test fun `a bullet item has reading content`() {
        assertTrue(hasReadingContent(listOf(">> - Review the list"), "-"))
    }

    @Test fun `a numbered item has reading content`() {
        assertTrue(hasReadingContent(listOf(">> 1. Review the list"), "-"))
    }
}
