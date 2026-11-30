/**
 * FreezeParityWiringTest.kt
 * Structural regression guard for Freeze Section parity. Behaviour is covered by
 * FrozenSectionsTest and FreezeActionsTest once the feature is wired in.
 */
package com.lewisisworking.chevronlists

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class FreezeParityWiringTest {

    private fun source(name: String): String =
        File("src/main/kotlin/com/lewisisworking/chevronlists/$name").let {
            if (it.exists()) it.readText() else ""
        }

    @Test
    fun `freeze actions and save listener are registered`() {
        val pluginXml = File("src/main/resources/META-INF/plugin.xml").readText()
        assertTrue(pluginXml.contains("ChevronLists.FreezeSection"))
        assertTrue(pluginXml.contains("ChevronLists.UnfreezeSection"))
        assertTrue(pluginXml.contains("com.lewisisworking.chevronlists.FreezeSectionAction"))
        assertTrue(pluginXml.contains("com.lewisisworking.chevronlists.UnfreezeSectionAction"))
        assertTrue(pluginXml.contains("com.lewisisworking.chevronlists.FrozenSectionSaveListener"))
    }

    @Test
    fun `freeze marker logic stays pure and the IDE bridge owns the warning`() {
        val logic = source("FrozenSections.kt")
        assertTrue(logic.contains(">> [frozen]"))
        assertFalse(logic.contains("import com.intellij."))

        val actions = source("FreezeActions.kt")
        assertTrue(actions.contains("FileDocumentManagerListener"))
        assertTrue(actions.contains("Unfreeze Section"))
        assertTrue(actions.contains("is frozen - use CL: Unfreeze Section to edit it"))
    }
}
