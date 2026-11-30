/**
 * TipActionInvocationTest.kt
 * Structural regression guard for the tip notification's Try It action.
 */
package com.lewisisworking.chevronlists

import org.junit.Test
import org.junit.Assert.assertFalse
import java.io.File

class TipActionInvocationTest {

    @Test
    fun `tip actions are not invoked directly`() {
        val source = File("src/main/kotlin/com/lewisisworking/chevronlists/TipOfDay.kt").readText()
        assertFalse(
            "TipOfDay must invoke actions through the IntelliJ action system, not AnAction.actionPerformed",
            Regex("""\baction\.actionPerformed\s*\(""").containsMatchIn(source)
        )
    }
}
