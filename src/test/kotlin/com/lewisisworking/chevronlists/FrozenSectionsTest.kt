/**
 * FrozenSectionsTest.kt
 * Pure logic of section freezes and the first frozen section named for a save warning.
 */
package com.lewisisworking.chevronlists

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FrozenSectionsTest {

    @Test fun `freezing writes the marker below the header`() {
        assertEquals(listOf("> A", ">> [frozen]", ">> - a"), withSectionFrozen(listOf("> A", ">> - a"), 0))
    }

    @Test fun `a frozen section cannot be frozen again`() {
        assertNull(withSectionFrozen(listOf("> A", ">> [frozen]"), 0))
        assertNull(withSectionFrozen(listOf("> A", ">> - a", ">> [frozen]"), 0))
    }

    @Test fun `unfreezing removes the marker`() {
        assertEquals(listOf("> A", ">> - a"), withSectionUnfrozen(listOf("> A", ">> [frozen]", ">> - a"), 0))
    }

    @Test fun `unfreezing finds a marker lower in the section`() {
        assertEquals(listOf("> A", ">> - a"), withSectionUnfrozen(listOf("> A", ">> - a", ">> [frozen]"), 0))
    }

    @Test fun `unfreezing only looks in its own section`() {
        assertNull(withSectionUnfrozen(listOf("> A", ">> - a", "> B", ">> [frozen]"), 0))
    }

    @Test fun `the first frozen section is named for the one save warning`() {
        val lines = listOf("> A", ">> - a", "> B", ">> [frozen]", "> C", ">> [frozen]")
        assertEquals("B", firstFrozenSectionName(lines))
    }

    @Test fun `a file without a frozen section has no warning target`() {
        assertNull(firstFrozenSectionName(listOf("> A", ">> - a", "> B", ">> - b")))
    }

    @Test fun `a marker outside a section is not a frozen section`() {
        assertNull(firstFrozenSectionName(listOf("prose", ">> [frozen]", "> A", ">> - a")))
    }

    @Test fun `a line inside a frozen section is detected`() {
        assertTrue(isSectionFrozen(listOf("> A", ">> - a", ">> [frozen]"), 1))
    }

    @Test fun `a line in another section is not detected as frozen`() {
        assertFalse(isSectionFrozen(listOf("> A", ">> - a", "> B", ">> [frozen]"), 1))
    }

    @Test fun `a line before any header is not detected as frozen`() {
        assertFalse(isSectionFrozen(listOf("prose", "> A", ">> [frozen]"), 0))
    }

    @Test fun `an out of range line is not detected as frozen`() {
        assertFalse(isSectionFrozen(listOf("> A", ">> [frozen]"), 9))
    }
}
