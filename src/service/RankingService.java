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
                .sorted((p1, p2) -> Double.compare(p2.getWinRate(), p1.getWinRate()))
                .limit(topN)
                .collect(Collectors.toList());
    }

    public List<Equipment> getEquipmentRankByUsage() {
        return dataManager.getEquipments().values().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getUsageCount(), e1.getUsageCount()))
                .collect(Collectors.toList());
    }
}