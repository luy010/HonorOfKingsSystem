package service;

import model.*;
import util.DataInitializer;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
public class GameDataManager {
    private static GameDataManager instance;
    private Map<String, Player> players;
    private Map<String, Admin> admins;
    private Map<String, Hero> heroes;
    private Map<String, Equipment> equipments;
    private Map<String, Team> teams;
    private Map<String, MatchRecord> matches;
    private Player currentPlayer;
    private Admin currentAdmin;

    private GameDataManager() {
        players = new HashMap<>();
        admins = new HashMap<>();
        heroes = new HashMap<>();
        equipments = new HashMap<>();
        teams = new HashMap<>();
        matches = new HashMap<>();
    }

    public static GameDataManager getInstance() {
        if (instance == null) {
            instance = new GameDataManager();
        }
        return instance;
    }

    // ===== Setter methods for loading (used by FileStorageService) =====
    public void setPlayers(Map<String, Player> players) { this.players = players; }
    public void setAdmins(Map<String, Admin> admins) { this.admins = admins; }
    public void setHeroes(Map<String, Hero> heroes) { this.heroes = heroes; }
    public void setEquipments(Map<String, Equipment> equipments) { this.equipments = equipments; }
    public void setTeams(Map<String, Team> teams) { this.teams = teams; }
    public void setMatches(Map<String, MatchRecord> matches) { this.matches = matches; }

    // ===== Getters =====
    public Map<String, Player> getPlayers() { return players; }
    public Map<String, Admin> getAdmins() { return admins; }
    public Map<String, Hero> getHeroes() { return heroes; }
    public Map<String, Equipment> getEquipments() { return equipments; }
    public Map<String, Team> getTeams() { return teams; }
    public Map<String, MatchRecord> getMatches() { return matches; }

    public Player getCurrentPlayer() { return currentPlayer; }
    public void setCurrentPlayer(Player p) { this.currentPlayer = p; }
    public Admin getCurrentAdmin() { return currentAdmin; }
    public void setCurrentAdmin(Admin a) { this.currentAdmin = a; }

    // ===== Initialize with file persistence =====
    public void initData() {
        FileStorageService storage = new FileStorageService();
        if (storage.loadAllData(this)) {
            System.out.println("Data loaded from CSV files.");
            calculateEquipmentUsage(); // Recalculate equipment usage after loading data
            saveData(); // Save updated equipment usage
        } else {
            System.out.println("No saved data found. Initializing with default dataset...");
            // Use DataInitializer
            List<Hero> heroList = DataInitializer.initHeroes();
            for (Hero h : heroList) heroes.put(h.getHeroId(), h);
            List<Equipment> equipList = DataInitializer.initEquipment();
            for (Equipment e : equipList) equipments.put(e.getEquipId(), e);
            List<Player> playerList = DataInitializer.initPlayers(heroList);
            for (Player p : playerList) players.put(p.getId(), p);
            admins.put("admin", new Admin("admin", "Administrator", "admin123", "Admin"));
            List<Team> teamList = DataInitializer.initTeams(playerList);
            for (Team t : teamList) teams.put(t.getTeamId(), t);
            List<MatchRecord> matchList = DataInitializer.initMatches(teamList, playerList, heroList);
            for (MatchRecord m : matchList) matches.put(m.getMatchId(), m);
            // After adding heroes to map, assign some compatible equipment
            List<Equipment> allEquips = new ArrayList<>(equipments.values());
            List<Hero> allHeroes = new ArrayList<>(heroes.values());
            if (!allEquips.isEmpty()) {
                for (int i = 0; i < allHeroes.size(); i++) {
                    Hero hero = allHeroes.get(i);
                    // Assign different equipment combinations to each hero, use circular index
                    List<Equipment> assigned = new ArrayList<>();
                    int startIndex = i * 2 % allEquips.size();
                    int endIndex = (startIndex + 2) % allEquips.size();
                    if (startIndex < endIndex) {
                        assigned.addAll(allEquips.subList(startIndex, endIndex));
                    } else {
                        assigned.addAll(allEquips.subList(startIndex, allEquips.size()));
                        assigned.addAll(allEquips.subList(0, endIndex));
                    }
                    hero.setCompatibleEquipment(assigned);
                }
            }
            calculateEquipmentUsage(); // Calculate equipment usage
            // Save the initial data to files
            try {
                storage.saveAllData(this);
                System.out.println("Default data saved to CSV files.");
            } catch (Exception e) {
                System.err.println("Failed to save initial data: " + e.getMessage());
            }
        }
    }

    public void saveData() {
        try {
            new FileStorageService().saveAllData(this);
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }
        // ========== Player CRUD ==========
    public void addPlayer(Player p) { 
        players.put(p.getId(), p); 
        saveData();   // Auto save to CSV after each add
    }
    public void removePlayer(String id) { 
        players.remove(id); 
        saveData(); 
    }
    public void updatePlayer(Player p) { 
        players.put(p.getId(), p); 
        saveData(); 
    }

    // ========== Hero CRUD ==========
    public void addHero(Hero h) { 
        heroes.put(h.getHeroId(), h); 
        saveData(); 
    }
    public void removeHero(String heroId) { 
        heroes.remove(heroId); 
        saveData(); 
    }
    public void updateHero(Hero h) { 
        heroes.put(h.getHeroId(), h); 
        saveData(); 
    }

    // ========== Equipment CRUD ==========
    public void addEquipment(Equipment e) { 
        equipments.put(e.getEquipId(), e); 
        saveData(); 
    }
    public void removeEquipment(String equipId) { 
        equipments.remove(equipId); 
        saveData(); 
    }
    public void updateEquipment(Equipment e) { 
        equipments.put(e.getEquipId(), e); 
        saveData(); 
    }

    // ========== Team CRUD ==========
    public void addTeam(Team t) { 
        teams.put(t.getTeamId(), t); 
        saveData(); 
    }
    public void removeTeam(String teamId) { 
        teams.remove(teamId); 
        saveData(); 
    }
    public void updateTeam(Team t) { 
        teams.put(t.getTeamId(), t); 
        saveData(); 
    }

    // ========== MatchRecord CRUD ==========
    public void addMatch(MatchRecord m) { 
        matches.put(m.getMatchId(), m); 
        saveData(); 
    }
    public void removeMatch(String matchId) { 
        matches.remove(matchId); 
        saveData(); 
    }
    public void updateMatch(MatchRecord m) { 
        matches.put(m.getMatchId(), m); 
        saveData(); 
    }

    // Calculate equipment usage count
    public void calculateEquipmentUsage() {
        // First reset all equipment usage counts to 0
        for (Equipment e : equipments.values()) {
            e.setUsageCount(0);
        }
        
        // Iterate all matches, count hero appearances
        for (MatchRecord match : matches.values()) {
            for (Hero hero : match.getHeroPicks().values()) {
                // For each hero appearance, increment usage count of all compatible equipment by 1
                for (Equipment e : hero.getCompatibleEquipment()) {
                    e.setUsageCount(e.getUsageCount() + 1);
                }
            }
        }
    }
}