# Plan.md – AI-Assisted Honor of Kings Information Management System

## 1. Project Goal
Console-based Java application for managing players, heroes, equipment, teams, and match records of Honor of Kings.  
Two user roles: Admin (full data control) and Player (view public info, edit own profile).  
Goal: Implement all required features with clean OOP, AI assistance evidence, and Git version control.

## 2. Requirement Analysis

| Feature | Implementation Plan |
|---------|---------------------|
| Player Lookup | Search by name, display team, level, win rate, owned heroes and their equipment |
| Team Overview | Search by ID/name, show members, average level, total matches, win rate, top player |
| Hero Details | Search by name, show type, stats, compatible equipment, players who own it |
| Equipment Statistics | Rank by usage count (times equipped). Tie-break: alphabetically. |
| Match History | Show last N matches for player/team: opponent, date, result, picked heroes |
| Leaderboard | Top 10 players by win rate (primary) then level (secondary). Rank formula: First sort by win rate descending. If win rates are equal, sort by level descending. |
| Data Management | Admin CRUD on all entities; Player can edit own basic info |
| Authentication | Simple username/password login, role-based menu (Admin/Player) |

## 3. Java Concepts Used
- **Inheritance**: Player and Admin extend Person
- **Polymorphism**: Method overriding for displayInfo()
- **Encapsulation**: Private fields + getters/setters
- **Interface**: `Printable` interface with `getPrintableString()` method, implemented by `Hero` and `Equipment`
- **Collections**: HashMap for fast lookup, ArrayList for lists
- **Exception Handling**: try-catch for file I/O and invalid input
- **File I/O**: CSV files for persistence
- **Enum**: HeroType, MatchResult

## 4. Class Design Summary
| Class | Responsibility |
|-------|----------------|
| Person (abstract) | id, name, password, role, login() |
| Player extends Person | level, winRate, ownedHeroes |
| Admin extends Person | (no extra fields) |
| Hero | heroId, heroName, type, baseATK, compatibleEquipment |
| Equipment | equipId, equipName, usageCount |
| Team | teamId, members, totalMatches |
| MatchRecord | matchId, teamA, teamB, date, result, heroPicks |
| GameDataManager | central storage, CRUD |
| AuthenticationService | login/logout, role check |
| SearchService | lookup methods |
| RankingService | leaderboard, equipment ranking |
| FileStorageService | save/load CSV |
| DataInitializer | create initial dataset |

## 5. UML Draft (Text)
Person (abstract)
  - id: String
  - name: String
  - password: String
  - role: String
  + login(): boolean

Player extends Person
  - level: int
  - winRate: double
  - ownedHeroes: List<Hero>

Admin extends Person

Hero
  - heroId: String
  - heroName: String
  - type: HeroType
  - baseATK: int
  - compatibleEquipment: List<Equipment>

Equipment
  - equipId: String
  - equipName: String
  - usageCount: int

Team
  - teamId: String
  - members: List<Player>
  - totalMatches: int

MatchRecord
  - matchId: String
  - teamA: Team
  - teamB: Team
  - date: LocalDate
  - result: MatchResult

## 6. Data Design
Initial dataset: 10 players, 15 heroes, 20 equipment, 3 teams, 10 match records.  
Persistence: CSV files in `data/` folder.

## 7. AI Usage Plan
| Agent Role | Allowed Assistance |
|------------|--------------------|
| Architect Agent | Class design, UML, relationships |
| Implementation Agent | Generate specific methods, provide assumptions |
| Testing/Reviewer Agent | Generate test cases, find bugs, code review |

AI Tool: DeepSeek API via Cline (in Trae).

## 8. Prompt Strategy
> "Implement method X in class Y. Existing fields: [list]. Requirements: [specific]. Do not rewrite unrelated code."

## 9. Development Timeline
Stage 1: plan.md, repository (Day 1)  
Stage 2: Architect Agent → class skeleton (Day 2)  
Stage 3: Implement model classes + DataInitializer (Day 3-4)  
Stage 4: Menu + SearchService (Day 5-6)  
Stage 5: Authentication + role menu (Day 7)  
Stage 6: RankingService + MatchHistory (Day 8-9)  
Stage 7: Data Management + File I/O (Day 10-11)  
Stage 8: Testing, bug fixes, documentation (Day 12-13)

## 10. Testing Plan
At least 10 manual test cases covering all features, including edge cases (not found, null input, wrong role). Documented in docs/test-cases.md.

## 11. Risk Analysis
| Risk | Mitigation |
|------|-------------|
| AI generates buggy code | Test immediately, use Testing Agent |
| Too few Git commits | Commit after each small task |
| Missing AI evidence | Record prompts and agent log as I go |

## 12. Final Reflection Placeholder
(To be completed after implementation)