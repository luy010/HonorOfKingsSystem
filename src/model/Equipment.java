package model;

public class Equipment implements Printable {
    private String equipId;
    private String equipName;
    private int usageCount;
    private int bonusATK;

    public Equipment(String equipId, String equipName, int usageCount, int bonusATK) {
        this.equipId = equipId;
        this.equipName = equipName;
        this.usageCount = usageCount;
        this.bonusATK = bonusATK;
    }

    public String getEquipId() { return equipId; }
    public void setEquipId(String equipId) { this.equipId = equipId; }
    public String getEquipName() { return equipName; }
    public void setEquipName(String equipName) { this.equipName = equipName; }
    public int getUsageCount() { return usageCount; }
    public void setUsageCount(int usageCount) { this.usageCount = usageCount; }
    public int getBonusATK() { return bonusATK; }
    public void setBonusATK(int bonusATK) { this.bonusATK = bonusATK; }

    @Override
    public String getPrintableString() {
        return String.format("[%s] %s - ATK: +%d, Usage: %d", equipId, equipName, bonusATK, usageCount);
    }
}