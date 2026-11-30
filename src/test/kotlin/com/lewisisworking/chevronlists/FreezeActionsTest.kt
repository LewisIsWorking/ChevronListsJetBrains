/**
 * FreezeActionsTest.kt
 * Runs Freeze and Unfreeze Section in a headless IDE and saves documents to
 * check the one-per-save warning and its named-section Unfreeze action.
 */
package com.lewisisworking.chevronlists

import com.intellij.notification.Notification
import com.intellij.notification.Notifications
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.editor.Document
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.testFramework.PlatformTestUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

class FreezeActionsTest : BasePlatformTestCase() {

    private fun text() = myFixture.editor.document.text

    private fun warnings(): MutableList<String> {
        val seen = mutableListOf<String>()
        project.messageBus.connect(testRootDisposable).subscribe(Notifications.TOPIC, object : Notifications {
            override fun notify(notification: Notification) { seen += notification.content }
        })
        return seen
    }

    private fun append(document: Document, added: String) =
        WriteCommandAction.runWriteCommandAction(project) { document.insertString(document.textLength, added) }

    private fun save(document: Document) {
        FileDocumentManager.getInstance().saveDocument(document)
        PlatformTestUtil.dispatchAllEventsInIdeEventQueue()
    }

    fun `test freezing adds the marker to the section at the cursor`() {
        myFixture.configureByText("notes.md", "> A\n>> - a<caret>\n> B\n")
        myFixture.performEditorAction("ChevronLists.FreezeSection")
        assertEquals("> A\n>> [frozen]\n>> - a\n> B\n", text())
    }

    fun `test freezing outside a section changes nothing`() {
        myFixture.configureByText("notes.md", "prose<caret>\n> A\n")
        myFixture.performEditorAction("ChevronLists.FreezeSection")
        assertEquals("prose\n> A\n", text())
    }

    fun `test freezing an already frozen section changes nothing`() {
        myFixture.configureByText("notes.md", "> A\n>> [frozen]\n>> - a<caret>\n")
        myFixture.performEditorAction("ChevronLists.FreezeSection")
        assertEquals("> A\n>> [frozen]\n>> - a\n", text())
    }

    fun `test unfreezing removes the marker`() {
        myFixture.configureByText("notes.md", "> A\n>> [frozen]\n>> - a<caret>\n")
        myFixture.performEditorAction("ChevronLists.UnfreezeSection")
        assertEquals("> A\n>> - a\n", text())
    }

    fun `test unfreezing a section without the marker changes nothing`() {
        myFixture.configureByText("notes.md", "> A\n>> - a<caret>\n")
        myFixture.performEditorAction("ChevronLists.UnfreezeSection")
        assertEquals("> A\n>> - a\n", text())
    }

    fun `test saving a document with a frozen section warns even when edited elsewhere`() {
        val seen = warnings()
        myFixture.configureByText("notes.md", "> A\n>> [frozen]\n>> - a\n> B\n>> - b\n")
        val document = myFixture.editor.document
        append(document, ">> - c\n")
        save(document)
        assertEquals(1, seen.size)
        assertTrue(seen.single(), seen.single().contains("\"A\" is frozen"))
        assertTrue(seen.single(), seen.single().contains("Unfreeze Section"))
    }

    fun `test saving a document without a frozen section does not warn`() {
        val seen = warnings()
        myFixture.configureByText("notes.md", "> A\n>> - a\n")
        val document = myFixture.editor.document
        append(document, ">> - b\n")
        save(document)
        assertEquals(emptyList<String>(), seen)
    }

    fun `test only the first frozen section warns on a save`() {
        val seen = warnings()
        myFixture.configureByText("notes.md", "> A\n>> [frozen]\n> B\n>> [frozen]\n")
        val document = myFixture.editor.document
        append(document, ">> - c\n")
        save(document)
        assertEquals(1, seen.size)
        assertTrue(seen.single(), seen.single().contains("\"A\" is frozen"))
    }

    fun `test saving a non markdown document with the marker does not warn`() {
        val seen = warnings()
        myFixture.configureByText("notes.txt", "> A\n>> [frozen]\n>> - a\n")
        val document = myFixture.editor.document
        append(document, ">> - b\n")
        save(document)
        assertEquals(emptyList<String>(), seen)
    }

    fun `test the warning can unfreeze the section by name`() {
        myFixture.configureByText("notes.md", "> A\n>> - a\n> B\n>> [frozen]\n>> - b\n")
        unfreezeSectionNamed(project, myFixture.editor.document, "B")
        assertEquals("> A\n>> - a\n> B\n>> - b\n", text())
    }
}
