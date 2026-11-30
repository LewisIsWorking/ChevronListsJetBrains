# Changelog

## [0.19.0] - Unreleased
### Added
- **Rewrite Item (AI).** *CL: Rewrite Item (AI)* (right-click menu) asks Claude to make the item at the caret clearer and more concise. Its checkbox, priority, markers, tags, dates, estimates, votes and comment are kept: only the words go to Claude, and the metadata goes back after the new text. If you edit the item while Claude is thinking, it is left alone. Ported from the VS Code extension.
- **Move Section Up / Down.** *CL: Move Section Up* and *CL: Move Section Down* (right-click menu) swap the section at the caret with the one above or below it. Notes under the items move with the section, and the caret stays on the same line. Ported from the VS Code extension.
- **Copy Section as Markdown / Plain Text.** *CL: Copy Section as Markdown* (right-click menu) copies the caret section as a `##` heading and a standard Markdown list, nesting kept. *CL: Copy Section as Plain Text* copies the header and item texts without chevrons or bullets. Ported from the VS Code extension, with nested items under a numbered item indented far enough to stay in the list.
- **Duplicate / Delete Section.** *CL: Duplicate Section* (right-click menu) inserts a copy of the caret section, notes included, below it. *CL: Delete Section* removes the section and the blank lines after it, and puts the caret on the next section. Undo brings either back. Ported from the VS Code extension.
- **Rename Section.** *CL: Rename Section* (right-click menu) asks for a new name for the caret section and rewrites its header and every `[[Old name]]` link in the file, in one undoable edit. Ported from the VS Code extension.
- **Merge Section Below / Split Section Here.** *CL: Merge Section Below* (right-click menu) removes the next section's header and the blank lines before it, so its items carry straight on from the caret section's. *CL: Split Section Here* asks for a name, offering "<section> (continued)", and starts a new section at the caret item. Ported from the VS Code extension.
- **Move Item to Top / Bottom of Section.** *CL: Move Item to Top of Section* and *CL: Move Item to Bottom of Section* (right-click menu) move the item at the caret, with anything nested under it, to the first or last place among its siblings. A nested item stays under its parent. Ported from the VS Code extension.
- **Promote Item to Header / Demote Header to Item.** *CL: Promote Item to Header* (right-click menu) turns the item at the caret into a `> Header`, so the items after it start a new section. *CL: Demote Header to Item* turns the caret section's header into an item of the section above, so its items join that section. Ported from the VS Code extension.
- **New Section / Clone Section.** *CL: New Section* (right-click menu) asks for a name and adds the section with an empty first item, caret ready on it; inside a section it goes after that section's content. *CL: Clone Section* adds a "(copy)" of the caret section after it. Ported from the VS Code extension.
- **Item text transforms.** *CL: Uppercase Item*, *CL: Lowercase Item*, *CL: Title Case Item*, *CL: Strikethrough Item* and *CL: Remove Strikethrough* (right-click menu) work on the caret item or every item in a selection. They change only the words: markers, votes, comments, tags, mentions, links and web addresses are left alone. Ported from the VS Code extension.
- **Item clone variants.** *CL: Clone Item* copies the caret item to the end of its section, and a numbered copy continues the list. *CL: Clone Item as Done* and *CL: Clone Item Stripped* copy it below itself with its checkbox ticked or every marker removed. *CL: Duplicate Item and Increment* copies it with the first number in its text one higher. Ported from the VS Code extension.
- **Sort by priority, votes and due date.** *CL: Sort by Priority*, *CL: Sort Items by Votes* and *CL: Sort by Due Date* (right-click menu) sort the caret section like *CL: Sort Items A to Z*: each item keeps its children, notes stay put, and numbers stay in position. Ported from the VS Code extension.
- **Dates, numbering and selection.** *CL: Set Due Date* takes an ISO date, a weekday, +N days, today, tomorrow, next week or next month. *CL: Insert Date Stamp* adds today's date at every caret. *CL: Fix Numbering* renumbers every list in the document. *CL: Select Section Items* puts a caret on every item of the section. Ported from the VS Code extension.
- **Section-wide marker commands and votes.** *CL: Mark All Items Done*, *Mark All Items Undone*, *Remove All Checkboxes*, *Clear All Due Dates*, *Clear All Priority*, *Strip Comments from Section* and *Strip All Metadata* work on the whole section. *CL: Add Vote* and *CL: Remove Vote* change the item at the caret. Ported from the VS Code extension.
- **Promote/Demote carry nested children.** *CL: Promote Item* and *CL: Demote Item* now move nested child items with the caret item (no selection), matching the VS Code extension's Tab/Shift-Tab behavior for indenting item trees.
- **Merge, split, section sort and text styles.** *CL: Merge Item with Next* and *CL: Split Item at Cursor* keep a numbered list in sequence. *CL: Sort All Sections A to Z* and *Z to A* move whole sections. *CL: Bold Text*, *Italic Text*, *Mono Text*, *Strikethrough Text* and *Underline Text* toggle a style on the selection or the word at the caret. Ported from the VS Code extension.
- **Copy Section as HTML, JSON and CSV Row.** Ported from the VS Code extension.
- **Rebase, offset and restart numbered lists, and wrap item text.** *CL: Rebase List From Here*, *CL: Offset List Numbers* (all or nothing if any number would go below 1), *CL: Set List Start Number* and *CL: Wrap Item Text*. Ported from the VS Code extension.
- **Edit an item's words, add notes, link items and change a section's text.** *CL: Edit Item Content*, *CL: Add Quick Note to Item*, *CL: Convert Item to Section Link*, *CL: Replace in Section* (the words only, never a list marker), *CL: Shift All Due Dates* and *CL: Insert Group Divider*. Ported from the VS Code extension.
- **Stamps, bulk edits and pasting lists.** *CL: Stamp Item with Creation Date*, *CL: Stamp All Items*, *CL: Bulk Tag Items*, *CL: Bulk Set Due Date*, *CL: Set Expiry on All Items*, and *CL: Paste Clipboard as Bullet Items*, *Numbered Items* and *Section*. Ported from the VS Code extension.
- **Contents, reports, tables and folding.** *CL: Insert Table of Contents (TOC)*, *CL: Show Reading Time*, *CL: Show Section Path*, *CL: Copy Item as Markdown*, *CL: Convert Section to Markdown Table*, *CL: Fold All Sections* and *CL: Unfold All Sections*. Ported from the VS Code extension.
- **Ratings, priorities, URLs and cloning across sections.** *CL: Set Item Rating*, *CL: Bulk Set Rating*, *CL: Set Item Priority*, *CL: Bulk Set Priority*, *CL: Clone Item to Section* and *CL: Extract URLs from Section*. Ported from the VS Code extension.
- **Renaming tags, changing bullets, grouping and word goals.** *CL: Rename Tag*, *CL: Rename Tag (Section)*, *CL: Change Item Prefix*, *CL: Group Items by Tag* and *CL: Set Word Count Goal*. Ported from the VS Code extension.
- **Section summaries and multi-caret edits.** *CL: Show Word Count*, *CL: Show Nesting Summary*, *CL: Show Priority Summary*, *CL: Show Section Time Estimate*, *CL: Count Word Frequency*, *CL: Toggle Done (All Cursors)* and *CL: Set Priority (All Cursors)*. Ported from the VS Code extension.
- **Item filters and leaderboards.** *CL: Filter by Priority*, *CL: Filter Starred Items*, *CL: Filter Flagged Items*, *CL: Show Expired Items*, *CL: Filter by Rating*, *CL: Filter by Colour Label*, *CL: Show Vote Leaderboard*, *CL: Show Vote Leaderboard (Section)* and *CL: Show Duplicate Items (File)*. Each opens a list you can pick from to jump to the item. Ported from the VS Code extension.
- **Date, tag and mention reports.** *CL: Show Upcoming Due Dates*, *CL: Show Recurring Items*, *CL: Show Old Items (30+ days)*, *CL: Show Time Estimates*, *CL: Show Section Summary*, *CL: Count Items by Tag*, *CL: Show Tag Stats*, *CL: Filter by Mention* and *CL: Show Mentions Report*. Ported from the VS Code extension.
- **Age, goal and recurring tools.** *CL: Show Item Age Report*, *CL: Show Age Stats*, *CL: Show Word Count Goals*, *CL: Show Item Complexity*, *CL: Filter by Multiple Tags*, *CL: Generate Next Occurrence*, *CL: Insert Recurring Item*, *CL: Group Items by Mention*, *CL: Collect Items by Tag*, *CL: Remove Old Items* and *CL: Archive Old Done Items*, ported from VS Code.
- **Archive Done Items finds a checkbox after a priority.** `!! [x] item` used to stay behind.
- **Section insights.** *CL: Show Section Weights*, *CL: Show Completion Streak*, *CL: Section Health Check*, *CL: Pin Section to Top*, *CL: Find Similar Sections*, *CL: Show Progress Report* and *CL: Evaluate Expression in Item*, ported from VS Code.
- **The Kanban board and statistics find a checkbox after a priority.** A date in a comment no longer makes an item overdue or sets its due date in section JSON.
- **Section tools.** *CL: Set Section Colour* (the header takes the colour), *CL: Show Section Growth*, *CL: Search Items*, *CL: Filter Sections*, *CL: Compare Section Statistics*, *CL: Export Statistics as CSV* and *CL: Export Statistics as JSON*, ported from VS Code.
- **A done item is no longer overdue in the file statistics.**
- **Workspace tools.** *CL: Today View*, *CL: Find Dead Links*, *CL: Search Items (Workspace)*, *CL: Filter Sections (Workspace)*, *CL: Filter by Tag (Workspace)*, *CL: Filter by Mention (Workspace)*, *CL: Filter by Colour Label (Workspace)*, *CL: Show Tag Report (Workspace)* and *CL: Show Workspace Statistics* look across every markdown file in the project, ported from VS Code.
- **Section comparison and word tools.** *CL: Show Word Frequency*, *CL: Show Word Cloud*, *CL: Show Tag Heatmap*, *CL: Show Completion Heatmap*, *CL: Compare Two Sections as Table*, *CL: Diff Two Sections* and *CL: Compare Section to Clipboard*, ported from VS Code.
- **File exports.** *CL: Export File as JSON*, *CL: Export File as CSV*, *CL: Export File as HTML*, *CL: Export File as Markdown Document* and *CL: Export All Sections as JSON*, ported from VS Code.
- **Archive and snapshots.** *CL: Archive Section*, *CL: Show Archive*, *CL: Snapshot Section*, *CL: Restore Snapshot*, *CL: List Snapshots*, *CL: Snapshot Item* and *CL: Diff Item with Snapshot*, ported from VS Code.
- **Move and copy between files.** *CL: Move Item to File* takes the item and everything nested under it, and *CL: Duplicate Section to File* copies a section to the end of another file. Ported from VS Code.
- **Workspace renames.** *CL: Rename Tag (Workspace)* and *CL: Rename Section (Workspace)* change every markdown file of the project in one undoable command. Ported from VS Code.
- **Links, search and readable copies.** *CL: Go to Linked Section*, *CL: Go to Linked File*, *CL: Insert File Section Link*, *CL: Find in Sections*, *CL: Copy Item as Rich Text* and *CL: Show Dependencies*. Ported from VS Code.
- **Dependency graph.** *CL: Show Dependency Graph* opens a native dialog with the file's `>>depends:` relationships as directed arrows between section nodes, matching the VS Code graph layout. Ported from VS Code.
- **Paste, export and preview.** *CL: Smart Paste*, *CL: Copy Section As...*, *CL: Export to Obsidian*, *CL: Preview Item* and *CL: Text Transform*. Ported from VS Code.
- **Groups and snippets.** *CL: Group Sections*, *CL: Filter Groups* and *CL: Insert Item Snippet*. Ported from VS Code.
- **Bookmarks.** *CL: Add Bookmark* writes a named `>> [bookmark:Name]` line above the cursor, *CL: Jump to Bookmark* lists the bookmarks of the file, and *CL: Remove Bookmark* removes the one on the cursor line.
- **Lock and Unlock Section.** *CL: Lock Section* marks a section with a `>> [locked]` line, and saving an edit to it shows a warning with an Unlock button. *CL: Unlock Section* removes the mark.
- **Freeze and Unfreeze Section.** *CL: Freeze Section* marks a section with a `>> [frozen]` line. Saving a document that contains a frozen section shows a warning with an Unfreeze Section button, and *CL: Unfreeze Section* removes the mark. Ported from the VS Code extension.
- **Focus and Hide Section.** *CL: Focus on Section* folds every section except the one at the cursor, and *CL: Unfocus Section* unfolds them. *CL: Hide Section* marks a section with a `>> [hidden]` line and folds it, and it starts folded whenever the file is opened. *CL: Show Hidden Sections* removes the marks and unfolds those sections.
- **Quick Capture.** *CL: Quick Capture* asks for a section of the file and some text, and adds the text as a new item at the end of that section.
- **Timers.** *CL: Start Item Timer* and *CL: Stop Item Timer* stamp the time spent on an item. *CL: Start Section Timer* and *CL: Stop Section Timer* report how long a section ran. *CL: Start Focus Timer* counts down from a new setting. Running timers show in the status bar, and clicking it stops one.
- **Jump history.** *CL: Jump Back* returns to where the last header jump started, and the place follows its text as the file changes. *CL: Show Jump History* lists the last ten jumps, and *CL: Show Recent Sections* lists the sections they left.
- **Item age inlays.** Every item whose `@created:` stamp is 30 or more days old now shows its age at the end of the line. The JB-native counterpart of the VS Code extension's age highlight; toggle it in Settings, Editor, Inlay Hints.
- **Section summary inlays.** Every `> Header` now shows its item count, done progress, tag count, urgent count and old-item count as an inlay hint. The JB-native counterpart of the VS Code extension's section summary decorations; toggle it in Settings, Editor, Inlay Hints.
- **Checklist progress inlays.** Every `> Header` whose section holds checkboxes now shows a 10-block done/total bar, and any `>> N.` line with deeper checkbox children shows a 6-block mini bar. The JB-native counterpart of the VS Code extension's checklist progress decorations; toggle it in Settings, Editor, Inlay Hints.
- **Word goal progress inlays.** Every `> Header` carrying an `==N` goal now shows a 10-block words/goal bar. The JB-native counterpart of the VS Code extension's word-goal bar decorations; toggle it in Settings, Editor, Inlay Hints.
- **Focus Mode dimming.** *CL: Toggle Focus Mode (Dim)* dims every section except the caret's and follows the caret as it moves; toggle again to undim. The JB-native counterpart of the VS Code extension's focus-mode dimming (the fold-based *CL: Focus on Section* already existed).
- **Reading Mode.** *CL: Reading Mode* opens the current file as the styled standalone HTML page in the system browser. The JB-native counterpart of the VS Code extension's reading-mode webview; re-invoke after edits to refresh the page.
- **Expand Snippet.** *CL: Expand Snippet* turns `chl` or `chn` before the caret into a new section with a bullet or numbered list. Tab moves through its fields.
- **Item count badges.** *CL: Toggle Item Count Badge* (right-click menu, off by default) shows each section's item count after its header. Ported from the VS Code extension.
- **Nesting breakdown.** *CL: Show Nesting Breakdown* (right-click menu) shows how many items sit at each chevron depth in the caret section. Ported from the VS Code extension.
- **Tip of the Day.** *CL: Show Tip of the Day* (right-click menu) shows a rotating tip, with Try It, Next Tip and Don't Show Again buttons; a tip also shows on project open until dismissed. Ported from the VS Code extension.
- **Pinned sections.** *CL: Toggle Pin* (right-click menu) pins the caret section by name, and *CL: Filter Pinned Sections* jumps to one from a searchable list. Ported from the VS Code extension.
- **Colour Theme picker.** *CL: Colour Theme* (right-click menu) lists the 13 colour presets and applies the chosen one immediately, without opening Settings. Ported from the VS Code extension's `switchColourPreset` command.
- **Set Anthropic API Key.** *CL: Set Anthropic API Key* (right-click menu) saves or removes the Anthropic API key in the IDE password safe for the AI commands. Ported from the VS Code extension.
### Fixed
- *CL: Toggle Done* finds a checkbox that follows a priority or star, instead of adding a second one.
- *CL: Copy Section as JSON* reports items starred or flagged with the emoji markers.
- *CL: Copy Section as JSON* no longer reads a time estimate from an item comment.

