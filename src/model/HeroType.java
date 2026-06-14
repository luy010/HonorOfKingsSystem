package model;

public enum HeroType {
    WARRIOR("Warrior"),
    MAGE("Mage"),
    ASSASSIN("Assassin"),
    MARKSMAN("Marksman"),
    TANK("Tank"),
    SUPPORT("Support");

    private String displayName;

    private HeroType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
