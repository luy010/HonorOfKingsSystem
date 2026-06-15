# Test Cases for Honor of Kings Information Management System

## TC01: Admin Login
- **Input:** choice='1', username=`admin`, password=`admin123`
- **Expected Output:** Login successful, admin menu shown
- **Actual Output:--- Admin Menu ---
                  1. Player Lookup
                  2. Team Overview
                  3. Hero Details
                  4. Equipment Statistics
                  5. Match History
                  6. Leaderboard
                  7. Data Management
                  8. Logout
                  Choice:
- **Pass/Fail:Pass
- **Bug Found: None

## TC02: Player Login
- **Input:** choice='1',username=`P01`, password=`pwd1`
- **Expected Output:** Login successful, player menu shown
- **Actual Output:--- Player Menu ---
                  1. View My Info
                  2. Player Lookup
                  3. Team Overview
                  4. Hero Details
                  5. Equipment Statistics
                  6. Match History
                  7. Leaderboard
                  8. Logout
                  Choice:
- **Pass/Fail:**Pass
- **Bug Found:** None

## TC03: Invalid Login
- **Input:** choice='1', username=`wrong`, password=`wrong`
- **Expected Output:** "Invalid username or password"
- **Actual Output:** Username: wrong
                     Password: wrong
                     Invalid username or password.

- **Pass/Fail:** Fail
- **Bug Found:** None


## TC04: Player Lookup (existing)
- **Input:** name=` Meng Lei`
- **Expected Output:** Display player info (ID, name, level, win rate, owned heroes)
- **Actual Output:** ID: P01, Name: Meng Lei, Level: 30, WinRate: 0.75
                     Owned heroes:
                                  Li Bai (Assassin)
                                  Zhuge Liang (Mage)
                                  Lu Bu (Warrior)
**Pass/Fail:** Pass
- **Bug Found:** None
1

## TC05: Player Lookup (non-existing)
- **Input:** name=`Unknown`
- **Expected Output:** "Player not found"
- **Actual Output:** Player not found.
- **Pass/Fail:** Pass
- **Bug Found:** None

## TC06: Team Overview
- **Input:** teamId=`T01`
- **Expected Output:** Show team ID, members, total matches, win rate
- **Actual Output:** Team ID: T01, Total matches: 20, Win rate: 0.6
                     Members:
                              Meng Lei (Level 30)
                              Lao Shuai (Level 28)
                              Yi Nuo (Level 29)

- **Pass/Fail:** Pass
- **Bug Found:** None

## TC07: Hero Details
- **Input:** hero name=`Li Bai`
- **Expected Output:** Show hero type, base ATK, compatible equipment
- **Actual Output:**  Li Bai, Type: Assassin, Base ATK: 85
                      Compatible equipment:
                        Pure Sky
                      Icebound Gauntlet
- **Pass/Fail:** Pass
- **Bug Found:** None

## TC08: Equipment Statistics
- **Input:** (no input)
- **Expected Output:** Show equipment list sorted by usage count
- **Actual Output:** 
Equipment rank by usage count:
Overlord's Armor - usage: 0
Trinity Force - usage: 0
Cursed Blade - usage: 0
Endless Blade - usage: 0
Witch's Cloak - usage: 0
Broken Army - usage: 0
Raging Armor - usage: 0
Lightning Dagger - usage: 0
Thornmail - usage: 0
Endless Pain - usage: 0
Lotus Cloak - usage: 0
Mace of Annihilation - usage: 0
Pure Sky - usage: 0
Icebound Gauntlet - usage: 0
Frost Storm - usage: 0
Shadow Axe - usage: 0
Ominous Omen - usage: 0
Vampire Blade - usage: 0
Guardian's Shelter - usage: 0
Shadow Blade - usage: 0
- **Pass/Fail:** Pass
- **Bug Found:** All usageCount values are zero, ranking list is arbitrary. Need to assign      non-zero usage counts in DataInitializer.
## Has been fixed
- **Actual Output:** 
Equipment rank by usage count:
Overlord's Armor - usage: 5
Trinity Force - usage: 5
Cursed Blade - usage: 4
Endless Blade - usage: 4
Witch's Cloak - usage: 4
Broken Army - usage: 4
Raging Armor - usage: 4
Lightning Dagger - usage: 4
Thornmail - usage: 4
Endless Pain - usage: 4
Lotus Cloak - usage: 3
Mace of Annihilation - usage: 3
Pure Sky - usage: 2
Icebound Gauntlet - usage: 2
Frost Storm - usage: 2
Shadow Axe - usage: 2
Ominous Omen - usage: 1
Vampire Blade - usage: 1
Guardian's Shelter - usage: 1
Shadow Blade - usage: 1
- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC09: Match History
- **Input:** player name=`Meng Lei`
- **Expected Output:** Show last 5 matches with opponent, date, result
- **Actual Output:** Match M09 on 2026-05-09 Result: WIN
Match M08 on 2026-05-08 Result: WIN
Match M06 on 2026-05-06 Result: WIN
Match M05 on 2026-05-05 Result: WIN
Match M03 on 2026-05-03 Result: WIN
- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC10: Leaderboard
- **Input:** (no input)
- **Expected Output:** Show top 10 players by win rate
- **Actual Output:** 
Top 10 players by win rate:
1. Fei Niu - Win rate: 0.85
2. Mao Shen - Win rate: 0.8
3. Meng Lei - Win rate: 0.75
4. Yi Nuo - Win rate: 0.72
5. Ci Tong - Win rate: 0.7
6. Lao Shuai - Win rate: 0.68
7. Wu Hen - Win rate: 0.65
8. A Tai - Win rate: 0.6
9. Wei Zhuang - Win rate: 0.55
10. Xing Chen - Win rate: 0.52
- **Pass/Fail:** Pass
- **Bug Found:** None

