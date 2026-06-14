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
        System.out.println("7. Data Management");
        System.out.println("8. Logout");
        int choice = readInt("Choice: ");
        switch (choice) {
            case 1 -> playerLookup();
            case 2 -> teamOverview();
            case 3 -> heroDetails();
            case 4 -> equipmentStats();
            case 5 -> matchHistory();
            case 6 -> showLeaderboard();
            case 7 -> showDataManagementMenu();
            case 8 -> authService.logout();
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
        System.out.println("8. Logout");
        int choice = readInt("Choice: ");
        switch (choice) {
            case 1 -> viewMyInfo(player);
            case 2 -> playerLookup();
            case 3 -> teamOverview();
            case 4 -> heroDetails();
            case 5 -> equipmentStats();
            case 6 -> matchHistory();
            case 7 -> showLeaderboard();
            case 8 -> authService.logout();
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
                    int level = readInt("Enter Level (1-30): ");
                    double wr = readDouble("Enter Win Rate (0.0-1.0): ");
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
        System.out.println("Manage Heroes - coming soon.");
    }
    private void manageEquipment() {
        System.out.println("Manage Equipment - coming soon.");
    }
    private void manageTeams() {
        System.out.println("Manage Teams - coming soon.");
    }
    private void manageMatches() {
        System.out.println("Manage Match Records - coming soon.");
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
            for (MatchRecord m : matches) {
                System.out.println("Match " + m.getMatchId() + " on " + m.getDate() + " Result: " + m.getResult());
            }
        }
    }

    private void showLeaderboard() {
        var top = rankingService.getLeaderboardByWinRate(10);
        System.out.println("Top 10 players by win rate:");
        int i = 1;
        for (Player p : top) {
            System.out.println((i++) + ". " + p.getName() + " - Win rate: " + p.getWinRate());
        }
    }

    private void viewMyInfo(Player player) {
        System.out.println("\n--- My Information ---");
        System.out.println("ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Win Rate: " + player.getWinRate());
        System.out.println("Password: " + player.getPassword()); 
        System.out.println("\nDo you want to edit your information? (y/n): ");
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
        System.out.print("Choice: ");
        int choice = Integer.parseInt(scanner.nextLine());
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
        // After editing, save changes to file
        GameDataManager.getInstance().saveData();
        System.out.println("Changes saved.");
    }
}