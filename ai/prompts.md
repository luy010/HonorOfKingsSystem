# Prompts Record

## Prompt 01
- **Date & Time:** 2026-06-07 21:00 (approx.)
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Architect Agent
- **Related Commit:** d1c2563 (`[AI-Architect] add abstract class Person`)
- **My Prompt:** "Create abstract class Person in src/model/Person.java with private fields id, name, password, role, generate constructor, getters/setters, and declare abstract method login(String inputPassword)."
- **AI Response Summary:** Generated Person class with all required fields and methods.
- **Check Points:**
  1. **Accept/Modify/Reject:** Accepted.
  2. **Compilation:** Successfully compiled with no errors.
  3. **Requirement fit:** Matched the specification (abstract class, login method).
  4. **Bugs introduced:** None. The code was correct and complete.

## Prompt 02
- **Date & Time:** 2026-06-07 21:14
- **AI Tool/Model:** Trae Builder
- **Agent Role:** Architect Agent
- **Related Commit:** e0c1726 (`[AI-Architect] add HeroType enum`)
- **My Prompt:** "Create enum HeroType with constants WARRIOR, MAGE, ASSASSIN, MARKSMAN, TANK, SUPPORT, and a method getDisplayName() returning Chinese names."
- **AI Response Summary:** Generated enum with displayName field and getDisplayName().
- **Check Points:**
  1. **Accept/Modify/Reject:** Accepted, but later made constructor private (best practice).
  2. **Compilation:** Compiled without errors.
  3. **Requirement fit:** Yes, all hero types covered.
  4. **Bugs introduced:** None. The constructor was default package-private; changing to private had no negative effect.

## Prompt 03
- **Date & Time:** 2026-06-07 21:14
- **AI Tool/Model:** Trae Builder
- **Agent Role:** Architect Agent
- **Related Commit:** 2249ea7 (`[AI-Architect] add MatchResult enum`)
- **My Prompt:** "Create enum MatchResult with constants WIN, LOSS, DRAW."
- **AI Response Summary:** Generated simple enum.
- **Check Points:**
  1. **Accept/Modify/Reject:** Accepted.
  2. **Compilation:** Compiled.
  3. **Requirement fit:** Yes, covers match outcomes.
  4. **Bugs introduced:** No.

## Prompt 04
- **Date & Time:** 2026-06-07 21:48
- **AI Tool/Model:** Trae Builder
- **Agent Role:** Implementation Agent
- **Related Commit:** c7d24d1 (`[Human] add complete and correct model classes`)
- **My Prompt:** "Generate all remaining model classes: Player, Admin, Hero, Equipment, Team, MatchRecord with required fields and associations."
- **AI Response Summary:** Generated incomplete versions: Hero lacked baseATK and compatibleEquipment; Equipment lacked usageCount and used atkBonus instead of bonusATK.
- **Check Points:**
  1. **Accept/Modify/Reject:** **Rejected** – the output did not meet specification.
  2. **Compilation:** Would compile but would not satisfy coursework requirements due to missing fields.
  3. **Requirement fit:** Failed – missing usage count for equipment ranking, missing base attack and equipment list for hero.
  4. **Bugs introduced:** N/A (code not used). Instead, I manually wrote all model classes correctly.

## Prompt 05 (Example for future service layer)
- **Date & Time:** (to be added)
- **AI Tool/Model:** Trae Builder
- **Agent Role:** Implementation Agent
- **Related Commit:** (to be added)
- **My Prompt:** "Implement DataInitializer with 10 players, 15 heroes, 20 equipment, 3 teams, 10 match records."
- **AI Response Summary:** (to be filled)
- **Check Points:**
  1. Accept/Modify/Reject:
  2. Compilation:
  3. Requirement fit:
  4. Bugs introduced:
