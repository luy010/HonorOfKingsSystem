# Honor of Kings Information Management System

A Java-based information management system for Honor of Kings, supporting management and querying players, heroes, equipment, teams, and match records.

## Features

### User System
- Login authentication (Admin/Player)
- Role-based access control

### Query Features
- **Player Lookup** - Search players by name
- **Team Overview** - View team members, average level, win rate
- **Hero Details** - View hero information, compatible equipment, and players who own it
- **Equipment Statistics** - Equipment usage count ranking, sorted by usage count descending
- **Match History** - Player/team match records with hero pick rate statistics
- **Hero Pick Rate** - Hero selection frequency statistics
- **Leaderboard** - Top 10 player ranking (win rate primary, level secondary. Tie-breaking: if win rates are equal, sort by level descending)

### Management Features (Admin Only)
- **Player Management** - CRUD operations for players
- **Hero Management** - CRUD operations for heroes
- **Equipment Management** - CRUD operations for equipment
- **Data Persistence** - CSV file storage

## Technology Stack

- **Java** - Core programming language
- **OOP** - Object-oriented design (Inheritance, Polymorphism, Encapsulation)
- **Interface** - `Printable` interface implemented by `Hero` and `Equipment`
- **Collections Framework** - HashMap, ArrayList
- **File I/O** - CSV data persistence
- **Git** - Version control

## Project Structure

```
HonorOfKingsSystem/
├── src/
│   ├── model/              # Data models
│   │   ├── Person.java     # Abstract base class
│   │   ├── Player.java   # Player class
│   │   ├── Admin.java    # Admin class
│   │   ├── Hero.java       # Hero class
│   │   ├── HeroType.java   # Hero type enum
│   │   ├── Equipment.java  # Equipment class
│   │   ├── Team.java      # Team class
│   │   ├── MatchRecord.java # Match record class
│   │   └── MatchResult.java # Match result enum
│   ├── service/            # Business logic
│   │   ├── GameDataManager.java
│   │   ├── AuthenticationService.java
│   │   ├── SearchService.java
│   │   ├── RankingService.java
│   │   └── FileStorageService.java
│   ├── ui/                 # User interface
│   │   └── ConsoleMenu.java
│   ├── util/               # Utilities
│   │   └── DataInitializer.java
│   └── Main.java           # Program entry point
├── data/                   # Data storage directory
├── docs/                   # Documentation
├── ai/                     # AI development records
└── plan.md                 # Project plan
```

## Quick Start

### Compile and Run

```bash
# Compile
javac -encoding UTF-8 -d out src/model/*.java src/service/*.java src/util/*.java src/ui/*.java src/Main.java

# Run
java -cp out Main
```

### Default Login Credentials

**Admin:**
- Username: admin
- Password: admin123

**Player Test Accounts:**
- Username: P01-P10
- Password: pwd1-pwd10

## Core Class Design

### Person (Abstract Base Class)
- `id`, `name`, `password`, `role`
- Abstract method `login(String inputPassword)`

### Player (Extends Person)
- `level`, `winRate`, `ownedHeroes`

### Hero
- `heroId`, `heroName`, `type`, `baseATK`, `compatibleEquipment`

### Equipment
- `equipId`, `equipName`, `usageCount`, `bonusATK`

### Team
- `teamId`, `members`, `totalMatches`, `winRate`

### MatchRecord
- `matchId`, `teamA`, `teamB`, `date`, `result`, `heroPicks`

## Leaderboard Rules

**Primary sorting key: Win rate (descending)
**Secondary sorting key: Level (descending)

When two players have the same win rate, the player with the higher level ranks higher.

## Development Documentation

- [Project Plan](./plan.md) - Detailed project planning and design documentation
- [Test Cases](./docs/test-cases.md) - Complete test records
- [AI Development Records](./ai/) - Prompts, Agent Log, Review, Reflection

## AI Usage Summary

**Extra Credit - Advanced AI Reflection**: I completed the Advanced AI Reflection by comparing Architect Agent and Implementation Agent on the leaderboard ranking feature. See `ai/reflection.md` for details.

## Git Commit Convention

### Commit Prefixes Used
- `[AI-Architect]` - Architecture design
- `[AI-Implementation]` - Code implementation
- `[AI-Review]` - Code review
- `[Human]` - Manual modification
- `[Docs]` - Documentation update
- `[Test]` - Testing
- `[Feature]` - New feature (old, non-standard)
- `[Fix]` - Bug fix (old, non-standard)

### Note on Non-Standard Prefixes
Some earlier commits used [Feature] and [Fix] prefixes. The following commits use standard prefixes:

**[Human] Commits (4):**
- `f1d8f99` - initialize repository
- `a11f0b6` - add plan.md
- `c7d24d1` - add complete and correct model classes
- `35ea1dc` - fix input exception handling with try-catch

**[AI-Architect] Commits (3):**
- `d1c2563` - add abstract class Person
- `e0c1726` - add HeroType enum
- `2249ea7` - add MatchResult enum

**[AI-Implementation] Commits (3):**
- `928dbf6` - add random usageCount to equipment
- `a9716f2` - add hero pick rate ranking, leaderboard secondary sort, complete hero/equipment management
- `807951c` - complete team/match management, add hero owner list, add pick rate in match history, add validation

**[AI-Review] Commits (2):**
- `48436e8` - add code review record for delete case sensitivity and usage count issues
- `d5f9e2c` - add review for missing hero pick rate

## License

This project is a coursework project.
