package model;

import java.util.ArrayList;
import java.util.List;

public class Hero implements Printable {
    private String heroId;
    private String heroName;
    private HeroType type;
    private int baseATK;
    private List<Equipment> compatibleEquipment;

    public Hero(String heroId, String heroName, HeroType type, int baseATK, List<Equipment> compatibleEquipment) {
        this.heroId = heroId;
        this.heroName = heroName;
        this.type = type;
        this.baseATK = baseATK;
        this.compatibleEquipment = compatibleEquipment != null ? compatibleEquipment : new ArrayList<>();
    }

    public String getHeroId() { return heroId; }
    public void setHeroId(String heroId) { this.heroId = heroId; }
    public String getHeroName() { return heroName; }
    public void setHeroName(String heroName) { this.heroName = heroName; }
    public HeroType getType() { return type; }
    public void setType(HeroType type) { this.type = type; }
    public int getBaseATK() { return baseATK; }
    public void setBaseATK(int baseATK) { this.baseATK = baseATK; }
    public List<Equipment> getCompatibleEquipment() { return compatibleEquipment; }
    public void setCompatibleEquipment(List<Equipment> compatibleEquipment) { this.compatibleEquipment = compatibleEquipment; }

    @Override
    public String getPrintableString() {
        return String.format("[%s] %s (%s) - ATK: %d", heroId, heroName, type.getDisplayName(), baseATK);
    }
}
