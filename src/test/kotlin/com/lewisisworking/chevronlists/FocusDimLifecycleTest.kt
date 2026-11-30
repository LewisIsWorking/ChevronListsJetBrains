/**
 * FocusDimLifecycleTest.kt
 * Structural regression guard for focus-mode editor cleanup.
 */
package com.lewisisworking.chevronlists

import org.junit.Test
import org.junit.Assert.assertTrue
import java.io.File

class FocusDimLifecycleTest {

    @Test
    fun `focus dim releases sessions when an editor closes`() {
        val source = File("src/main/kotlin/com/lewisisworking/chevronlists/FocusDimActions.kt").readText()
        assertTrue("Focus mode must listen for editor release", source.contains("EditorFactoryListener"))
        assertTrue("Focus mode must stop on editor release", source.contains("editorReleased"))
    }
}
