package model;

import java.util.List;

public class Player extends Person {
    private int level;
    private double winRate;
    private List<Hero> ownedHeroes;

    public Player(String id, String name, String password, String role, int level, double winRate, List<Hero> ownedHeroes) {
        super(id, name, password, role);
        this.level = level;
        this.winRate = winRate;
        this.ownedHeroes = ownedHeroes;
    }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    public double getWinRate() { return winRate; }
    public void setWinRate(double winRate) { this.winRate = winRate; }
    public List<Hero> getOwnedHeroes() { return ownedHeroes; }
    public void setOwnedHeroes(List<Hero> ownedHeroes) { this.ownedHeroes = ownedHeroes; }

    @Override
    public boolean login(String inputPassword) {
        return this.getPassword().equals(inputPassword);
    }
}