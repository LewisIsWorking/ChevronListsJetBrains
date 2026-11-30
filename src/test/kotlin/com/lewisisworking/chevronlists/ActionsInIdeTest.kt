/**
 * ActionsInIdeTest.kt
 * Runs the plugin's actions inside a real (headless) IDE: a markdown file is
 * opened in an editor, the action is invoked by its plugin.xml id, and the
 * resulting text and caret are checked. The pure logic has its own unit tests;
 * these prove the IDE side - registration, caret handling, document writes and
 * the paste hook - actually works.
 */
package com.lewisisworking.chevronlists

import com.intellij.lang.folding.LanguageFolding
import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.IdeActions
import com.intellij.openapi.editor.LogicalPosition
import com.intellij.openapi.ide.CopyPasteManager
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import java.awt.datatransfer.DataFlavor
import java.awt.datatransfer.StringSelection

class ActionsInIdeTest : BasePlatformTestCase() {

    private fun open(text: String) {
        myFixture.configureByText("notes.md", text)
    }

    private fun run(actionId: String) {
        myFixture.performEditorAction(actionId)
    }

    // Move Item Up / Down
    fun `test move item down carries its children and follows the caret`() {
        open("> H\n>> - <caret>a\n>>> - a1\n>> - b")
        run("ChevronLists.MoveItemDown")
        myFixture.checkResult("> H\n>> - b\n>> - <caret>a\n>>> - a1")
    }

    fun `test move item up swaps with the previous sibling`() {
        open("> H\n>> - a\n>> - <caret>b")
        run("ChevronLists.MoveItemUp")
        myFixture.checkResult("> H\n>> - <caret>b\n>> - a")
    }

    fun `test move item does nothing for the first item`() {
        open("> H\n>> - <caret>a\n>> - b")
        run("ChevronLists.MoveItemUp")
        myFixture.checkResult("> H\n>> - <caret>a\n>> - b")
    }

    fun `test move item to top and bottom of section`() {
        open("> H\n>> - a\n>> - b\n>> - <caret>c\n>>> - c1")
        run("ChevronLists.MoveItemToTop")
        myFixture.checkResult("> H\n>> - <caret>c\n>>> - c1\n>> - a\n>> - b")
        run("ChevronLists.MoveItemToBottom")
        myFixture.checkResult("> H\n>> - a\n>> - b\n>> - <caret>c\n>>> - c1")
    }

    // Promote Item to Header / Demote Header to Item
    fun `test promote an item to a header and demote it back`() {
        open("> A\n>> - a1\n>> - <caret>a2\n>> - a3")
        run("ChevronLists.PromoteItemToHeader")
        assertEquals("> A\n>> - a1\n> a2\n>> - a3", myFixture.editor.document.text)
        run("ChevronLists.DemoteHeaderToItem")
        assertEquals("> A\n>> - a1\n>> - a2\n>> - a3", myFixture.editor.document.text)
    }

    // Move Section Up / Down
    fun `test move section down swaps it with the next section and follows the caret`() {
        open("> A\n>> - <caret>a1\n\n> B\n>> - b1")
        run("ChevronLists.MoveSectionDown")
        myFixture.checkResult("> B\n>> - b1\n\n> A\n>> - <caret>a1")
    }

    fun `test move section up swaps it with the previous section`() {
        open("> A\n>> - a1\n\n> <caret>B\n>> - b1")
        run("ChevronLists.MoveSectionUp")
        myFixture.checkResult("> <caret>B\n>> - b1\n\n> A\n>> - a1")
    }

    // Duplicate / Delete Section
    fun `test duplicate section inserts a copy below`() {
        open("> A\n>> - <caret>a1\n\n> B\n>> - b1")
        run("ChevronLists.DuplicateSection")
        assertEquals("> A\n>> - a1\n\n> A\n>> - a1\n\n> B\n>> - b1", myFixture.editor.document.text)
    }

    fun `test delete section removes it and puts the caret on the next section`() {
        open("> A\n>> - <caret>a1\n\n> B\n>> - b1")
        run("ChevronLists.DeleteSection")
        myFixture.checkResult("<caret>> B\n>> - b1")
    }

    fun `test deleting the only section leaves an empty file`() {
        open("> A\n>> - <caret>a1")
        run("ChevronLists.DeleteSection")
        assertEquals("", myFixture.editor.document.text)
    }

    // Copy Section
    private fun clipboard() = CopyPasteManager.getInstance().getContents<String>(DataFlavor.stringFlavor)