## TC11: Admin Add Player
- **Input:** ID=`P99`, Name=`Test`, Password=`test`, Level=`20`, WinRate=`0.5`
- **Expected Output:** Player added. Then list players includes P99
- **Actual Output:** 
Data saved successfully.
Player added successfully.
ID      Name            Level   WinRate
P01     Meng Lei        30      0.75
p99     Test            20      0.50
P03     Yi Nuo          29      0.72
P02     Lao Shuai       28      0.68
P05     A Tai           26      0.60
P04     Wu Hen          27      0.65
P07     Fei Niu         30      0.85
P06     Mao Shen        30      0.80
P09     Wei Zhuang      25      0.55
P08     Ci Tong         28      0.70
P10     Xing Chen       24      0.52
- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC12: Admin Delete Player
- **Input:** Player ID=`p99`
- **Expected Output:** Player deleted. Then list players does not include P99
- **Actual Output:** 
Data saved successfully.
Player deleted.
ID      Name            Level   WinRate
P01     Meng Lei        30      0.75
P03     Yi Nuo          29      0.72
P02     Lao Shuai       28      0.68
P05     A Tai           26      0.60
P04     Wu Hen          27      0.65
P07     Fei Niu         30      0.85
P06     Mao Shen        30      0.80
P09     Wei Zhuang      25      0.55
P08     Ci Tong         28      0.70
P10     Xing Chen       24      0.52
- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC13: Player Edit Name
- **Input:** Player P01, change name to `NewName`
- **Expected Output:** Name updated, persists after restart
- **Actual Output:** 
Data saved successfully.
Player updated.
ID      Name           Level   WinRate
P01     NewName        30      0.75
P03     Yi Nuo         29      0.72
P02     Lao Shuai      28      0.68
P05     A Tai          26      0.60
P04     Wu Hen         27      0.65
P07     Fei Niu        30      0.85
P06     Mao Shen       30      0.80
P09     Wei Zhuang     25      0.55
P08     Ci Tong        28      0.70
P10     Xing Chen      24      0.52
- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC14: Player Edit Password
- **Input:** Player P01, change password to `newpass`
- **Expected Output:** Password updated, can login with new password
- **Actual Output:** 
Username: P01
Password: newpass
Welcome, Meng Lei

- **Pass/Fail:** Pass
- **Bug Found:** None   

## TC15: Data Persistence
- **Input:** Add a player (e.g., P99), restart program
- **Expected Output:** Player still exists after restart
- **Actual Output:** 
Choice: 2
Enter Player ID: P11
Enter Name: LU
Enter Password: yifan
Enter Level (1-30): 25
Enter Win Rate (0.0-1.0): 1.0
Data saved successfully.
Player added successfully.

--- Manage Players ---
1. List all players
2. Add new player
3. Update player
4. Delete player
5. Back
Choice: 5

--- Data Management ---
1. Manage Players
2. Manage Heroes
3. Manage Equipment
4. Manage Teams
5. Manage Match Records
6. Back to Admin Menu
Choice: 6

--- Admin Menu ---
1. Player Lookup
2. Team Overview
3. Hero Details
4. Equipment Statistics
5. Match History
6. Leaderboard
7. Data Management
8. Logout
Choice: 8

1. Login
2. Exit
Choice: 1
Username: P11
Password: yifan
Welcome, LU
- **Pass/Fail:** Pass
- **Bug Found:** None     
