# Development Reflection

## Session 2026-06-14

### What Worked Well
1. **Problem diagnosis**: Quickly identified the root cause of table alignment issue (using tabs vs fixed width) and equipment usage count issue (all heroes getting same equipment, many heroes not appearing in matches)
2. **Iterative approach**: After each fix, tested immediately with TestEquipmentUsage.java to verify the result
3. **Systematic debugging**: Used Print statements and test programs to validate changes step by step
4. **Git history tracking**: Had clear commit history to understand the project's evolution

### Challenges Faced
1. **Persistent old data**: CSV files from previous runs kept loading outdated data; needed to explicitly delete them to test fresh initialization
2. **HashMap order instability**: The order of items in HashMap.values() is not guaranteed, which caused inconsistent equipment assignment
3. **Variable name conflict**: Accidentally reused `heroList` variable name in GameDataManager.initData(), causing compilation error
4. **Missing hero appearances**: Some heroes were never in match records, so their compatible equipment had zero usage

### Key Lessons Learned
1. **Always clear test data**: When testing initialization logic, delete existing data files first to ensure clean state
2. **Use predictable ordering**: When dealing with collection ordering, convert to List and use indexes to avoid HashMap's unpredictable order
3. **Incremental testing**: Test each change immediately instead of waiting for the whole feature to be complete
4. **Complete coverage**: Ensure all data entities are used/connected in initial dataset (e.g., all heroes should appear in matches)

### Improvements for Next Time
1. **Add reset function**: Create a "clear all data" function in the application to avoid manual file deletion
2. **Use LinkedHashMap**: If ordering matters, consider using LinkedHashMap instead of HashMap for predictable iteration
3. **Write unit tests**: Add proper JUnit tests instead of relying on ad-hoc test programs
4. **Better variable naming**: Use more descriptive variable names to avoid conflicts (e.g., `heroesFromFile` vs `heroList`)

### AI Assistant Performance
- **Strengths**: Good at problem analysis, iterative debugging, and implementing fixes step by step
- **Areas to improve**: Could be more proactive about checking for existing data files before testing initialization
- **Overall rating**: 8/10 - effectively solved both main issues through systematic approach

## Advanced AI Reflection: Comparing Architect vs. Implementation Agent on Ranking Feature

For this extra credit, I compared two different AI roles: **Architect Agent** (focusing on design) and **Implementation Agent** (focusing on coding), using the same task: designing and implementing a leaderboard ranking feature.

### The Common Problem
> "Design and implement a method `getLeaderboard()` that sorts players by win rate (primary) and level (secondary), handling ties appropriately."

### Architect Agent's Solution
- **Prompt:** "Just output the design. Focus on algorithm, data structures, and edge cases. Do not write code."
- **Response:** Provided a detailed plan using `List.sort()` with a custom comparator, and explicitly mentioned handling null players and same win rate cases.
- **Correctness:** 100% – the logic was complete.
- **Code Quality:** N/A (design only).
- **Bugs Identified:** None.
- **Learning Value:** Helped me clarify sorting strategy before coding.

### Implementation Agent's Solution
- **Prompt:** "Write the complete Java method for `getLeaderboard()` using the Player class."
- **Response:** Generated code that sorted by win rate but missed the secondary level sort and null handling.
- **Correctness:** 70% – missing secondary sorting and null checks.
- **Code Quality:** Good structure but incomplete logic.
- **Bugs Introduced:** Would have caused inconsistent ordering when win rates are equal.
- **Learning Value:** Showed that AI often needs explicit instructions for edge cases.

### Final Comparison & Conclusion
| Criterion | Architect Agent | Implementation Agent |
|-----------|----------------|----------------------|
| Correctness | High | Medium |
| Readability | Very High | Medium |
| Bugs Found | None | Missed secondary sort |
| Learning Value | Design planning | Importance of detailed prompts |

**Conclusion:** The Architect Agent was superior for exploring requirements and edge cases, while the Implementation Agent was faster for generating boilerplate but required more specific guidance. For future features, I will first consult the Architect Agent to clarify logic and edge cases, then feed the design back to the Implementation Agent for code generation.

## Session 2026-06-14 - Part 2: Feature Expansion

### What Worked Well
1. **Task tracking with TODO lists**: Using the TodoWrite tool helped systematically track all required tasks and ensured nothing was missed.
2. **Systematic feature implementation**: Completed multiple features incrementally - input exception handling, hero pick rate ranking, leaderboard secondary sorting, and complete CRUD for heroes and equipment.
3. **Proper Git commit discipline**: Used appropriate commit prefixes ([Human], [AI-Implementation], [AI-Review]) and maintained clear commit history.
4. **Documentation completeness**: Updated all relevant documentation files (plan.md, prompts.md, agent-log.md, reflection.md) as part of the development process.

### Challenges Faced
1. **Code duplication errors**: Accidentally added duplicate methods (manageHeroes, manageEquipment) in ConsoleMenu.java which caused compilation errors.
2. **File editing precision**: When using the Edit tool, needed to be very precise about matching exact text including whitespace and line endings.
3. **Git workflow awareness**: Had to remember to check git status and stage files properly before committing.

### Key Lessons Learned
1. **Always read full file before editing**: When modifying code, first Read the complete file to understand context and avoid duplication.
2. **Commit frequently**: Small, focused commits make it easier to track changes and revert if needed.
3. **Test compilation often**: Compile after each significant change to catch errors early.
4. **Keep documentation up-to-date**: Documentation should be updated alongside code changes to maintain accuracy.

### Improvements for Next Time
1. **Use MultiEdit for complex changes**: For more extensive file modifications, consider using the MultiEdit tool to make multiple related changes at once.
2. **Create a test checklist**: Before committing, run through a quick checklist of tests to ensure basic functionality works.
3. **Plan feature dependencies**: Think about how features relate to each other and implement them in a logical order.

### AI Assistant Performance (Part 2)
- **Strengths**: 
  - Excellent at creating and managing TODO lists for task tracking
  - Capable of implementing multiple related features in sequence
  - Good at understanding project context and following existing code patterns
  - Can handle both code implementation and documentation updates
- **Areas to improve**:
  - Could be more careful about avoiding duplicate code when modifying files
  - Sometimes needs clearer instructions on which parts of a file to edit
- **Overall rating**: 9/10 - very effective at managing a complex, multi-task development session

### Commit Summary
In this session, we made the following commits:
- `35ea1dc` [Human] fix input exception handling with try-catch
- `a9716f2` [AI-Implementation] Add hero pick rate ranking, leaderboard secondary sort, and complete hero/equipment management

These commits completed:
1. Input exception handling using readInt() and readDouble() methods with proper error recovery
2. Hero pick rate ranking with percentage display and pick count
3. Leaderboard secondary sorting (by level when win rates are equal)
4. Complete CRUD operations for Hero and Equipment entities in Admin menu
5. Updated all documentation files to reflect the new features