## [0.18.0] - Unreleased
### Added
- **Sets.** Tag a markdown heading `#set` (`# Beer Bikes #set`) and the `> Sections` under it, up to the next heading of the same level, become buckets of one group, such as Paid, Hasn't paid and Not going. A name in two of them is warned about on both lines; case, a checkbox and end punctuation are ignored when matching. *CL: Move Item to List* (editor right-click menu) moves the item at the caret, with anything nested under it, to the end of another list in the set (or any other section outside a set), matching that list's numbering or bullets and renumbering both. The heading shows the totals in grey after it, such as "23 Paid, 3 Hasn't paid, 3 Not going, 28 in all", counting each member once in all.
- **AI assist.** *CL: Suggest Items (AI)* asks Claude for more items for the caret section and lets you tick which to add. *CL: Summarise Section (AI)* adds a one-line italic summary under the header. *CL: Expand Item (AI)* breaks the item at the caret into sub-items one level deeper. All three are in the right-click menu and run in the background. Add your Anthropic API key under *Settings > Tools > Chevron Lists > AI Assist*; it is kept in the IDE's password safe, and the `ANTHROPIC_API_KEY` environment variable is used when it is blank. Requests use Claude Opus 5.5. A failed request says what went wrong in plain words, such as a rejected key or a busy service. Ported from the VS Code extension.
- **Kanban.** *CL: Show Kanban* (right-click menu) shows the file's items on a board: Done for `[x]` items, In Progress for starred ones (⭐, or a leading `* `), Todo for the rest, each with its section. Double-click a card, or press Enter on it, to jump to that item.
- **Statistics.** *CL: Quick Stats* (right-click menu) shows the caret section's items, how many are done, its words, tags and overdue dates in a hint. *CL: Show File Statistics* lists the totals for the file, the average items per section, the sections with the most and fewest items, and a line for each section. Words leave out checkboxes, tags, dates and colour labels, as in the VS Code extension.
- **Template import, export and delete** (Tools menu, or Find Action). *CL: Import Templates from File* saves every `> Header` section of a markdown file as a template, nested items included. *CL: Export Templates to File* writes the saved templates to a file, one section each, which imports back into either editor. *CL: Delete Saved Template* removes one.
- **Templates.** *CL: Insert Template* (right-click menu, or Find Action) inserts a section template at the caret; Tab moves through its fields. The five VS Code built-ins are included (Bullet List, Numbered List, Nested List, Session Notes, Character Sheet). *CL: Save Section as Template* saves the section at the caret, its header and item texts becoming the fields. Templates use the VS Code extension's snippet format, so they can move between the two.
- **Daily notes.** *CL: Open Daily Note* (Tools menu, or Find Action) opens today's `YYYY-MM-DD.md`, creating it from a template and putting the caret on its first empty item. *CL: Send to Daily Note* (right-click menu) copies the item at the caret into today's note, first under `> Inbox` (added if missing). Set the folder and template under *Settings > Tools > Chevron Lists > Daily Notes*; the template fills in `{{date}}`, `{{weekday}}` and `{{day}}`. The folder may be relative to the project or absolute, and is the project folder when blank. Ported from the VS Code extension.

