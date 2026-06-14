# Code Review Record

## Review 1: Player Deletion Case Sensitivity
- **Reviewer Agent Role:** Testing/Reviewer Agent
- **Date:** 2026-06-14
- **Files reviewed:** `src/ui/ConsoleMenu.java`, `src/service/GameDataManager.java`
- **Issue found:** Deleting a player by ID failed if the input case did not exactly match the stored ID (e.g., `p99` vs `P99`). The program still printed "Player deleted" even when no player was removed.
- **Severity:** Medium – affects data integrity.
- **Suggested fix:** Convert both stored IDs and user input to lowercase; add existence check before removal.
- **Human decision:** Accepted. Fixed in commit `52f94a0` and later `928dbf6` (case‑insensitive handling added).
- **Related commits:** `52f94a0`, `928dbf6`

## Review 2: Equipment Usage Count Always Zero
- **Reviewer Agent Role:** Testing/Reviewer Agent
- **Date:** 2026-06-14
- **Files reviewed:** `src/util/DataInitializer.java`, `src/service/GameDataManager.java`
- **Issue found:** All equipment had `usageCount = 0`, making the equipment ranking meaningless. Also, only the first two equipment items were assigned to heroes.
- **Severity:** Medium – required by coursework for equipment statistics.
- **Suggested fix:** Assign random usageCount during initialization and distribute equipment more evenly across heroes using circular index.
- **Human decision:** Accepted. Implemented in commit `928dbf6`.
- **Related commits:** `928dbf6`

## Review 3: Missing Exception Handling for User Input
- **Reviewer Agent Role:** Testing/Reviewer Agent
- **Date:** 2026-06-14
- **Files reviewed:** `src/ui/ConsoleMenu.java`
- **Issue found:** When user enters a non‑integer (e.g., letter) at a menu choice, `Integer.parseInt()` throws `NumberFormatException` and crashes the program.
- **Severity:** High – affects robustness.
- **Suggested fix:** Wrap parsing in `try-catch` and prompt again.
- **Human decision:** (Pending – to be implemented as a separate `[Human]` commit)

## Review 4: Missing Hero Pick Rate in Match History
- **Reviewer Agent Role:** Testing/Reviewer Agent
- **Date:** 2026-06-14
- **Files reviewed:** `src/service/SearchService.java`, `src/ui/ConsoleMenu.java`
- **Issue found:** Match history displays only match details but does not compute hero pick rate (percentage of matches a hero was used).
- **Severity:** Low – required by coursework but not critical for core functionality.
- **Suggested fix:** Add method to count hero occurrences across matches and display top heroes with percentages.
- **Human decision:** (Optional, can be done as extra feature)
