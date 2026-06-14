package util;
import model.*;
import java.time.LocalDate;
import java.util.*;

public class DataInitializer {

    public static List<Hero> initHeroes() {
        List<Hero> heroes = new ArrayList<>();
        List<Equipment> empty = new ArrayList<>();
        heroes.add(new Hero("H01", "Li Bai", HeroType.ASSASSIN, 85, empty));
        heroes.add(new Hero("H02", "Zhuge Liang", HeroType.MAGE, 75, empty));
        heroes.add(new Hero("H03", "Lu Bu", HeroType.WARRIOR, 90, empty));
        heroes.add(new Hero("H04", "Hou Yi", HeroType.MARKSMAN, 70, empty));
        heroes.add(new Hero("H05", "Cheng Yaojin", HeroType.TANK, 60, empty));
        heroes.add(new Hero("H06", "Cai Wenji", HeroType.SUPPORT, 50, empty));
        heroes.add(new Hero("H07", "Han Xin", HeroType.ASSASSIN, 88, empty));
        heroes.add(new Hero("H08", "Xiao Qiao", HeroType.MAGE, 72, empty));
        heroes.add(new Hero("H09", "Xiahou Dun", HeroType.WARRIOR, 82, empty));
        heroes.add(new Hero("H10", "Sun Shangxiang", HeroType.MARKSMAN, 78, empty));
        heroes.add(new Hero("H11", "Lian Po", HeroType.TANK, 55, empty));
        heroes.add(new Hero("H12", "Da Qiao", HeroType.SUPPORT, 48, empty));
        heroes.add(new Hero("H13", "Hua Mulan", HeroType.ASSASSIN, 86, empty));
        heroes.add(new Hero("H14", "Zhou Yu", HeroType.MAGE, 74, empty));
        heroes.add(new Hero("H15", "Xiang Yu", HeroType.WARRIOR, 80, empty));
        return heroes;
    }

 public static List<Equipment> initEquipment() {
    List<Equipment> list = new ArrayList<>();
    Random rand = new Random();  
    
    list.add(new Equipment("E01", "Broken Army", rand.nextInt(100) + 1, 100));
    list.add(new Equipment("E02", "Endless Blade", rand.nextInt(100) + 1, 80));
    list.add(new Equipment("E03", "Trinity Force", rand.nextInt(100) + 1, 70));
    list.add(new Equipment("E04", "Shadow Axe", rand.nextInt(100) + 1, 65));
    list.add(new Equipment("E05", "Mace of Annihilation", rand.nextInt(100) + 1, 60));
    list.add(new Equipment("E06", "Vampire Blade", rand.nextInt(100) + 1, 50));
    list.add(new Equipment("E07", "Lightning Dagger", rand.nextInt(100) + 1, 45));
    list.add(new Equipment("E08", "Shadow Blade", rand.nextInt(100) + 1, 45));
    list.add(new Equipment("E09", "Endless Pain", rand.nextInt(100) + 1, 55));
    list.add(new Equipment("E10", "Cursed Blade", rand.nextInt(100) + 1, 40));
    list.add(new Equipment("E11", "Icebound Gauntlet", rand.nextInt(100) + 1, 35));
    list.add(new Equipment("E12", "Frost Storm", rand.nextInt(100) + 1, 30));
    list.add(new Equipment("E13", "Witch's Cloak", rand.nextInt(100) + 1, 30));
    list.add(new Equipment("E14", "Ominous Omen", rand.nextInt(100) + 1, 30));
    list.add(new Equipment("E15", "Overlord's Armor", rand.nextInt(100) + 1, 25));
    list.add(new Equipment("E16", "Guardian's Shelter", rand.nextInt(100) + 1, 20));
    list.add(new Equipment("E17", "Lotus Cloak", rand.nextInt(100) + 1, 30));
    list.add(new Equipment("E18", "Thornmail", rand.nextInt(100) + 1, 35));
    list.add(new Equipment("E19", "Raging Armor", rand.nextInt(100) + 1, 40));
    list.add(new Equipment("E20", "Pure Sky", rand.nextInt(100) + 1, 45));
    
    return list;
}

    public static List<Player> initPlayers(List<Hero> heroes) {
        List<Player> players = new ArrayList<>();
        players.add(new Player("P01", "Meng Lei", "pwd1", "Player", 30, 0.75, heroes.subList(0, 3)));
        players.add(new Player("P02", "Lao Shuai", "pwd2", "Player", 28, 0.68, heroes.subList(2, 5)));
        players.add(new Player("P03", "Yi Nuo", "pwd3", "Player", 29, 0.72, heroes.subList(1, 4)));
        players.add(new Player("P04", "Wu Hen", "pwd4", "Player", 27, 0.65, heroes.subList(3, 6)));
        players.add(new Player("P05", "A Tai", "pwd5", "Player", 26, 0.60, heroes.subList(4, 7)));
        players.add(new Player("P06", "Mao Shen", "pwd6", "Player", 30, 0.80, heroes.subList(5, 8)));
        players.add(new Player("P07", "Fei Niu", "pwd7", "Player", 30, 0.85, heroes.subList(6, 9)));
        players.add(new Player("P08", "Ci Tong", "pwd8", "Player", 28, 0.70, heroes.subList(7, 10)));
        players.add(new Player("P09", "Wei Zhuang", "pwd9", "Player", 25, 0.55, heroes.subList(8, 11)));
        players.add(new Player("P10", "Xing Chen", "pwd10", "Player", 24, 0.52, heroes.subList(9, 12)));
        return players;
    }

    public static List<Team> initTeams(List<Player> players) {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("T01", players.subList(0, 3), 20, 0.60));
        teams.add(new Team("T02", players.subList(3, 6), 18, 0.55));
        teams.add(new Team("T03", players.subList(6, 9), 22, 0.65));
        return teams;
    }

    public static List<MatchRecord> initMatches(List<Team> teams, List<Player> players, List<Hero> heroes) {
        List<MatchRecord> matches = new ArrayList<>();
        Map<Player, Hero> picks1 = new HashMap<>();
        picks1.put(players.get(0), heroes.get(0));
        picks1.put(players.get(1), heroes.get(1));
        matches.add(new MatchRecord("M01", teams.get(0), teams.get(1), LocalDate.of(2026, 5, 1), MatchResult.WIN, picks1));

        Map<Player, Hero> picks2 = new HashMap<>();
        picks2.put(players.get(3), heroes.get(2));
        picks2.put(players.get(4), heroes.get(3));
        matches.add(new MatchRecord("M02", teams.get(1), teams.get(2), LocalDate.of(2026, 5, 2), MatchResult.LOSS, picks2));

        Map<Player, Hero> picks3 = new HashMap<>();
        picks3.put(players.get(6), heroes.get(4));
        picks3.put(players.get(7), heroes.get(5));
        matches.add(new MatchRecord("M03", teams.get(2), teams.get(0), LocalDate.of(2026, 5, 3), MatchResult.WIN, picks3));

        for (int i = 4; i <= 10; i++) {
            Map<Player, Hero> picks = new HashMap<>();
            picks.put(players.get(i % players.size()), heroes.get(i % heroes.size()));
            matches.add(new MatchRecord("M0" + i, teams.get(i % teams.size()), teams.get((i+1) % teams.size()),
                    LocalDate.of(2026, 5, i), MatchResult.WIN, picks));
        }
        return matches;
    }
}