### Fixed
- The comments on the Chevron Lists settings page ran past the right edge of a narrow Settings dialog and added a sideways scrollbar. They now wrap to fit.
- In IDE 2026.2 none of the plugin's highlighting showed: no chevron or number colours, no `#tag` or `{red}` highlights, and no warnings. The IDE no longer runs a plain annotator for Markdown files, so the highlighting now runs as an external annotator, which it does run.
- Enter on a header with a numbered list under it started a `-` bullet; it now adds `1.` and renumbers the list. A bulleted list gets its bullet. Enter in the middle of a numbered list no longer leaves two items with the same number: the rest of the list is renumbered.

## [0.17.0] - 2026-10-08
### Added
- **Filter by Tag** (right-click menu, or Find Action). Pick a `#tag` from those the file's items carry, with how many items have each, then pick one of those items to jump to it. Both lists filter as you type. Tags follow this plugin's rule (a letter first) and match in any case.
- **Archive Done Items** (right-click menu, or Find Action). Moves the done (`[x]`) items of the section at the caret into a `> Archive` section, created at the end of the file if there is none. Each done item takes everything nested under it along, so no children are left behind under the wrong item.
- **Go to Section** (right-click menu, or Find Action; bind a key under Keymap if you like). A searchable list of the file's `> Header` sections with their item counts; type to filter, Enter to jump. The JetBrains counterpart of the VS Code extension's Filter Sections.
- **Sections fold.** Every `> Header` section gets a fold in the gutter, so Fold All / Unfold All and the gutter arrows work on sections. A folded section shows its header and item count, such as `> Groceries (12 items)`, and it is this fold, not the Markdown plugin's block quote fold, that Collapse All shows. The fold ends at the section's last line, so the blank line before the next header stays visible.
- **Mark All Done / Mark All Undone (Section)** (right-click menu, or Find Action). Ticks or clears every checkbox item in the section at the caret; an item without a checkbox is left alone, as in the VS Code extension.

