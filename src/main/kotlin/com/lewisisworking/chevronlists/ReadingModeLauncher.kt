/**
 * ReadingModeLauncher.kt
 * Renders the current file as the styled standalone HTML page and opens it
 * in the system browser. Kept separate from the thin editor action.
 */
package com.lewisisworking.chevronlists

import com.intellij.codeInsight.hint.HintManager
import com.intellij.ide.BrowserUtil
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.fileEditor.FileDocumentManager
import java.io.IOException
import java.nio.file.Files

fun hasReadingContent(lines: List<String>, listPrefix: String): Boolean =
    lines.any { isHeader(it) || itemContent(it, listPrefix) != null }

object ReadingModeLauncher {
    fun open(editor: Editor) {
        val listPrefix = ChevronListsSettings.getInstance().state.listPrefix
        val lines = documentLines(editor)
        if (!hasReadingContent(lines, listPrefix)) {
            HintManager.getInstance().showInformationHint(editor, "CL: Nothing to read")
            return
        }
        val base = FileDocumentManager.getInstance().getFile(editor.document)?.nameWithoutExtension ?: "notes"
        try {
            val page = Files.createTempFile("$base-reading-", ".html")
            Files.writeString(page, fileAsHtml(lines, listPrefix, base))
            page.toFile().deleteOnExit()
            BrowserUtil.browse(page.toUri())
        } catch (failure: IOException) {
            HintManager.getInstance().showInformationHint(editor, "CL: Could not open reading mode: ${failure.message}")
        }
    }
}
