/**
 * FrozenSections.kt
 * Pure logic for section freezes: a `>> [frozen]` line inside a section. No
 * IntelliJ Platform imports, so the marker behaviour is plain-JUnit testable.
 */
package com.lewisisworking.chevronlists

internal const val FROZEN_MARKER = ">> [frozen]"

private fun frozenMarkerLine(lines: List<String>, header: Int): Int? =
    (header + 1..sectionLastLine(lines, header)).firstOrNull { lines[it].trim() == FROZEN_MARKER }

/** Pure: [lines] with the section at [header] frozen; null if it already is */
fun withSectionFrozen(lines: List<String>, header: Int): List<String>? =
    if (frozenMarkerLine(lines, header) != null) null
    else lines.take(header + 1) + FROZEN_MARKER + lines.drop(header + 1)

/** Pure: [lines] with the section at [header] unfrozen; null if it is not frozen */
fun withSectionUnfrozen(lines: List<String>, header: Int): List<String>? {
    val marker = frozenMarkerLine(lines, header) ?: return null
    return lines.filterIndexed { index, _ -> index != marker }
}

/** Pure: the first frozen section in file order, matching the VS Code one-warning-per-save flow */
fun firstFrozenSectionName(lines: List<String>): String? =
    lines.indices.firstOrNull { isHeader(lines[it]) && frozenMarkerLine(lines, it) != null }
        ?.let { plainSectionName(lines, it) }

/** Pure: whether the section containing [line] carries a frozen marker */
fun isSectionFrozen(lines: List<String>, line: Int): Boolean {
    if (line !in lines.indices) return false
    val header = headerAtOrAbove(lines, line) ?: return false
    return frozenMarkerLine(lines, header) != null
}
