/**
 * DependencyGraphAction.kt
 * Native IntelliJ dialog for the visual dependency graph. The graph itself is
 * calculated by the pure DependencyGraph.kt helpers.
 */
package com.lewisisworking.chevronlists

import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.ui.components.JBLabel
import com.intellij.util.ui.JBUI
import com.intellij.util.ui.UIUtil
import java.awt.BasicStroke
import java.awt.BorderLayout
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.geom.Ellipse2D
import java.awt.geom.Line2D
import java.awt.geom.Path2D
import javax.swing.JComponent
import javax.swing.JPanel
import javax.swing.SwingConstants
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min
import kotlin.math.sin

class ShowDependencyGraphAction : MarkdownEditorAction(
    "CL: Show Dependency Graph",
    "Show a visual graph of sections and their >>depends: markers"
) {
    override fun actionPerformed(e: AnActionEvent) {
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return
        val graph = dependencyGraph(editor.document.text.split("\n"))
        val fileName = e.getData(CommonDataKeys.VIRTUAL_FILE)?.name ?: "Markdown"
        DependencyGraphDialog(editor.project, graph, fileName).show()
    }
}

private class DependencyGraphDialog(project: Project?, private val graph: DependencyGraph, fileName: String) :
    DialogWrapper(project, false) {

    init {
        title = "Dependency Graph: $fileName"
        isModal = false
        setCancelButtonText("Close")
        init()
    }

    override fun createActions() = arrayOf(cancelAction)

    override fun createCenterPanel(): JComponent = JPanel(BorderLayout(0, JBUI.scale(6))).apply {
        border = JBUI.Borders.empty(8)
        preferredSize = JBUI.size(680, 480)
        add(JBLabel("Arrows point from a section to what it depends on."), BorderLayout.NORTH)
        add(
            if (graph.edges.isEmpty()) {
                JPanel(BorderLayout()).apply {
                    add(JBLabel("No >>depends: markers found in this file.").apply {
                        horizontalAlignment = SwingConstants.CENTER
                    }, BorderLayout.CENTER)
                }
            } else {
                DependencyGraphPanel(graph)
            },
            BorderLayout.CENTER,
        )
    }
}

private class DependencyGraphPanel(private val graph: DependencyGraph) : JPanel() {
    init {
        isOpaque = true
        toolTipText = "Section dependency graph"
    }

    override fun paintComponent(g: Graphics) {
        background = UIUtil.getPanelBackground()
        super.paintComponent(g)
        if (width <= 0 || height <= 0) return
        val g2 = g.create() as Graphics2D
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            val scale = min(width / 680.0, height / 480.0)
            g2.translate((width - 680 * scale) / 2, (height - 480 * scale) / 2)
            g2.scale(scale, scale)
            val foreground = UIUtil.getLabelForeground()
            g2.color = foreground
            g2.stroke = BasicStroke(1.5f)
            graph.edges.forEach { drawEdge(g2, it) }
            g2.font = UIUtil.getLabelFont().deriveFont(11f)
            graph.nodes.forEach { node ->
                val circle = Ellipse2D.Double(node.x - 20, node.y - 20, 40.0, 40.0)
                g2.color = UIUtil.getListBackground()
                g2.fill(circle)
                g2.color = foreground
                g2.draw(circle)
                val label = dependencyNodeLabel(node.name)
                val labelWidth = g2.fontMetrics.stringWidth(label)
                g2.drawString(label, (node.x - labelWidth / 2).toFloat(), (node.y + 32).toFloat())
            }
        } finally {
            g2.dispose()
        }
    }

    private fun drawEdge(g2: Graphics2D, edge: DependencyEdge) {
        val from = graph.nodes.first { it.name == edge.from }
        val to = graph.nodes.first { it.name == edge.to }
        val dx = to.x - from.x
        val dy = to.y - from.y
        val length = hypot(dx, dy)
        if (length < 0.001) return
        val ux = dx / length
        val uy = dy / length
        val start = Line2D.Double(from.x + ux * 20, from.y + uy * 20, to.x - ux * 25, to.y - uy * 25)
        g2.color = UIUtil.getLabelForeground()
        g2.draw(start)
        val endX = start.x2
        val endY = start.y2
        val angle = atan2(dy, dx)
        val arrow = Path2D.Double().apply {
            moveTo(endX, endY)
            lineTo(endX - 8 * cos(angle - PI / 6), endY - 8 * sin(angle - PI / 6))
            lineTo(endX - 8 * cos(angle + PI / 6), endY - 8 * sin(angle + PI / 6))
            closePath()
        }
        g2.fill(arrow)
    }

    override fun getToolTipText(event: java.awt.event.MouseEvent): String? {
        val scale = min(width / 680.0, height / 480.0)
        if (scale <= 0) return null
        val x = (event.x - (width - 680 * scale) / 2) / scale
        val y = (event.y - (height - 480 * scale) / 2) / scale
        return graph.nodes.firstOrNull { hypot(it.x - x, it.y - y) <= 20 }?.name
    }
}