## [0.16.0] - 2026-09-22
### Added
- **Paste several lines as separate items.** Pasting multi-line text (a chat log, an e-mail, a list from elsewhere) into a chevron item now puts each line on its own item at the same depth. Blank lines are dropped, each line is trimmed, and lines that were already chevron items keep only their text. Numbered items keep counting, and with *Auto-fix numbering* on, the items after them are renumbered. A single line pastes as before. Turn it off under *Settings → Tools → Chevron Lists → Paste several lines as separate items*. Matches the VS Code extension's 26.7.0 behaviour.

- **Move Item Up / Move Item Down** (`Ctrl+Alt+Shift+Up` / `Ctrl+Alt+Shift+Down`). An item swaps with the previous or next item at the same depth in its section, and anything nested under it travels with it, so a parent never lands below its own children. Items never cross a `> Header`. Numbered items are renumbered by the existing auto-fix.
- **Sort Items A to Z / Z to A** (editor right-click menu, or Find Action). Sorts the section at the caret. Each item moves with everything nested under it, nested items are sorted among themselves, and blank lines or notes stay put and split the lists around them. Numbers stay with their positions, so a list that read 1, 2, 3 still does.
- **Duplicate Item** (right-click menu, or Find Action). The copy goes below the item's nested items, which are copied with it. A numbered copy takes the next number and the later items of the list move up by one.
- **Renumber Items, Convert Bullets to Numbered List, Convert Numbered List to Bullets** (right-click menu, or Find Action), each for the section at the caret. Renumber starts every list at 1, counting nested lists separately. Converting to numbered continues each list from its highest existing number. Converting to bullets only changes the marker.
- **Jump to Next / Previous Header** (`Ctrl+Alt+Down` / `Ctrl+Alt+Up`, the same keys as the VS Code extension). Active only in markdown files; elsewhere those keys keep the IDE's Next / Previous Occurrence.