    fun `test copy section as markdown puts a heading and list on the clipboard`() {
        open("> Steps\n>> 1. <caret>mix\n>>> - flour\n\n> Next\n>> - x")
        run("ChevronLists.CopySectionAsMarkdown")
        assertEquals("## Steps\n\n1. mix\n   - flour", clipboard())
        assertEquals("> Steps\n>> 1. mix\n>>> - flour\n\n> Next\n>> - x", myFixture.editor.document.text)
    }

    fun `test copy section as plain text`() {
        open("> Steps\n>> 1. <caret>mix\n>>> - flour")
        run("ChevronLists.CopySectionAsPlainText")
        assertEquals("Steps\n\nmix\nflour", clipboard())
    }

    // Sort
    fun `test sort keeps children with their parent`() {
        open("> H\n>> - <caret>b\n>>> - x\n>> - a\n>>> - y")
        run("ChevronLists.SortItemsAscending")
        assertEquals("> H\n>> - a\n>>> - y\n>> - b\n>>> - x", myFixture.editor.document.text)
    }

    fun `test sort descending`() {
        open("> H\n>> - <caret>a\n>> - c\n>> - b")
        run("ChevronLists.SortItemsDescending")
        assertEquals("> H\n>> - c\n>> - b\n>> - a", myFixture.editor.document.text)
    }

    // Renumber and convert
    fun `test renumber counts nested lists separately`() {
        open("> H\n>> 3. <caret>a\n>>> 5. a1\n>> 7. b\n>>> 2. b1")
        run("ChevronLists.RenumberItems")
        assertEquals("> H\n>> 1. a\n>>> 1. a1\n>> 2. b\n>>> 1. b1", myFixture.editor.document.text)
    }

    fun `test bullets convert to numbers and back`() {
        open("> H\n>> - <caret>a\n>> - b")
        run("ChevronLists.ConvertBulletsToNumbered")
        assertEquals("> H\n>> 1. a\n>> 2. b", myFixture.editor.document.text)
        run("ChevronLists.ConvertNumberedToBullets")
        assertEquals("> H\n>> - a\n>> - b", myFixture.editor.document.text)
    }

    // Go to Section (the popup itself cannot open in a headless IDE)
    fun `test go to section is registered and jumps to the chosen header`() {
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.GoToSection"))
        open("> One\n>> - <caret>a\n> Two\n>> - b")
        val entries = sectionEntries(myFixture.editor.document.text.split("\n"), "-")
        assertEquals(listOf("One  (1 item)", "Two  (1 item)"), entries.map { it.label })
        GoToSectionAction.jumpTo(myFixture.editor, entries[1])
        assertEquals(LogicalPosition(2, 0), myFixture.editor.caretModel.logicalPosition)
    }

