package service;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

public class SearchService {
    private GameDataManager dataManager;

    public SearchService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Player findPlayerByName(String name) {
        return dataManager.getPlayers().values().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public Team findTeamByIdOrName(String idOrName) {
        Team byId = dataManager.getTeams().get(idOrName);
        if (byId != null) return byId;
        return dataManager.getTeams().values().stream()
                .filter(t -> t.getTeamId().equalsIgnoreCase(idOrName))
                .findFirst()
                .orElse(null);
    }

    public Hero findHeroByName(String name) {
        return dataManager.getHeroes().values().stream()
                .filter(h -> h.getHeroName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<MatchRecord> getMatchHistory(Player player, int limit) {
        return dataManager.getMatches().values().stream()
                .filter(m -> m.getTeamA().getMembers().contains(player) || m.getTeamB().getMembers().contains(player))
                .sorted(Comparator.comparing(MatchRecord::getDate).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    public List<MatchRecord> getMatchHistory(Team team, int limit) {
        return dataManager.getMatches().values().stream()
                .filter(m -> m.getTeamA().equals(team) || m.getTeamB().equals(team))
                .sorted(Comparator.comparing(MatchRecord::getDate).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
}