### Fixed
- **A section header is never treated as an item.** A header such as `> - Notes` or `> 1. Plan` also matched the item patterns, so pasting lines into it created new headers and Toggle Done or the marker toggles rewrote it. Items now need two or more chevrons, as in the VS Code extension.
- **Auto-fix no longer renumbers the children of a second parent.** Numbered lists were grouped by section and depth alone, so in `>> 1. a`, `>>> 1. a1`, `>> 2. b`, `>>> 1. b1` the checker flagged `b1` and auto-fix changed it to `2.` as you typed. A list now runs until a header or a shallower line interrupts it, as in the VS Code extension since 26.7.0.
- **An over-long item number no longer throws on every edit.** A line such as `>> 99999999999. item` threw `NumberFormatException` from the numbering auto-fix, which runs on every edit of every markdown file, and from the highlighter and the Enter handler. `>> 2147483647. x` did parse, and Enter then offered item -2147483648. Item numbers are now at most nine digits; longer ones are plain text.

## [0.15.0] - 2026-09-06
### Fixed
- **`until-build` is no longer capped, which was a delisting trap.** v0.14.1 pinned `until-build = "261.*"`. The current IDE release is build **262** (2026.2.2) with **263** already in EAP, so releasing 0.14.1 as-is would have hidden the plugin from the Marketplace for every user on 2026.2 or newer. The upper bound is now omitted entirely via `provider { null }`, matching the published 0.8.0 which stayed compatible across majors. New IDE majors no longer require a re-release to stay listed.
- **The plugin crashed on Enter for every 2024.3 and 2025.1 user.** `ChevronEnterHandler` implemented only `preprocessEnter`. On IntelliJ Platform 2025.2+ the `EnterHandlerDelegate` interface gives `postProcessEnter` a default body, but on 243 and 251 it is still abstract - so a plugin compiled against 2025.2 built and passed tests, then threw `AbstractMethodError` the first time the user pressed Enter in a markdown file on the older IDEs the plugin claims to support via `since-build = 243`. `postProcessEnter` is now implemented explicitly, returning `Continue` to match the newer platforms' default. Caught by the IntelliJ Plugin Verifier, which reported the problem against IU-243 and IU-251 only.
- **Auto-fix debounce could retain a closed project.** `ChevronAutoFixListener` is an application-level service, so its `Alarm` outlives any single project. The pending request captured the `Document` and `Project` strongly, so closing a project inside the 250ms debounce window kept it reachable until the request fired - and a retained `Project` pins its entire PSI tree and indices. The request now holds weak references and skips a disposed project, and `dispose()` cancels anything still pending.

