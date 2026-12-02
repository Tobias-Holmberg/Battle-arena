package actions;

public enum HealPotionType {
    SMALL(5, 3),
    MEDIUM(10, 5),
    LARGE(20, 8);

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
