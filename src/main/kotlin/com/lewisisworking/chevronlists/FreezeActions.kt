/**
 * FreezeActions.kt
 * Freeze and Unfreeze Section, plus the save-time warning. VS Code warns on
 * every save of a document containing a frozen section and offers Unfreeze.
 */
package com.lewisisworking.chevronlists

import com.intellij.codeInsight.hint.HintManager
import com.intellij.notification.NotificationAction
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.editor.Document
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.fileEditor.FileDocumentManagerListener
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectLocator

private fun changeSectionFreeze(
    e: AnActionEvent,
    title: String,
    change: (List<String>, Int) -> List<String>?,
    unchanged: String,
    done: String,
) {
    val editor = e.getData(CommonDataKeys.EDITOR) ?: return
    val hints  = HintManager.getInstance()
    val lines  = documentLines(editor)
    val header = headerAtOrAbove(lines, editor.caretModel.logicalPosition.line)
        ?: return hints.showInformationHint(editor, "CL: No section found at cursor")
    val after  = change(lines, header) ?: return hints.showInformationHint(editor, unchanged)
    WriteCommandAction.runWriteCommandAction(e.project, title, null, { replaceChangedLines(editor.document, lines, after) })
    hints.showInformationHint(editor, done)
}

class FreezeSectionAction : MarkdownEditorAction(
    "CL: Freeze Section", "Mark this section as frozen, so that saving it warns"
) {
    override fun actionPerformed(e: AnActionEvent) = changeSectionFreeze(e, "Freeze Section", ::withSectionFrozen,
        "CL: Section is already frozen", "CL: Section frozen")
}

class UnfreezeSectionAction : MarkdownEditorAction(
    "CL: Unfreeze Section", "Remove the freeze from this section"
) {
    override fun actionPerformed(e: AnActionEvent) = changeSectionFreeze(e, "Unfreeze Section", ::withSectionUnfrozen,
        "CL: Section is not frozen", "CL: Section unfrozen")
}

/** Unfreezes the section called [name], looked up when the notification action runs. */
internal fun unfreezeSectionNamed(project: Project?, document: Document, name: String) {
    val lines  = document.text.split("\n")
    val header = sectionNamed(lines, name) ?: return
    val after  = withSectionUnfrozen(lines, header) ?: return
    WriteCommandAction.runWriteCommandAction(project, "Unfreeze Section", null, { replaceChangedLines(document, lines, after) })
}

class FrozenSectionSaveListener : FileDocumentManagerListener {
    override fun beforeDocumentSaving(document: Document) {
        if (!document.charsSequence.contains(FROZEN_MARKER)) return
        val file = FileDocumentManager.getInstance().getFile(document) ?: return
        if (!file.isValid || !file.name.endsWith(".md")) return
        val name    = firstFrozenSectionName(document.text.split("\n")) ?: return
        val project = ProjectLocator.getInstance().guessProjectForFile(file)
        val group   = NotificationGroupManager.getInstance().getNotificationGroup("Chevron Lists")
        group.createNotification("CL: \"$name\" is frozen - use CL: Unfreeze Section to edit it", NotificationType.WARNING)
            .addAction(NotificationAction.createSimpleExpiring("Unfreeze Section") { unfreezeSectionNamed(project, document, name) })
            .notify(project)
    }
}
