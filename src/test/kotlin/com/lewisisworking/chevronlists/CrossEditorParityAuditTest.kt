/**
 * CrossEditorParityAuditTest.kt
 * Regression guard for the 2026-11-30 command-title audit. Most VS Code
 * commands already have a JetBrains-native equivalent with a different title
 * or UI. This keeps those equivalents wired, including the visual dependency
 * graph delivered by this parity slice.
 */
package com.lewisisworking.chevronlists

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import java.io.File

class CrossEditorParityAuditTest {

    private val pluginXml = File("src/main/resources/META-INF/plugin.xml").readText()

    private val equivalents = mapOf(
        "chevron-lists.onEnter" to listOf("ChevronEnterHandler"),
        "chevron-lists.onTab" to listOf("ChevronLists.PromoteItem", "PromoteItemAction"),
        "chevron-lists.onShiftTab" to listOf("ChevronLists.DemoteItem", "DemoteItemAction"),
        "chevron-lists.toggleItemDone" to listOf("ChevronLists.ToggleDone", "ToggleDoneAction"),
        "chevron-lists.setItemColour" to listOf("ChevronLists.SetColourLabel", "SetColourLabelAction"),
        "chevron-lists.showWorkspaceStatistics" to listOf("ChevronLists.ShowWorkspaceStatistics", "ShowWorkspaceStatisticsAction"),
        "chevron-lists.enterReadingMode" to listOf("ChevronLists.ReadingMode", "ReadingModeAction"),
        "chevron-lists.moveItemToSection" to listOf("ChevronLists.MoveToList", "MoveToListAction"),
        "chevron-lists.toggleSummaryDecoration" to listOf("SectionSummaryInlayProvider"),
        "chevron-lists.toggleChecklistBar" to listOf("ChecklistProgressInlayProvider"),
        "chevron-lists.toggleWordGoalBar" to listOf("WordGoalInlayProvider"),
        "chevron-lists.toggleAgeHighlight" to listOf("ItemAgeInlayProvider"),
        "chevron-lists.toggleAllDecorations" to listOf(
            "SectionSummaryInlayProvider",
            "ChecklistProgressInlayProvider",
            "WordGoalInlayProvider",
            "ItemAgeInlayProvider",
        ),
        "chevron-lists.browseTemplates" to listOf("InsertTemplateAction", "ImportTemplatesAction"),
        "chevron-lists.showDependencyGraph" to listOf("ChevronLists.ShowDependencyGraph", "ShowDependencyGraphAction"),
        "chevron-lists.toggleFocusMode" to listOf("ChevronLists.ToggleFocusDim", "ToggleFocusDimAction"),
    )

    @Test
    fun `every audited VS Code command has a registered JetBrains equivalent`() {
        val missing = equivalents.flatMap { (command, evidence) ->
            evidence.filterNot { pluginXml.contains(it) }.map { "$command -> $it" }
        }
        assertEquals(emptyList<String>(), missing)
    }

    @Test
    fun `batch replace text remains deliberately excluded`() {
        assertFalse(pluginXml.contains("ChevronLists.BatchReplaceText"))
        assertFalse(pluginXml.contains("BatchReplaceTextAction"))
    }
}
