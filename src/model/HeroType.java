package model;

public enum HeroType {
    WARRIOR("战士"),
    MAGE("法师"),
    ASSASSIN("刺客"),
    MARKSMAN("射手"),
    TANK("坦克"),
    SUPPORT("辅助");

    private String displayName;

    private HeroType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
