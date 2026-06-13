package model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String teamId;
    private List<Player> members;
    private int totalMatches;
    private double winRate;

    public Team(String teamId, List<Player> members, int totalMatches, double winRate) {
        this.teamId = teamId;
        this.members = members != null ? members : new ArrayList<>();
        this.totalMatches = totalMatches;
        this.winRate = winRate;
    }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }
    public List<Player> getMembers() { return members; }
    public void setMembers(List<Player> members) { this.members = members; }
    public int getTotalMatches() { return totalMatches; }
    public void setTotalMatches(int totalMatches) { this.totalMatches = totalMatches; }
    public double getWinRate() { return winRate; }
    public void setWinRate(double winRate) { this.winRate = winRate; }

    public void addPlayer(Player p) {
        if (members == null) members = new ArrayList<>();
        members.add(p);
    }

    public void removePlayer(Player p) {
        if (members != null) members.remove(p);
    }
}