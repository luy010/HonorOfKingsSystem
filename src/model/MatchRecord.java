package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class MatchRecord {
    private String matchId;
    private Team teamA;
    private Team teamB;
    private LocalDate date;
    private MatchResult result;
    private Map<Player, Hero> heroPicks;

    public MatchRecord(String matchId, Team teamA, Team teamB, LocalDate date, MatchResult result, Map<Player, Hero> heroPicks) {
        this.matchId = matchId;
        this.teamA = teamA;
        this.teamB = teamB;
        this.date = date;
        this.result = result;
        this.heroPicks = heroPicks != null ? heroPicks : new HashMap<>();
    }

    public String getMatchId() { return matchId; }
    public void setMatchId(String matchId) { this.matchId = matchId; }
    public Team getTeamA() { return teamA; }
    public void setTeamA(Team teamA) { this.teamA = teamA; }
    public Team getTeamB() { return teamB; }
    public void setTeamB(Team teamB) { this.teamB = teamB; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public MatchResult getResult() { return result; }
    public void setResult(MatchResult result) { this.result = result; }
    public Map<Player, Hero> getHeroPicks() { return heroPicks; }
    public void setHeroPicks(Map<Player, Hero> heroPicks) { this.heroPicks = heroPicks; }
}