### Changed
- **Updated to the current JetBrains platform and toolchain.** Compile target moved from IntelliJ 2025.2.6.2 to **2026.2.2**, IntelliJ Platform Gradle Plugin 2.16.0 → **2.18.1**, and Kotlin 2.1.20 → **2.4.10**. The Kotlin bump is not optional: IntelliJ 2026.2 ships Kotlin **2.4.0** binary metadata, so older compilers reject its jars outright (`Module was compiled with an incompatible version of Kotlin`). The JVM toolchain is now pinned to 23 for both `compileJava` and `compileKotlin` - the platform derives Kotlin's `jvmTarget` from the target IDE, so leaving Java to follow whatever JDK ran Gradle produced `Inconsistent JVM-target compatibility (25 vs 23)` on machines with a newer JBR. CI's `setup-java` moves 21 → 23 to match.
- Compatibility is unchanged: `since-build` stays at 243 with no upper bound, and the Plugin Verifier still checks the whole 243–263 range.
- **Dropped the last scheduled-for-removal API.** `ChevronListsConfigurable` built its two combo-box renderers with `SimpleListCellRenderer.create(...)`. Every static `create()` overload is deprecated and marked for removal - the older `create(nullValue, getText)` and the newer `create(Customizer)` alike - which the Verifier reported against 2026.2 and 2026.3. Both renderers now subclass `SimpleListCellRenderer` and override `customize()`; the class itself is not deprecated, so this is stable across the whole declared range. (The modern `com.intellij.ui.dsl.listCellRenderer` DSL is the other replacement, but it postdates 2024.3 and would have broken `since-build = 243`.) With no `until-build` there is no version ceiling to stop the plugin loading into the IDE that finally drops the removed method, so carrying a removal-marked API was the one real risk of an open bound.

### Added
- **`publishPlugin` is now actually configured.** `.github/workflows/release.yml` passes `PUBLISH_TOKEN`, `CERTIFICATE_CHAIN`, `PRIVATE_KEY` and `PRIVATE_KEY_PASSWORD` as environment variables, but the Gradle plugin does not read them on its own - there was no `publishing {}` or `signing {}` block, so the automated release would have failed on a missing token even with the repository secrets set. Both blocks are now wired to those environment variables.

### Notes
- Versions 0.9.0 through 0.14.1 were built but never published; the Marketplace has been serving 0.8.0 since 2026-05-21. This release carries all of that accumulated work: inline `#tag` / `!!!` priority / `@date` highlighting (0.9.0), Promote/Demote/Cycle List Type (0.10.0), the colour settings page (0.11.0), tag autocomplete (0.12.0), 13 colour presets (0.13.0), and colour labels (0.14.0).

## [0.14.1] - 2026-05-21
### Fixed
- Marketplace rejected the v0.14.0 upload because `until-build="999.*"` is a "magic" placeholder value not permitted on plugins.jetbrains.com. `until-build` is now set to `261.*` (the actual latest IDE major, WebStorm/IntelliJ 2026.1.x). When new IDE majors ship (262, 263, ...), bump this attribute and release a patch.

## [0.14.0] - 2026-05-21
### Added
- **Colour labels**, ported from the VS Code extension. Six fixed categorical labels can be applied to chevron items:
  - `{red}`     - rendered in `#E06C75`
  - `{green}`   - rendered in `#98C379`
  - `{blue}`    - rendered in `#61AFEF`
  - `{yellow}`  - rendered in `#E5C07B`
  - `{orange}`  - rendered in `#FF9800`
  - `{purple}`  - rendered in `#A052E5`
- **`CL: Set Colour Label`** action - opens a popup listing all six choices, applies the chosen label to the current item or every selected item. Any existing colour label on the line is replaced.
- **`CL: Remove Colour Label`** action - strips any colour label from the current item or every selected item. Lines without a colour label are skipped silently.
- Annotator now highlights every `{colour}` token in any markdown file with its actual colour. Highlights use `enforcedTextAttributes` (hardcoded hex, not customisable) because users semantically expect `{red}` to look red.
- Visual highlighting is a JetBrains enhancement over the VS Code extension which leaves labels uncoloured by default - markdown files written in either editor render the labels identically as text, and the JetBrains view adds the colour cue on top.
- Pure `ColourLabels.kt` module with the `ColourLabel` enum and six pure functions (`parseColourLabel`, `setColourLabel`, `removeColourLabel`, `findColourLabels`, `computeSetColourLabel`, `computeRemoveColourLabel`). 28 new JUnit tests covering enum integrity, label replacement, multi-label stripping, marker preservation, and line-level no-op detection.

## [0.13.0] - 2026-05-21
### Added
- **Colour presets**, ported from the VS Code extension. 13 co-ordinated palettes are available under `Settings → Tools → Chevron Lists → Colour preset`:
  - **Default** - violet headers, slate prefixes, lime numbers (matches the plugin icon)
  - **Classic** - amber/grey/blue (the original VS Code theme)
  - **Ocean, Forest, Sunset, Monochrome, Midnight, Rose, Autumn, Arctic, Neon, Sepia**
  - **Custom** - use per-scheme colours from `Settings → Editor → Color Scheme → Chevron Lists` (the escape hatch for users who want full per-scheme control).
- New `CHEVRON_LISTS_NUMBER` colour for the digit token in numbered items (`1.`, `2.`, ...), driven by the active preset and customisable per-scheme.
- Markdown files now render with co-ordinated colours that match the VS Code extension's palette identically.
- Pure `ColourPresets.kt` and `ColourPresetApplier.kt` modules with 10 new JUnit tests covering preset lookup, custom fallback, attribute resolution, and palette completeness.

