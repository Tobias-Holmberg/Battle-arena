package actions;

public enum ManaPotionType {

    SMALL(5, 5),
    MEDIUM(10, 3),
    LARGE(15, 2);

    private final int potionVolume; //amount of mana restored
    private final int amountPotions;

    ManaPotionType(int potionVolume, int amountPotions) {
        this.potionVolume = potionVolume;
        this.amountPotions = amountPotions;
    }

    public int getAmountPotions() {
        return amountPotions;
    }

    public int getPotionVolume() {
        return potionVolume;
    }
}
