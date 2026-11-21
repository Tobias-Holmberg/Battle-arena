package actions;

public enum ManaPotionType {

    // Ska vi ha 1 eller flera
    SMALL(5, 5),
    MEDIUM(10, 3),
    LARGE(15, 2);

    private final int potionVolume; //amount of mana restored
    private int amountPotions;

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
