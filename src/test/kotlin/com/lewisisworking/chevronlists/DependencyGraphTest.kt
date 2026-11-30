package com.lewisisworking.chevronlists

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DependencyGraphTest {

    @Test fun `dependencies inside sections become directed edges`() {
        val lines = listOf(
            ">>depends:Ignored",
            "> Build",
            ">>depends: Design ",
            ">> - item",
            "> Ship",
            ">>depends:Build",
        )
        val graph = dependencyGraph(lines)
        assertEquals(listOf(DependencyEdge("Build", "Design"), DependencyEdge("Ship", "Build")), graph.edges)
        assertEquals(listOf("Build", "Design", "Ship"), graph.nodes.map { it.name })
    }

    @Test fun `nodes use the VS Code circular layout`() {
        val graph = dependencyGraph(listOf("> Build", ">>depends:Design", "> Ship", ">>depends:Build"))
        assertEquals(340.0, graph.nodes[0].x, 0.001)
        assertEquals(60.0, graph.nodes[0].y, 0.001)
        assertEquals(495.885, graph.nodes[1].x, 0.001)
        assertEquals(330.0, graph.nodes[1].y, 0.001)
        assertEquals(184.115, graph.nodes[2].x, 0.001)
        assertEquals(330.0, graph.nodes[2].y, 0.001)
    }

    @Test fun `duplicate edges and cycles are kept`() {
        val graph = dependencyGraph(listOf("> A", ">>depends:B", ">>depends:B", "> B", ">>depends:A"))
        assertEquals(
            listOf(DependencyEdge("A", "B"), DependencyEdge("A", "B"), DependencyEdge("B", "A")),
            graph.edges,
        )
        assertEquals(2, graph.nodes.size)
    }

    @Test fun `empty targets and files without dependencies have no nodes`() {
        val graph = dependencyGraph(listOf("> A", ">>depends:   ", ">> - item", "> B"))
        assertTrue(graph.edges.isEmpty())
        assertTrue(graph.nodes.isEmpty())
    }

    @Test fun `long node labels are shortened without losing the normal case`() {
        assertEquals("Short name", dependencyNodeLabel("Short name"))
        assertEquals("12345678901234567…", dependencyNodeLabel("1234567890123456789"))
    }
}
