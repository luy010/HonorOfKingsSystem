package service;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

public class RankingService {
    private GameDataManager dataManager;

    public RankingService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public List<Player> getLeaderboardByWinRate(int topN) {
        return dataManager.getPlayers().values().stream()
                .sorted((p1, p2) -> {
                    int winRateCompare = Double.compare(p2.getWinRate(), p1.getWinRate());
                    if (winRateCompare != 0) {
                        return winRateCompare;
                    }
                    return Integer.compare(p2.getLevel(), p1.getLevel());
                })
                .limit(topN)
                .collect(Collectors.toList());
    }

    public List<Equipment> getEquipmentRankByUsage() {
        return dataManager.getEquipments().values().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getUsageCount(), e1.getUsageCount()))
                .collect(Collectors.toList());
    }

    public Map<Hero, Integer> getHeroPickCounts() {
        Map<Hero, Integer> pickCounts = new HashMap<>();
        for (MatchRecord match : dataManager.getMatches().values()) {
            for (Hero hero : match.getHeroPicks().values()) {
                pickCounts.put(hero, pickCounts.getOrDefault(hero, 0) + 1);
            }
        }
        return pickCounts;
    }

    public List<Map.Entry<Hero, Double>> getHeroPickRateRanking() {
        int totalMatches = dataManager.getMatches().size();
        Map<Hero, Integer> pickCounts = getHeroPickCounts();
        
        return pickCounts.entrySet().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()))
                .map(e -> {
                    double rate = totalMatches > 0 ? (double) e.getValue() / totalMatches * 100 : 0.0;
                    return new AbstractMap.SimpleEntry<>(e.getKey(), rate);
                })
                .collect(Collectors.toList());
    }
}