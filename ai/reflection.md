# AI Development Reflection

## Part 1: AI Learning and Workflow

### 1. What was your plan for using AI?

> I planned to use AI to generate most of the implementation code, while human would do the architecture and design work first, and then use AI tools to accelerate writing the actual code.

### 2. How did this plan change?

> Initially I tried using AI at the very beginning for all tasks, but quickly switched to human first creating a detailed plan.md, then letting AI follow that plan. Also used AI more for reviewing after code was written, rather than just generating code upfront.

### 3. What are three prompts that worked well? Why?

> a) Prompting for file structure with "don't write any code yet" - this avoided overwhelming output and let me focus on design.
> 
> b) Giving precise instructions like "Just output the code - no extra explanation" - this reduced token usage and made copying easier.
> 
> c) Using AI to review code written by another AI - this caught bugs I missed, like the equipment usageCount issue.

### 4. What are three prompts that worked poorly? Why?

> a) Asking "write the entire system" - way too broad, the output was incomplete and unusable.
> 
> b) Vague questions like "make this better" without specific criteria - AI didn't know what "better" meant.
> 
> c) Asking for design and code in the same prompt - it confused the AI, resulting in half-finished work.

### 5. How did you verify the AI's output?

> I always compiled the code immediately after any AI generation. If it didn't compile, I sent the error back to the AI. I also ran the test cases manually and checked results against expectations.

### 6. How did you iterate with the AI when you were unhappy with its output?

> First I'd point out the specific bug or missing feature. If that didn't work, I simplified the task and asked for just one small piece. If still problematic, I wrote that part manually instead.

### 7. What Java concept are you still unsure about?

> I'm still a bit unsure about more advanced file I/O operations, especially when dealing with complex object relationships. For example, when saving a Team that contains Players, I worry about maintaining referential integrity and avoiding duplicate data in the CSV files. I understand the basic BufferedReader and BufferedWriter usage, but nested serialization of collections still feels tricky.

### 8. How did AI help you?

> AI saved me a lot of time writing repetitive code like getters and setters. It also helped me discover edge cases I hadn't thought about, like null checks in the ranking comparator. Also, it was great for refactoring and cleaning up code.

### 9. How did AI hinder you?

> Sometimes AI introduced logical bugs, like the initial equipment usageCount always being zero, which took time to debug. Also, occasionally AI would change the entire structure of a class without being asked, which broke existing code that relied on it.

### 10. What would you do differently next time?

> I would write more test cases upfront before starting implementation, to catch AI bugs faster. I'd also commit more frequently after each small AI change, making it easier to revert. And I'd be more precise with my prompt wording, avoiding any ambiguity.

---

## Part 2: Project-Specific AI Reflection

### Challenges Encountered

The main challenge was implementing proper file I/O that maintains all the relationships between entities (players, heroes, teams, etc.). Initially the AI wrote a naive CSV approach that only saved basic fields and lost relationships. We had to iterate several times to get it right.

### AI Tools & Roles Used

- **Implementation Agent**: Generated most Java classes and service logic
- **Testing/Reviewer Agent**: Reviewed code, found edge cases, wrote test cases
- **Architect Agent (human-led)**: Created plan.md and overall system design

### Interesting Discoveries

AI is excellent at writing boilerplate code (like enums, simple models) but struggles with complex algorithmic logic (like the leaderboard comparator with tie-breaking). For the ranking logic, I had to manually correct the AI implementation several times.

### Outcome & Opinion

The final system works correctly. I'm satisfied with how AI accelerated development, but I still believe human oversight is essential, especially for architecture and verification.

---

## Advanced AI Reflection: Comparing Architect Agent vs Implementation Agent

For this extra credit, I compared two different AI roles: **Architect Agent** (focusing on design) and **Implementation Agent** (focusing on coding), using the same task: designing and implementing a leaderboard ranking feature.

### The Common Problem

> "Design and implement a method `getLeaderboard()` that sorts players by win rate (primary) and level (secondary), handling ties appropriately."

### Architect Agent's Solution

- **Prompt**: "Just output the design. Focus on algorithm, data structures, and edge cases. Do not write code."
- **Response**: Provided a detailed plan using `List.sort()` with a custom comparator, and explicitly mentioned handling null players and same win rate cases.
- **Correctness**: High - the logic was complete and correct.
- **Readability**: Very clear design document.
- **Bugs Found**: None identified in the design.
- **Learning Value**: Helped me clarify the sorting strategy and edge cases before writing any code.

### Implementation Agent's Solution

- **Prompt**: "Write the complete Java method for `getLeaderboard()` using the Player class."
- **Response**: Generated code that sorted by win rate but missed the secondary level sort and null handling.
- **Correctness**: Medium - missing secondary sorting and null checks.
- **Readability**: Good structure but incomplete logic.
- **Bugs Introduced**: Would have caused inconsistent ordering when win rates are equal and potential NullPointerException.
- **Learning Value**: Showed that AI often needs explicit instructions for edge cases.

### Final Comparison & Conclusion

| Criterion | Architect Agent | Implementation Agent |
|-----------|----------------|----------------------|
| Correctness | High | Medium |
| Readability | Very High | Medium |
| Bugs Found | None | Missed secondary sort & null checks |
| Learning Value | Excellent for design planning | Shows importance of detailed prompts |

**Conclusion**: The Architect Agent was superior for exploring requirements and edge cases, while the Implementation Agent was faster for generating boilerplate but required more specific guidance. For future features, I will first consult the Architect Agent to clarify logic and edge cases, then feed the design back to the Implementation Agent for code generation.
