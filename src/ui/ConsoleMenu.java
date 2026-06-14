package ui;

import service.*;
import model.*;
import java.util.*;

public class ConsoleMenu {
    private AuthenticationService authService;
    private SearchService searchService;
    private RankingService rankingService;
    private Scanner scanner;

    public ConsoleMenu(AuthenticationService auth, SearchService search, RankingService ranking) {
        this.authService = auth;
        this.searchService = search;
        this.rankingService = ranking;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            Person user = authService.getCurrentUser();
            if (user == null) {
                showLoginMenu();
            } else if (user instanceof Admin) {
                showAdminMenu();
            } else if (user instanceof Player) {
                showPlayerMenu((Player) user);
            }
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private double readDoubleInRange(String prompt, double min, double max) {
        while (true) {
            double value = readDouble(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
        }
    }

    private void showLoginMenu() {
        System.out.println("\n1. Login\n2. Exit");
        int choice = readInt("Choice: ");
        if (choice == 1) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();
            Person user = authService.login(username, password);
            if (user != null) {
                System.out.println("Welcome, " + user.getName());
            } else {
                System.out.println("Invalid username or password.");
            }
        } else if (choice == 2) {
            System.exit(0);
        }
    }

    private void showAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Player Lookup");
        System.out.println("2. Team Overview");
        System.out.println("3. Hero Details");
        System.out.println("4. Equipment Statistics");
        System.out.println("5. Match History");
        System.out.println("6. Leaderboard");
        System.out.println("7. Hero Pick Rate Ranking");
        System.out.println("8. Data Management");
        System.out.println("9. Logout");
        int choice = readInt("Choice: ");
        switch (choice) {
            case 1 -> playerLookup();
            case 2 -> teamOverview();
            case 3 -> heroDetails();
            case 4 -> equipmentStats();
            case 5 -> matchHistory();
            case 6 -> showLeaderboard();
            case 7 -> showHeroPickRateRanking();
            case 8 -> showDataManagementMenu();
            case 9 -> authService.logout();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void showPlayerMenu(Player player) {
        System.out.println("\n--- Player Menu ---");
        System.out.println("1. View My Info");
        System.out.println("2. Player Lookup");
        System.out.println("3. Team Overview");
        System.out.println("4. Hero Details");
        System.out.println("5. Equipment Statistics");
        System.out.println("6. Match History");
        System.out.println("7. Leaderboard");
        System.out.println("8. Hero Pick Rate Ranking");
        System.out.println("9. Logout");
        int choice = readInt("Choice: ");
        switch (choice) {
            case 1 -> viewMyInfo(player);
            case 2 -> playerLookup();
            case 3 -> teamOverview();
            case 4 -> heroDetails();
            case 5 -> equipmentStats();
            case 6 -> matchHistory();
            case 7 -> showLeaderboard();
            case 8 -> showHeroPickRateRanking();
            case 9 -> authService.logout();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void showDataManagementMenu() {
        while (true) {
            System.out.println("\n--- Data Management ---");
            System.out.println("1. Manage Players");
            System.out.println("2. Manage Heroes");
            System.out.println("3. Manage Equipment");
            System.out.println("4. Manage Teams");
            System.out.println("5. Manage Match Records");
            System.out.println("6. Back to Admin Menu");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> managePlayers();
                case 2 -> manageHeroes();
                case 3 -> manageEquipment();
                case 4 -> manageTeams();
                case 5 -> manageMatches();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void managePlayers() {
        GameDataManager dataManager = GameDataManager.getInstance();
        while (true) {
            System.out.println("\n--- Manage Players ---");
            System.out.println("1. List all players");
            System.out.println("2. Add new player");
            System.out.println("3. Update player");
            System.out.println("4. Delete player");
            System.out.println("5. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("\nID      Name                 Level  WinRate");
                    System.out.println("--------------------------------------------");
                    for (Player p : dataManager.getPlayers().values()) {
                        System.out.printf("%-8s%-20s%-8d%.2f%n", 
                            p.getId(), p.getName(), p.getLevel(), p.getWinRate());
                    }
                }
                case 2 -> {
                    System.out.print("Enter Player ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Password: ");
                    String pwd = scanner.nextLine();
                    int level = readIntInRange("Enter Level (1-30): ", 1, 30);
                    double wr = readDoubleInRange("Enter Win Rate (0.0-1.0): ", 0.0, 1.0);
                    Player newPlayer = new Player(id, name, pwd, "Player", level, wr, new ArrayList<>());
                    dataManager.addPlayer(newPlayer);
                    System.out.println("Player added successfully.");
                }
                case 3 -> {
                    System.out.print("Enter Player ID to update: ");
                    String id = scanner.nextLine();
                    Player p = dataManager.getPlayers().get(id);
                    if (p == null) {
                        System.out.println("Player not found.");
                        break;
                    }
                    System.out.print("New Name (leave empty to keep): ");
                    String newName = scanner.nextLine();
                    if (!newName.isEmpty()) p.setName(newName);
                    System.out.print("New Password (leave empty to keep): ");
                    String newPwd = scanner.nextLine();
                    if (!newPwd.isEmpty()) p.setPassword(newPwd);
                    System.out.print("New Level (0 to keep): ");
                    String levelStr = scanner.nextLine();
                    if (!levelStr.isEmpty()) {
                        try {
                            p.setLevel(Integer.parseInt(levelStr));
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid level, keeping original.");
                        }
                    }
                    System.out.print("New Win Rate (0 to keep): ");
                    String wrStr = scanner.nextLine();
                    if (!wrStr.isEmpty()) {
                        try {
                            p.setWinRate(Double.parseDouble(wrStr));
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid win rate, keeping original.");
                        }
                    }
                    dataManager.updatePlayer(p);
                    System.out.println("Player updated.");
                }
                case 4 -> {
                    System.out.print("Enter Player ID to delete: ");
                    String id = scanner.nextLine();
                    dataManager.removePlayer(id);
                    System.out.println("Player deleted.");
                }
                case 5 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void manageHeroes() {
        GameDataManager dataManager = GameDataManager.getInstance();
        while (true) {
            System.out.println("\n--- Manage Heroes ---");
            System.out.println("1. List all heroes");
            System.out.println("2. Add new hero");
            System.out.println("3. Update hero");
            System.out.println("4. Delete hero");
            System.out.println("5. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("\nHero List:");
                    for (Hero h : dataManager.getHeroes().values()) {
                        System.out.println("ID: " + h.getHeroId() + ", Name: " + h.getHeroName() + 
                            ", Type: " + h.getType().getDisplayName() + ", Base ATK: " + h.getBaseATK());
                    }
                }
                case 2 -> {
                    System.out.print("Enter Hero ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.println("Choose Hero Type:");
                    int i = 1;
                    for (HeroType type : HeroType.values()) {
                        System.out.println(i + ". " + type.getDisplayName());
                        i++;
                    }
                    int typeChoice = readInt("Choice: ") - 1;
                    HeroType type = HeroType.values()[typeChoice % HeroType.values().length];
                    int baseATK = readInt("Enter Base ATK: ");
                    Hero newHero = new Hero(id, name, type, baseATK, new ArrayList<>());
                    dataManager.addHero(newHero);
                    System.out.println("Hero added successfully.");
                }
                case 3 -> {
                    System.out.print("Enter Hero ID to update: ");
                    String id = scanner.nextLine();
                    Hero h = dataManager.getHeroes().get(id);
                    if (h == null) {
                        System.out.println("Hero not found.");
                        break;
                    }
                    System.out.print("New Name (leave empty to keep): ");
                    String newName = scanner.nextLine();
                    if (!newName.isEmpty()) h.setHeroName(newName);
                    System.out.print("New Base ATK (0 to keep): ");
                    String atkStr = scanner.nextLine();
                    if (!atkStr.isEmpty()) {
                        try {
                            h.setBaseATK(Integer.parseInt(atkStr));
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ATK, keeping original.");
                        }
                    }
                    dataManager.updateHero(h);
                    System.out.println("Hero updated.");
                }
                case 4 -> {
                    System.out.print("Enter Hero ID to delete: ");
                    String id = scanner.nextLine();
                    dataManager.removeHero(id);
                    System.out.println("Hero deleted.");
                }
                case 5 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void manageEquipment() {
        GameDataManager dataManager = GameDataManager.getInstance();
        while (true) {
            System.out.println("\n--- Manage Equipment ---");
            System.out.println("1. List all equipment");
            System.out.println("2. Add new equipment");
            System.out.println("3. Update equipment");
            System.out.println("4. Delete equipment");
            System.out.println("5. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("\nEquipment List:");
                    for (Equipment e : dataManager.getEquipments().values()) {
                        System.out.println("ID: " + e.getEquipId() + ", Name: " + e.getEquipName() + 
                            ", Usage: " + e.getUsageCount() + ", Bonus ATK: " + e.getBonusATK());
                    }
                }
                case 2 -> {
                    System.out.print("Enter Equipment ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    int bonusATK = readInt("Enter Bonus ATK: ");
                    Equipment newEquip = new Equipment(id, name, 0, bonusATK);
                    dataManager.addEquipment(newEquip);
                    System.out.println("Equipment added successfully.");
                }
                case 3 -> {
                    System.out.print("Enter Equipment ID to update: ");
                    String id = scanner.nextLine();
                    Equipment e = dataManager.getEquipments().get(id);
                    if (e == null) {
                        System.out.println("Equipment not found.");
                        break;
                    }
                    System.out.print("New Name (leave empty to keep): ");
                    String newName = scanner.nextLine();
                    if (!newName.isEmpty()) e.setEquipName(newName);
                    System.out.print("New Bonus ATK (0 to keep): ");
                    String atkStr = scanner.nextLine();
                    if (!atkStr.isEmpty()) {
                        try {
                            e.setBonusATK(Integer.parseInt(atkStr));
                        } catch (NumberFormatException ex) {
                            System.out.println("Invalid ATK, keeping original.");
                        }
                    }
                    dataManager.updateEquipment(e);
                    System.out.println("Equipment updated.");
                }
                case 4 -> {
                    System.out.print("Enter Equipment ID to delete: ");
                    String id = scanner.nextLine();
                    dataManager.removeEquipment(id);
                    System.out.println("Equipment deleted.");
                }
                case 5 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void manageTeams() {
        GameDataManager dataManager = GameDataManager.getInstance();
        while (true) {
            System.out.println("\n--- Manage Teams ---");
            System.out.println("1. List all teams");
            System.out.println("2. Add new team");
            System.out.println("3. Delete team");
            System.out.println("4. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("\nTeam List:");
                    for (Team t : dataManager.getTeams().values()) {
                        System.out.println("ID: " + t.getTeamId() + ", Total matches: " + t.getTotalMatches() + ", Win rate: " + t.getWinRate());
                        System.out.print("  Members: ");
                        for (Player p : t.getMembers()) {
                            System.out.print(p.getName() + " ");
                        }
                        System.out.println();
                    }
                }
                case 2 -> {
                    System.out.print("Enter Team ID: ");
                    String id = scanner.nextLine();
                    int totalMatches = readIntInRange("Enter Total Matches (>= 0): ", 0, Integer.MAX_VALUE);
                    double winRate = readDoubleInRange("Enter Win Rate (0.0-1.0): ", 0.0, 1.0);
                    Team newTeam = new Team(id, new ArrayList<>(), totalMatches, winRate);
                    dataManager.addTeam(newTeam);
                    System.out.println("Team added successfully.");
                }
                case 3 -> {
                    System.out.print("Enter Team ID to delete: ");
                    String id = scanner.nextLine();
                    dataManager.removeTeam(id);
                    System.out.println("Team deleted.");
                }
                case 4 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void manageMatches() {
        GameDataManager dataManager = GameDataManager.getInstance();
        while (true) {
            System.out.println("\n--- Manage Match Records ---");
            System.out.println("1. List all matches");
            System.out.println("2. Delete match");
            System.out.println("3. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("\nMatch List:");
                    for (MatchRecord m : dataManager.getMatches().values()) {
                        System.out.println("Match " + m.getMatchId() + " on " + m.getDate() + " Result: " + m.getResult());
                        System.out.print("  Heroes picked: ");
                        for (Hero h : m.getHeroPicks().values()) {
                            System.out.print(h.getHeroName() + " ");
                        }
                        System.out.println();
                    }
                }
                case 2 -> {
                    System.out.print("Enter Match ID to delete: ");
                    String id = scanner.nextLine();
                    dataManager.removeMatch(id);
                    System.out.println("Match deleted.");
                }
                case 3 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ----- The following methods are for features (no changes needed) -----
    private void playerLookup() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        Player p = searchService.findPlayerByName(name);
        if (p == null) {
            System.out.println("Player not found.");
            return;
        }
        System.out.println("ID: " + p.getId() + ", Name: " + p.getName() + ", Level: " + p.getLevel() + ", WinRate: " + p.getWinRate());
        System.out.println("Owned heroes:");
        for (Hero h : p.getOwnedHeroes()) {
            System.out.println("  " + h.getHeroName() + " (" + h.getType().getDisplayName() + ")");
        }
    }

    private void teamOverview() {
        System.out.print("Enter team ID: ");
        String id = scanner.nextLine();
        Team t = searchService.findTeamByIdOrName(id);
        if (t == null) {
            System.out.println("Team not found.");
            return;
        }
        System.out.println("Team ID: " + t.getTeamId() + ", Total matches: " + t.getTotalMatches() + ", Win rate: " + t.getWinRate());
        System.out.println("Members:");
        for (Player p : t.getMembers()) {
            System.out.println("  " + p.getName() + " (Level " + p.getLevel() + ")");
        }
    }

    private void heroDetails() {
        System.out.print("Enter hero name: ");
        String name = scanner.nextLine();
        Hero h = searchService.findHeroByName(name);
        if (h == null) {
            System.out.println("Hero not found.");
            return;
        }
        System.out.println("Hero: " + h.getHeroName() + ", Type: " + h.getType().getDisplayName() + ", Base ATK: " + h.getBaseATK());
        System.out.println("Compatible equipment:");
        for (Equipment e : h.getCompatibleEquipment()) {
            System.out.println("  " + e.getEquipName());
        }
        System.out.println("\nPlayers who own this hero:");
        for (Player p : GameDataManager.getInstance().getPlayers().values()) {
            if (p.getOwnedHeroes().contains(h)) {
                System.out.println("  " + p.getName());
            }
        }
    }

    private void equipmentStats() {
        var list = rankingService.getEquipmentRankByUsage();
        System.out.println("Equipment rank by usage count:");
        for (Equipment e : list) {
            System.out.println(e.getEquipName() + " - usage: " + e.getUsageCount());
        }
    }

    private void matchHistory() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        Player p = searchService.findPlayerByName(name);
        if (p == null) {
            System.out.println("Player not found.");
            return;
        }
        var matches = searchService.getMatchHistory(p, 5);
        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("\nMatch history for " + p.getName() + ":");
            for (MatchRecord m : matches) {
                System.out.println("Match " + m.getMatchId() + " on " + m.getDate() + " Result: " + m.getResult());
            }
            
            // Calculate hero pick rate for this player
            Map<Hero, Integer> pickCounts = new HashMap<>();
            int totalMatches = matches.size();
            for (MatchRecord m : matches) {
                Hero hero = m.getHeroPicks().get(p);
                if (hero != null) {
                    pickCounts.put(hero, pickCounts.getOrDefault(hero, 0) + 1);
                }
            }
            
            System.out.println("\nHero pick rate for " + p.getName() + ":");
            for (Map.Entry<Hero, Integer> entry : pickCounts.entrySet()) {
                Hero hero = entry.getKey();
                int count = entry.getValue();
                double rate = (totalMatches > 0) ? ((double) count / totalMatches) * 100 : 0.0;
                System.out.println("  " + hero.getHeroName() + ": " + count + " times (" + String.format("%.1f", rate) + "%)");
            }
        }
    }

    private void showLeaderboard() {
        var top = rankingService.getLeaderboardByWinRate(10);
        System.out.println("Top 10 players by win rate:");
        int i = 1;
        for (Player p : top) {
            System.out.println((i++) + ". " + p.getName() + " - Win rate: " + p.getWinRate() + " (Level: " + p.getLevel() + ")");
        }
    }

    private void showHeroPickRateRanking() {
        var ranking = rankingService.getHeroPickRateRanking();
        var pickCounts = rankingService.getHeroPickCounts();
        System.out.println("\nHero Pick Rate Ranking:");
        int i = 1;
        for (var entry : ranking) {
            Hero hero = entry.getKey();
            double rate = entry.getValue();
            int count = pickCounts.getOrDefault(hero, 0);
            System.out.println((i++) + ". " + hero.getHeroName() + " - " + String.format("%.1f", rate) + "% (picked " + count + " times)");
        }
    }

    private void viewMyInfo(Player player) {
        System.out.println("\n--- My Information ---");
        System.out.println("ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Win Rate: " + player.getWinRate());
        System.out.println("Password: " + player.getPassword()); 
        System.out.print("\nDo you want to edit your information? (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("y")) {
            editPlayerInfo(player);
        }
    }

    private void editPlayerInfo(Player player) {
        System.out.println("\n--- Edit Information ---");
        System.out.println("What do you want to change?");
        System.out.println("1. Name");
        System.out.println("2. Password");
        System.out.println("3. Both");
        System.out.println("4. Cancel");
        int choice = readInt("Choice: ");
        switch (choice) {
            case 1 -> {
                System.out.print("Enter new name: ");
                String newName = scanner.nextLine();
                if (!newName.trim().isEmpty()) {
                    player.setName(newName);
                    System.out.println("Name updated.");
                }
            }
            case 2 -> {
                System.out.print("Enter new password: ");
                String newPwd = scanner.nextLine();
                if (!newPwd.trim().isEmpty()) {
                    player.setPassword(newPwd);
                    System.out.println("Password updated.");
                }
            }
            case 3 -> {
                System.out.print("Enter new name: ");
                String newName = scanner.nextLine();
                if (!newName.trim().isEmpty()) player.setName(newName);
                System.out.print("Enter new password: ");
                String newPwd = scanner.nextLine();
                if (!newPwd.trim().isEmpty()) player.setPassword(newPwd);
                System.out.println("Name and password updated.");
            }
            case 4 -> { return; }
            default -> System.out.println("Invalid choice.");
        }
        GameDataManager.getInstance().saveData();
        System.out.println("Changes saved.");
    }
}