/**
 * ReadingModeAction.kt
 * Thin action over ReadingModeLauncher.kt. VS Code shows reading mode in a
 * live-updating webview; IntelliJ opens the same styled page in the system
 * browser. Re-invoke after edits to refresh the page.
 */
package com.lewisisworking.chevronlists

import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys

class ReadingModeAction : MarkdownEditorAction(
    "CL: Reading Mode", "Open this file as a styled reading page in the system browser"
) {
    override fun actionPerformed(e: AnActionEvent) {
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return
        ReadingModeLauncher.open(editor)
    }
}