### Changed
- Annotator now applies preset colours via `enforcedTextAttributes()` when a named preset is active, falling back to scheme-aware `TextAttributesKey` lookup when `Custom` is selected. Both code paths remain testable through the pure `resolvePresetAttributes` function.

## [0.12.0] - 2026-05-21
### Added
- **Tag autocomplete**. Typing `#` and any letters in a markdown file, then pressing `Ctrl+Space` (or waiting for auto-popup), now suggests every existing `#tag` from the current document. Selecting a suggestion completes the rest of the tag in place.
- Tag completion respects the same detection rules as the highlighter - a `#` must be at the start of the line or follow whitespace, and the first character after `#` must be a letter.
- Pure `extractAllTags(text)` function in new `TagCompletion.kt`, with 8 new JUnit tests covering deduplication, hyphen/underscore tags, multi-line documents, and rejection of issue numbers like `#123`.

## [0.11.0] - 2026-05-21
### Added
- **Colour customisation UI**. Chevron Lists' seven highlight colours are now exposed under `Settings → Editor → Color Scheme → Chevron Lists`. Each entry shows a live preview of what the colour controls:
  - Header chevron (`>`)
  - Item chevrons (`>>`, `>>>`, ...)
  - Tag (`#urgent`, `#blocked`)
  - Priority high (`!!!`)
  - Priority medium (`!!`)
  - Priority low (`!`)
  - Due date (`@YYYY-MM-DD`)
- Demo text in the settings page renders a realistic standup-notes example so users can see exactly how their colour choices will look in real markdown files.
- Colours respect the active editor colour scheme by default (Darcula, Light, High Contrast, etc.) and inherit appropriately from semantic IntelliJ defaults (METADATA, KEYWORD, NUMBER, STRING, etc.).

## [0.10.0] - 2026-05-21
### Added
- **`CL: Promote Item`** - decreases the current item's chevron depth (`>>> - foo` → `>> - foo`). No-op at depth 2 since that's the minimum for an item.
- **`CL: Demote Item`** - increases the current item's chevron depth (`>> - foo` → `>>> - foo`). No upper bound; items can be nested as deep as you want.
- **`CL: Cycle List Type`** - toggles the current item between bullet and numbered form (`>> - foo` ↔ `>> 1. foo`). Auto-fix-numbering will then renumber any resulting sequence.
- All three available via the editor right-click menu and `Ctrl+Shift+A` action search. Multi-line selection processes every item in the selection in one stroke. Markers and content (`⭐`, `#tags`, `@dates`, etc.) are fully preserved through the transformation.
- Pure `computePromote`, `computeDemote`, `computeCycleListType` functions in new `ItemTransforms.kt`, with 22 new JUnit tests covering depth bounds, content preservation, number/prefix handling, and non-item rejection.

### Changed
- Extracted abstract `ChevronLineTransformAction` base class so each new line-transform action is a one-line subclass that delegates to a pure compute function. Future actions (e.g. cycle bullet prefix, normalise spacing) add zero boilerplate.

## [0.9.0] - 2026-05-21
### Added
- **Inline syntax highlighting** - three new visual decorations applied to any markdown file (chevron items and plain paragraphs alike):
  - **`#tags`** like `#urgent`, `#blocked`, `#in-progress` are highlighted using your IDE's metadata colour. Must start with a letter and may contain word characters and hyphens.
  - **Priority markers** as standalone tokens:
    - **`!!!`** (high) - KEYWORD colour
    - **`!!`**  (medium) - NUMBER colour
    - **`!`**   (low) - PREDEFINED_SYMBOL colour
  - **Due dates** like `@2026-04-22` (ISO format) are highlighted using your STRING colour.
- All five new `TextAttributesKey` constants (`CHEVRON_LISTS_TAG`, `..._PRIORITY_HIGH/MEDIUM/LOW`, `..._DATE`) are user-customisable via `Settings → Editor → Color Scheme → General`.
- New pure `InlinePatterns.kt` module with `findTags`, `findPriorities`, `findDueDates` and `PriorityMatch` data class.
- 22 new JUnit tests covering tag detection (word-boundary rules, allowed character sets, multi-tag lines), priority detection (level recognition, greedy capping at 3, standalone-token rules), and date format strictness.

## [0.8.1] - 2026-05-21
### Fixed
- Plugin compatibility range was being auto-patched by the Gradle plugin to `since-build="252"` based on the compile target, which caused the JetBrains Marketplace to reject the upload as "Not compatible with the version of your running IDE (WebStorm 2026.1.2)". The compile target is now `intellijIdea("2026.1")` and the range is explicitly controlled via `intellijPlatform.pluginConfiguration.ideaVersion` (`since-build="243"`, `until-build` open).

## [0.8.0] - 2026-05-21
### Added
- **Plugin icon** - a native SVG reproduction of the VS Code plugin's logo (four chevron rows in purple/lime/blue/lavender on a `#12122A` background). Scales crisply from 16×16 in the plugin manager to 80×80+ on the Marketplace listing.
- **Marketplace-ready description** - detailed feature list, code example, and link to the VS Code counterpart, rendered in the JetBrains Marketplace listing.
- **Change notes** - versioned history surfaced in the plugin manager's "What's New" tab.
- **Compatibility range** - `since-build="243"` (IntelliJ Platform 2024.3+); `until-build` left open so new IDE releases install without manual bumps.

