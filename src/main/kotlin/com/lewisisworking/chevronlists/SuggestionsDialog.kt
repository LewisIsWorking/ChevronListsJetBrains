/**
 * SuggestionsDialog.kt
 * Checkbox picker for the items Claude suggests adding to a section.
 */
package com.lewisisworking.chevronlists

import com.intellij.openapi.editor.Editor
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.ui.CheckBoxList
import com.intellij.ui.components.JBScrollPane
import com.intellij.util.ui.JBUI
import javax.swing.JComponent

/** Every suggestion, ticked; the user unticks the ones not wanted */
internal class SuggestionsDialog(editor: Editor, private val suggestions: List<String>) : DialogWrapper(editor.project) {
    private val list = CheckBoxList<String>().apply { suggestions.forEach { addItem(it, it, true) } }

    init {
        title = "Claude's Suggestions"
        setOKButtonText("Add")
        init()
    }

    override fun createCenterPanel(): JComponent = JBScrollPane(list).apply { preferredSize = JBUI.size(420, 200) }

    /** Shows the dialog; the ticked suggestions, or none when cancelled */
    fun pick(): List<String> =
        if (showAndGet()) suggestions.filterIndexed { i, _ -> list.isItemSelected(i) } else emptyList()
}
