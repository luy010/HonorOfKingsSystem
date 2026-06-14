# Prompts Record

## Prompt 01
- **Date & Time:** 2026-06-07 21:00
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Architect Agent
- **Related Commit:** d1c2563
- **My Prompt:** "Create abstract class Person in src/model/Person.java with private fields id, name, password, role, generate constructor, getters/setters, and declare abstract method login(String inputPassword)."
- **AI Response Summary:** Generated complete Person class with all required fields and methods.
- **My Decision:** Accepted – code compiled and matched requirements perfectly.

## Prompt 02
- **Date & Time:** 2026-06-07 21:14
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Architect Agent
- **Related Commit:** e0c1726
- **My Prompt:** "Create enum HeroType with constants WARRIOR, MAGE, ASSASSIN, MARKSMAN, TANK, SUPPORT, and a method getDisplayName() returning Chinese names."
- **AI Response Summary:** Generated enum with displayName field and getDisplayName() method.
- **My Decision:** Accepted – later changed Chinese names to English for UI consistency (manual edit).

## Prompt 03
- **Date & Time:** 2026-06-07 21:14
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Architect Agent
- **Related Commit:** 2249ea7
- **My Prompt:** "Create enum MatchResult with constants WIN, LOSS, DRAW."
- **AI Response Summary:** Generated simple enum with three constants.
- **My Decision:** Accepted – no modifications needed.

## Prompt 04
- **Date & Time:** 2026-06-07 21:30
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Implementation Agent
- **Related Commit:** c7d24d1 (manual rewrite, AI output not used)
- **My Prompt:** "Generate all remaining model classes: Player, Admin, Hero, Equipment, Team, MatchRecord with required fields and associations."
- **AI Response Summary:** Generated incomplete classes – Hero missing baseATK and compatibleEquipment; Equipment missing usageCount and bonusATK.
- **My Decision:** Rejected – AI output did not meet specification. Manually wrote all model classes correctly.

## Prompt 05
- **Date & Time:** 2026-06-08 14:00
- **AI Tool/Model:** Trae Builder (DeepSeek)
- **Agent Role:** Implementation Agent
- **Related Commit:** eb7176c
- **My Prompt:** "Implement DataInitializer with 10 players, 15 heroes, 20 equipment, 3 teams, 10 match records, and FileStorageService for CSV persistence."
- **AI Response Summary:** Generated skeleton for DataInitializer, FileStorageService, and integrated load/save logic.
- **My Decision:** Accepted but modified to add proper handling of relationships (player-hero, team-members, match picks).

## Prompt 06
- **Date & Time:** 2026-06-14 10:30
- **AI Tool/Model:** Trae Assistant (Built-in)
- **Agent Role:** Implementation Agent
- **Related Commit:** 928dbf6
- **My Prompt:** "Equipment usage count always shows zero. Fix so that usageCount reflects how many times equipment appears in matches."
- **AI Response Summary:** Added method to calculate usage based on hero picks in matches, and modified DataInitializer to assign random initial usageCount.
- **My Decision:** Accepted – all equipment now have non-zero usageCount, ranking works meaningfully.

## Prompt 07
- **Date & Time:** 2026-06-14 11:00
- **AI Tool/Model:** Trae Assistant (Built-in)
- **Agent Role:** Implementation Agent
- **Related Commit:** 928dbf6
- **My Prompt:** "Only two equipment items have usage because heroes always get the same first two. Distribute equipment evenly to all heroes."
- **AI Response Summary:** Changed equipment assignment logic from always taking first two to circular distribution across heroes.
- **My Decision:** Accepted – all 20 equipment now have non-zero usageCount and appear in ranking.