    // Statistics and Kanban (the hint and dialogs cannot show in a headless IDE)
    fun `test statistics and kanban actions are registered`() {
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.QuickStats"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.ShowStatistics"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.ShowKanban"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.ShowDependencyGraph"))
    }

    // AI assist (a real request needs a key and the network)
    fun `test ai assist actions are registered`() {
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.SuggestItems"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.SummariseSection"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.ExpandItem"))
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.RewriteItem"))
    }

    // Filter by Tag (the popups cannot open in a headless IDE)
    fun `test filter by tag is registered and jumps to the tagged item`() {
        assertNotNull(ActionManager.getInstance().getAction("ChevronLists.FilterByTag"))
        open("> One\n>> - <caret>a #x\n> Two\n>> - b #x #y")
        val hits = tagHits(myFixture.editor.document.text.split("\n"), "-")
        assertEquals(listOf("x" to 2, "y" to 1), tagCounts(hits))
        FilterByTagAction.jumpTo(myFixture.editor, hits.last { it.tag == "x" })
        assertEquals(LogicalPosition(3, 0), myFixture.editor.caretModel.logicalPosition)
    }

    // Section folding
    fun `test each section folds with its item count`() {
        open("> One\n>> - <caret>a\n>> - b\n\n> Two\n>> - c")
        val file = myFixture.file
        assertEquals("Markdown", file.language.id)
        // Registered for markdown files, alongside the Markdown plugin's own builder
        assertTrue(LanguageFolding.INSTANCE.allForLanguage(file.language).any { it is ChevronFoldingBuilder })

        val document = myFixture.editor.document
        val folds = ChevronFoldingBuilder().buildFoldRegions(file, document, false)
        assertEquals(listOf("> One (2 items)", "> Two (1 item)"), folds.map { it.placeholderText })
        // The first fold covers "> One" to "b", leaving the blank line before "> Two" visible
        assertEquals(0, folds[0].range.startOffset)
        assertEquals(document.getLineEndOffset(2), folds[0].range.endOffset)
    }

    // Every builder for markdown together, as Collapse All sees them. A chevron
    // section is also a markdown block quote, and the Markdown plugin folds
    // that too: the outermost fold of each section must be ours, or Collapse
    // All shows "block quote: > One ..." and the item count is never seen.
    fun `test collapse all shows the section fold, not the markdown block quote`() {
        open("> One\n>> - <caret>a\n>> - b\n\n> Two\n>> - c\n>>> - c1")
        val file = myFixture.file
        val builder = LanguageFolding.INSTANCE.forLanguage(file.language)
        val all = LanguageFolding.buildFoldingDescriptors(builder, file, myFixture.editor.document, false)
        val outermost = all.filter { d -> all.none { o -> o.range != d.range && o.range.contains(d.range) } }
        assertEquals(listOf("> One (2 items)", "> Two (2 items)"), outermost.map { it.placeholderText })
    }

    // Archive done items
    fun `test archive moves done blocks into a new archive`() {
        open("> Tasks\n>> - [x] <caret>a\n>>> - a1\n>> - [ ] b")
        run("ChevronLists.ArchiveDone")
        assertEquals("> Tasks\n>> - [ ] b\n\n> Archive\n>> - [x] a\n>>> - a1", myFixture.editor.document.text)
    }

    // Mark all done / undone
    fun `test mark all done and undone in the section`() {
        open("> H\n>> - [ ] <caret>a\n>> - b\n>> 2. [x] c\n> Other\n>> - [ ] z")
        run("ChevronLists.MarkAllDone")
        assertEquals("> H\n>> - [x] a\n>> - b\n>> 2. [x] c\n> Other\n>> - [ ] z", myFixture.editor.document.text)
        run("ChevronLists.MarkAllUndone")
        assertEquals("> H\n>> - [ ] a\n>> - b\n>> 2. [ ] c\n> Other\n>> - [ ] z", myFixture.editor.document.text)
    }

    // Duplicate
    fun `test duplicate copies the block below and renumbers the rest`() {
        open("> H\n>> 1. <caret>a\n>>> - a1\n>> 2. b")
        run("ChevronLists.DuplicateItem")
        myFixture.checkResult("> H\n>> 1. a\n>>> - a1\n>> 2. <caret>a\n>>> - a1\n>> 3. b")
    }

    // Header navigation
    fun `test jump to next and previous header`() {
        open("> One\n>> - <caret>a\n> Two\n>> - b")
        run("ChevronLists.JumpToNextHeader")
        assertEquals(2, myFixture.editor.caretModel.logicalPosition.line)
        run("ChevronLists.JumpToPreviousHeader")
        assertEquals(0, myFixture.editor.caretModel.logicalPosition.line)
    }

    // Paste lines as items (the copyPastePreProcessor)
    fun `test pasting several lines into an item makes each its own item`() {
        open("> H\n>> - <caret>")
        CopyPasteManager.getInstance().setContents(StringSelection("one\ntwo\nthree"))
        run(IdeActions.ACTION_EDITOR_PASTE)
        assertEquals("> H\n>> - one\n>> - two\n>> - three", myFixture.editor.document.text)
    }

    fun `test pasting a single line is an ordinary paste`() {
        open("> H\n>> - <caret>")
        CopyPasteManager.getInstance().setContents(StringSelection("just one"))
        run(IdeActions.ACTION_EDITOR_PASTE)
        assertEquals("> H\n>> - just one", myFixture.editor.document.text)
    }

    fun `test the paste setting turns it off`() {
        val state = ChevronListsSettings.getInstance().state
        state.pasteLinesAsItems = false
        try {
            open("> H\n>> - <caret>")
            CopyPasteManager.getInstance().setContents(StringSelection("one\ntwo"))
            run(IdeActions.ACTION_EDITOR_PASTE)
            // An ordinary paste: the IDE may indent the second line to the caret
            // column, but it must not become an item
            val lines = myFixture.editor.document.text.split("\n")
            assertEquals(listOf("> H", ">> - one", "two"), lines.map { it.trim() })
            assertNull(parseBullet(lines[2], "-"))
        } finally {
            state.pasteLinesAsItems = true
        }
    }

    // Toggle Done, the oldest action, as a smoke test of the existing bridges
    fun `test toggle done on the current item`() {
        open("> H\n>> - <caret>task")
        run("ChevronLists.ToggleDone")
        assertEquals("> H\n>> - [x] task", myFixture.editor.document.text)
    }
}
