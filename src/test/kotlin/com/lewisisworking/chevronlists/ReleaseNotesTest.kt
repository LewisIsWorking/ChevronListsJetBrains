package com.lewisisworking.chevronlists

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ReleaseNotesTest {

    private fun read(path: String): String = File(path).readText()

    private fun gradleProperties(): Map<String, String> =
        read("gradle.properties").lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.startsWith("#") && '=' in it }
            .associate {
                val (key, value) = it.split("=", limit = 2)
                key.trim() to value.trim()
            }

    private fun currentVersion(): String =
        gradleProperties()["version"] ?: error("version missing from gradle.properties")

    private fun changelogSection(changelog: String, version: String): String {
        val heading = "## [$version]"
        val start = changelog.indexOf(heading)
        if (start < 0) return ""
        val rest = changelog.substring(start + heading.length)
        val next = Regex("""(?m)^## \[""").find(rest)?.range?.first ?: rest.length
        return heading + rest.substring(0, next)
    }

    @Test
    fun currentVersionHasExactlyOneChangelogSection() {
        val version = currentVersion()
        val heading = "## [$version]"
        val count = read("CHANGELOG.md").lineSequence().count { it.startsWith(heading) }
        assertEquals("CHANGELOG.md must contain exactly one section for version $version", 1, count)
    }

    @Test
    fun onlyOneUnreleasedSection() {
        val unreleased = Regex("""(?m)^## \[.+\] - Unreleased$""")
        val count = unreleased.findAll(read("CHANGELOG.md")).count()
        assertTrue("Expected at most one Unreleased section, found $count", count <= 1)
    }

    @Test
    fun noBulletWasLostInTheFold() {
        val version = currentVersion()
        val changelog = read("CHANGELOG.md")
        val section = changelogSection(changelog, version)
        assertTrue("Missing changelog section for $version", section.startsWith("## [$version]"))

        val openingWords = listOf(
            "**Sets.**",
            "**AI assist.**",
            "**Kanban.**",
            "**Statistics.**",
            "**Template import, export and delete**",
            "**Templates.**",
            "**Daily notes.**",
            "The comments on the Chevron Lists settings page",
            "In IDE 2026.2 none of the plugin's highlighting showed:",
            "Enter on a header with a numbered list under it",
        )

        for (needle in openingWords) {
            val total = Regex(Regex.escape(needle)).findAll(changelog).count()
            assertEquals("Expected '$needle' to appear exactly once in CHANGELOG.md", 1, total)
            assertTrue(
                "Expected '$needle' to appear inside the $version section",
                section.contains(needle),
            )
        }
    }

    @Test
    fun sourcePluginXmlHasNoHardcodedChangeNotes() {
        val pluginXml = read("src/main/resources/META-INF/plugin.xml")
        assertFalse(
            "plugin.xml must not contain a hardcoded <change-notes> block (change notes come from CHANGELOG.md via Gradle)",
            pluginXml.contains("<change-notes>"),
        )
    }

    @Test
    fun releaseDraftAsksForTheCurrentVersion() {
        val buildWorkflow = read(".github/workflows/build.yml")
        assertTrue(
            "build.yml release draft must ask getChangelog for the current version",
            buildWorkflow.contains("getChangelog --project-version=\$VERSION"),
        )
    }

    @Test
    fun versionHeadingIsNotTreatedAsUnreleased() {
        val buildGradle = read("build.gradle.kts")
        assertTrue(
            "build.gradle.kts must set unreleasedTerm = \"[Unreleased]\" so versioned - Unreleased headings are not treated as the unreleased section",
            buildGradle.contains("unreleasedTerm = \"[Unreleased]\""),
        )
    }
}
