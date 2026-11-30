/**
 * FocusDimActions.kt
 * Thin action over FocusDimController.kt: dims every section except the
 * caret's while focus mode is on, following the caret as it moves.
 */
package com.lewisisworking.chevronlists

import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys

class ToggleFocusDimAction : MarkdownEditorAction(
    "CL: Toggle Focus Mode (Dim)", "Dim every section except the caret's; follows the caret"
) {
    override fun actionPerformed(e: AnActionEvent) {
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return
        FocusDimController.toggle(editor)
    }
}
