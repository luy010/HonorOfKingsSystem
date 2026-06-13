package service;

import model.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class FileStorageService {
    private static final String DATA_DIR = "data/";
    // Entity files
    private static final String PLAYERS_FILE = DATA_DIR + "players.csv";
    private static final String ADMINS_FILE = DATA_DIR + "admins.csv";
    private static final String HEROES_FILE = DATA_DIR + "heroes.csv";
    private static final String EQUIPMENT_FILE = DATA_DIR + "equipment.csv";
    private static final String TEAMS_FILE = DATA_DIR + "teams.csv";
    private static final String MATCHES_FILE = DATA_DIR + "matches.csv";
    // Relationship files
    private static final String PLAYER_HEROES_FILE = DATA_DIR + "player_heroes.csv";
    private static final String TEAM_MEMBERS_FILE = DATA_DIR + "team_members.csv";
    private static final String MATCH_PICKS_FILE = DATA_DIR + "match_picks.csv";
    private static final String HERO_EQUIPMENT_FILE = DATA_DIR + "hero_equipment.csv";

    // ==================== Public API ====================
    public void saveAllData(GameDataManager data) throws IOException {
        Files.createDirectories(Paths.get(DATA_DIR));
        savePlayers(data.getPlayers());
        saveAdmins(data.getAdmins());
        saveHeroes(data.getHeroes());
        saveEquipment(data.getEquipments());
        saveTeams(data.getTeams());
        saveMatches(data.getMatches());
        savePlayerHeroes(data.getPlayers());
        saveTeamMembers(data.getTeams());
        saveMatchPicks(data.getMatches());
        saveHeroEquipment(data.getHeroes());
    }

    public boolean loadAllData(GameDataManager data) {
        try {
            if (!Files.exists(Paths.get(PLAYERS_FILE))) return false;
            loadPlayers(data);
            loadAdmins(data);
            loadHeroes(data);
            loadEquipment(data);
            loadTeams(data);
            loadMatches(data);
            loadPlayerHeroes(data);
            loadTeamMembers(data);
            loadMatchPicks(data);
            loadHeroEquipment(data);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== Save methods ====================
    private void savePlayers(Map<String, Player> players) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(PLAYERS_FILE)))) {
            pw.println("id,name,password,role,level,winRate");
            for (Player p : players.values()) {
                pw.printf("%s,%s,%s,%s,%d,%.2f%n",
                        p.getId(), p.getName(), p.getPassword(), p.getRole(),
                        p.getLevel(), p.getWinRate());
            }
        }
    }

    private void saveAdmins(Map<String, Admin> admins) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(ADMINS_FILE)))) {
            pw.println("id,name,password,role");
            for (Admin a : admins.values()) {
                pw.printf("%s,%s,%s,%s%n", a.getId(), a.getName(), a.getPassword(), a.getRole());
            }
        }
    }

    private void saveHeroes(Map<String, Hero> heroes) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(HEROES_FILE)))) {
            pw.println("heroId,heroName,type,baseATK");
            for (Hero h : heroes.values()) {
                pw.printf("%s,%s,%s,%d%n", h.getHeroId(), h.getHeroName(), h.getType().name(), h.getBaseATK());
            }
        }
    }

    private void saveEquipment(Map<String, Equipment> equipments) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(EQUIPMENT_FILE)))) {
            pw.println("equipId,equipName,usageCount,bonusATK");
            for (Equipment e : equipments.values()) {
                pw.printf("%s,%s,%d,%d%n", e.getEquipId(), e.getEquipName(), e.getUsageCount(), e.getBonusATK());
            }
        }
    }

    private void saveTeams(Map<String, Team> teams) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(TEAMS_FILE)))) {
            pw.println("teamId,totalMatches,winRate");
            for (Team t : teams.values()) {
                pw.printf("%s,%d,%.2f%n", t.getTeamId(), t.getTotalMatches(), t.getWinRate());
            }
        }
    }

    private void saveMatches(Map<String, MatchRecord> matches) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(MATCHES_FILE)))) {
            pw.println("matchId,teamAId,teamBId,date,result");
            for (MatchRecord m : matches.values()) {
                pw.printf("%s,%s,%s,%s,%s%n",
                        m.getMatchId(),
                        m.getTeamA().getTeamId(),
                        m.getTeamB().getTeamId(),
                        m.getDate().toString(),
                        m.getResult().name());
            }
        }
    }

    private void savePlayerHeroes(Map<String, Player> players) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(PLAYER_HEROES_FILE)))) {
            pw.println("playerId,heroId");
            for (Player p : players.values()) {
                for (Hero h : p.getOwnedHeroes()) {
                    pw.printf("%s,%s%n", p.getId(), h.getHeroId());
                }
            }
        }
    }

    private void saveTeamMembers(Map<String, Team> teams) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(TEAM_MEMBERS_FILE)))) {
            pw.println("teamId,playerId");
            for (Team t : teams.values()) {
                for (Player p : t.getMembers()) {
                    pw.printf("%s,%s%n", t.getTeamId(), p.getId());
                }
            }
        }
    }

    private void saveMatchPicks(Map<String, MatchRecord> matches) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(MATCH_PICKS_FILE)))) {
            pw.println("matchId,playerId,heroId");
            for (MatchRecord m : matches.values()) {
                for (Map.Entry<Player, Hero> entry : m.getHeroPicks().entrySet()) {
                    pw.printf("%s,%s,%s%n", m.getMatchId(), entry.getKey().getId(), entry.getValue().getHeroId());
                }
            }
        }
    }

    private void saveHeroEquipment(Map<String, Hero> heroes) throws IOException {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(HERO_EQUIPMENT_FILE)))) {
            pw.println("heroId,equipId");
            for (Hero h : heroes.values()) {
                for (Equipment e : h.getCompatibleEquipment()) {
                    pw.printf("%s,%s%n", h.getHeroId(), e.getEquipId());
                }
            }
        }
    }

    // ==================== Load methods ====================
    private void loadPlayers(GameDataManager data) throws IOException {
        Map<String, Player> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(PLAYERS_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            String id = parts[0], name = parts[1], pwd = parts[2], role = parts[3];
            int level = Integer.parseInt(parts[4]);
            double winRate = Double.parseDouble(parts[5]);
            Player p = new Player(id, name, pwd, role, level, winRate, new ArrayList<>());
            map.put(id, p);
        }
        data.setPlayers(map);
    }

    private void loadAdmins(GameDataManager data) throws IOException {
        Map<String, Admin> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(ADMINS_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            Admin a = new Admin(parts[0], parts[1], parts[2], parts[3]);
            map.put(parts[0], a);
        }
        data.setAdmins(map);
    }

    private void loadHeroes(GameDataManager data) throws IOException {
        Map<String, Hero> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(HEROES_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            HeroType type = HeroType.valueOf(parts[2]);
            Hero h = new Hero(parts[0], parts[1], type, Integer.parseInt(parts[3]), new ArrayList<>());
            map.put(parts[0], h);
        }
        data.setHeroes(map);
    }

    private void loadEquipment(GameDataManager data) throws IOException {
        Map<String, Equipment> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(EQUIPMENT_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            Equipment e = new Equipment(parts[0], parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
            map.put(parts[0], e);
        }
        data.setEquipments(map);
    }

    private void loadTeams(GameDataManager data) throws IOException {
        Map<String, Team> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(TEAMS_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            Team t = new Team(parts[0], new ArrayList<>(), Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));
            map.put(parts[0], t);
        }
        data.setTeams(map);
    }

    private void loadMatches(GameDataManager data) throws IOException {
        Map<String, MatchRecord> map = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(MATCHES_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            Team teamA = data.getTeams().get(parts[1]);
            Team teamB = data.getTeams().get(parts[2]);
            LocalDate date = LocalDate.parse(parts[3]);
            MatchResult result = MatchResult.valueOf(parts[4]);
            MatchRecord m = new MatchRecord(parts[0], teamA, teamB, date, result, new HashMap<>());
            map.put(parts[0], m);
        }
        data.setMatches(map);
    }

    private void loadPlayerHeroes(GameDataManager data) throws IOException {
        Map<String, List<Hero>> playerHeroes = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(PLAYER_HEROES_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            String playerId = parts[0];
            Hero hero = data.getHeroes().get(parts[1]);
            playerHeroes.computeIfAbsent(playerId, k -> new ArrayList<>()).add(hero);
        }
        for (Player p : data.getPlayers().values()) {
            List<Hero> heroes = playerHeroes.getOrDefault(p.getId(), new ArrayList<>());
            p.setOwnedHeroes(heroes);
        }
    }

    private void loadTeamMembers(GameDataManager data) throws IOException {
        Map<String, List<Player>> teamMembers = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(TEAM_MEMBERS_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            String teamId = parts[0];
            Player player = data.getPlayers().get(parts[1]);
            teamMembers.computeIfAbsent(teamId, k -> new ArrayList<>()).add(player);
        }
        for (Team t : data.getTeams().values()) {
            List<Player> members = teamMembers.getOrDefault(t.getTeamId(), new ArrayList<>());
            t.setMembers(members);
        }
    }

    private void loadMatchPicks(GameDataManager data) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(MATCH_PICKS_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            String matchId = parts[0];
            Player player = data.getPlayers().get(parts[1]);
            Hero hero = data.getHeroes().get(parts[2]);
            MatchRecord match = data.getMatches().get(matchId);
            if (match != null) {
                match.getHeroPicks().put(player, hero);
            }
        }
    }

    private void loadHeroEquipment(GameDataManager data) throws IOException {
        Map<String, List<Equipment>> heroEquipment = new HashMap<>();
        List<String> lines = Files.readAllLines(Paths.get(HERO_EQUIPMENT_FILE));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            String heroId = parts[0];
            Equipment eq = data.getEquipments().get(parts[1]);
            heroEquipment.computeIfAbsent(heroId, k -> new ArrayList<>()).add(eq);
        }
        for (Hero h : data.getHeroes().values()) {
            List<Equipment> equips = heroEquipment.getOrDefault(h.getHeroId(), new ArrayList<>());
            h.setCompatibleEquipment(equips);
        }
    }
}