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
