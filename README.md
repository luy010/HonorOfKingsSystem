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
javac -encoding UTF-8 -d . src/model/*.java src/service/*.java src/util/*.java src/ui/*.java src/Main.java

# Run
java Main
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

- `[AI-Architect]` - Architecture design
- `[AI-Implementation]` - Code implementation
- `[AI-Review]` - Code review
- `[Human]` - Manual modification
- `[Feature]` - New feature
- `[Fix]` - Bug fix
- `[Docs]` - Documentation update

## License

This project is a coursework project.
