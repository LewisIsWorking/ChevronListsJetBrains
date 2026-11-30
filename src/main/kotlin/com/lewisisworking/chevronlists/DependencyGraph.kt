/**
 * DependencyGraph.kt
 * Pure dependency parsing and circular layout for the visual dependency graph.
 * Mirrors dependencyGraphCommands.ts in the VS Code extension.
 */
package com.lewisisworking.chevronlists

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class DependencyEdge(val from: String, val to: String)

data class DependencyNode(val name: String, val x: Double, val y: Double)

data class DependencyGraph(val edges: List<DependencyEdge>, val nodes: List<DependencyNode>)

/** Pure: dependencies declared inside sections, laid out like the VS Code graph. */
fun dependencyGraph(lines: List<String>): DependencyGraph {
    var section = ""
    val edges = mutableListOf<DependencyEdge>()
    for ((index, line) in lines.withIndex()) {
        if (isHeader(line)) {
            section = plainSectionName(lines, index)
            continue
        }
        val target = DEPENDS.find(line)?.groupValues?.get(1)?.trim().orEmpty()
        if (section.isNotEmpty() && target.isNotEmpty()) edges += DependencyEdge(section, target)
    }
    val names = edges.flatMap { listOf(it.from, it.to) }.distinct()
    val nodes = names.mapIndexed { index, name ->
        val angle = index.toDouble() / names.size * 2 * PI - PI / 2
        DependencyNode(name, 340 + 180 * cos(angle), 240 + 180 * sin(angle))
    }
    return DependencyGraph(edges, nodes)
}

/** Pure: the compact node label used by the graph, with the full name in its tooltip. */
fun dependencyNodeLabel(name: String): String = if (name.length > 18) name.take(17) + "…" else name