## [0.7.0] - 2026-05-21
### Added
- **`CL: Toggle Star`** - toggles a ⭐ marker on the current item.
- **`CL: Toggle Pin`** - toggles a 📌 marker.
- **`CL: Toggle Flag`** - toggles a 🚩 marker.
- **`CL: Toggle Note`** - toggles a 📝 marker.
- All four available via the editor right-click menu and `Ctrl+Shift+A` action search. Markers can coexist: starring a flagged item yields `⭐ 🚩 Task` rather than replacing the flag. Multi-line selection toggles every item in the range in one stroke.
- Pure `toggleMarker(content, marker)` and `computeToggleMarker(line, prefix, marker)` functions in `ItemCommands.kt`, with 17 new JUnit tests covering presence detection, removal at any position, marker coexistence, and edge cases (empty content, multiple internal spaces, depth/number preservation).

### Changed
- Extracted abstract `ChevronMarkerToggleAction` base class so each new marker action is a one-line subclass. Future markers (e.g. priority, colour label) add zero boilerplate.

## [0.6.0] - 2026-05-17
### Added
- **`CL: Toggle Done`** action (`Ctrl+Alt+D`). Cycles the current chevron item between unchecked and checked:
  - `>> - Task` → `>> - [x] Task`
  - `>> - [x] Task` → `>> - [ ] Task`
  - Works on bullet items (`>> -`) and numbered items (`>> 1.`)
  - Works at any chevron depth (`>>`, `>>>`, `>>>>`)
- Multi-line support: select multiple lines and `Ctrl+Alt+D` toggles every chevron item in the selection in one stroke. Non-item lines (headers, plain markdown) are silently skipped.
- Action available under the editor right-click menu as well as the shortcut.
- Pure `computeToggleDone` and `toggleCheckbox` functions in `ItemCommands.kt` with full plain-JUnit coverage (20 tests).

## [0.5.0] - 2026-05-17
### Added
- **Auto-fix numbering as you type**. The plugin now watches all open `.md` files and silently renumbers numbered lists when sequences break. Typing `>> 2.` immediately after `>> 1. ... >> 2.` (a duplicate) automatically becomes `>> 3.`. Independent per section and per chevron depth - lists in different sections never collide.
- New `autoFixNumbering` setting under `Tools → Chevron Lists`, on by default. Toggle off if you want only the warning underlines without auto-edits.
- Pure `computeAutoFixEdits` function in `Diagnostics.kt` with full plain-JUnit coverage (7 new tests).
- Application-level `ChevronAutoFixListener` service with 250ms debounce, applied via `WriteCommandAction` so edits stack with the user's own undo history correctly.

### Changed
- The "Default new list type" dropdown now shows **Numbered list (>> 1.)** / **Bullet list (>> -)** for clarity. The underlying stored values remain `"ordered"` / `"unordered"` for cross-plugin consistency with the VS Code extension.

## [0.4.0] - 2026-05-17
### Added
- **Settings panel**. New `Settings → Tools → Chevron Lists` panel with two configurable options:
  - **List prefix** - the character used after `>>` for bullet items (default `-`, change to `*` for `>> *`, etc.).
  - **Default new list type** - `unordered` inserts `>> - ` after Enter on a header (default), `ordered` inserts `>> 1. ` so headers start numbered lists by default.
- Persistent settings stored in `chevronLists.xml` at the IDE config level, shared across all projects.
- `ChevronEnterHandler` now reads both settings live - no IDE restart required when you change them.

## [0.3.0] - 2026-05-17
### Added
- **Enter-key list continuation**. Pressing Enter on a chevron line now auto-inserts the next item:
  - On `> Header` → inserts `>> - ` (first item of a new list)
  - On `>> - content` → inserts `>> - ` (next bullet)
  - On `>> N. content` → inserts `>> N+1. ` (next number)
  - On an empty list item → clears the line and falls through to default Enter (ends the list)
- Pure logic in `EnterContinuation.kt` with full plain-JUnit coverage (18 tests).

## [0.2.0] - 2026-05-17
### Added
- Bad-numbering diagnostic: flags numbered lists that break sequence (e.g. `>> 1.` followed by `>> 3.`) with a warning underline and a hover message showing the expected number. Independent per section and per chevron depth - lists in different sections never collide.
- Empty-section diagnostic: flags any `> Section` header that has no chevron items before the next section starts. The currently-trailing section is never flagged since you may still be writing it.
- New `Diagnostics.kt` module: pure diagnostic functions (`collectIssues`, `collectDuplicateHeaders`, `collectDuplicateSubheadings`, `collectBadNumbering`, `collectEmptySections`) with full plain-JUnit coverage.

### Changed
- `ChevronListsAnnotator` refactored to split syntax highlighting from diagnostic detection. All diagnostic logic now lives in `Diagnostics.kt` and the annotator simply translates pure findings into IntelliJ annotations.

## [0.1.0] - 2026-05-17
### Added
- Initial release: chevron syntax highlighting in markdown files
- Warning underline for duplicate `> Section` headers
- Warning underline for duplicate `## Subheading` markdown headings
- `CL: Open Settings` placeholder action under the Tools menu
- Pure parsing logic in `Patterns.kt` with full JUnit coverage