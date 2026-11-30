/**
 * AnthropicApiKeyAction.kt
 * Password-safe storage and the masked dialog used by CL: Set Anthropic API Key.
 */
package com.lewisisworking.chevronlists

import com.intellij.codeInsight.hint.HintManager
import com.intellij.credentialStore.CredentialAttributes
import com.intellij.credentialStore.generateServiceName
import com.intellij.ide.passwordSafe.PasswordSafe
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.ui.components.JBLabel
import com.intellij.util.ui.UIUtil
import com.intellij.util.ui.JBUI
import javax.swing.JComponent

/** The Anthropic API key, kept in the IDE's password safe rather than settings XML */
object AnthropicApiKey {
    private val attributes get() = CredentialAttributes(generateServiceName("Chevron Lists", "Anthropic API key"))

    /** The stored key, or blank. May be slow (OS keychain): keep it off the EDT where possible */
    var stored: String
        get() = PasswordSafe.instance.getPassword(attributes) ?: ""
        set(value) = PasswordSafe.instance.setPassword(attributes, value.trim().ifEmpty { null })

    /** The key to use: the stored one, else ANTHROPIC_API_KEY, else null */
    fun resolve(): String? = stored.ifBlank { System.getenv("ANTHROPIC_API_KEY") ?: "" }.ifBlank { null }
}

class SetAnthropicApiKeyAction : MarkdownEditorAction(
    "CL: Set Anthropic API Key",
    "Save or remove the Anthropic API key used by the AI commands"
) {
    override fun actionPerformed(e: AnActionEvent) {
        val dialog = ApiKeyDialog(e.project)
        if (!dialog.showAndGet()) return
        val key = dialog.value()
        AnthropicApiKey.stored = key
        val msg = if (key.isBlank()) "CL: API key removed" else "CL: API key saved"
        HintManager.getInstance().showInformationHint(e.getData(CommonDataKeys.EDITOR) ?: return, msg)
    }
}

/** Prompts for the API key in a masked field; blank removes it */
private class ApiKeyDialog(project: Project?) : DialogWrapper(project) {
    private val field = javax.swing.JPasswordField()

    init {
        title = "Set Anthropic API Key"
        init()
    }

    override fun createCenterPanel(): JComponent {
        val panel = javax.swing.JPanel(java.awt.BorderLayout(0, JBUI.scale(6)))
        panel.add(javax.swing.JLabel("API key:"), java.awt.BorderLayout.NORTH)
        panel.add(field, java.awt.BorderLayout.CENTER)
        val note = JBLabel("Kept in the IDE password safe. Leave blank to remove it.")
        note.foreground = UIUtil.getContextHelpForeground()
        panel.add(note, java.awt.BorderLayout.SOUTH)
        panel.preferredSize = JBUI.size(420, 70)
        return panel
    }

    /** The entered key, trimmed */
    fun value(): String = String(field.password).trim()
}
