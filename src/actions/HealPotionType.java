package actions;

public enum HealPotionType {
    SMALL(10, 5),
    MEDIUM(25, 10),
    LARGE(50, 20);

    private final int potionVolume;
    private final int manaCost;

    HealPotionType(int potionVolume, int manaCost) {
        this.potionVolume = potionVolume;
        this.manaCost = manaCost;
    }

    public int getPotionVolume() {
        return potionVolume;
    }

    public int getManaCost() {
        return manaCost;
    }
}
