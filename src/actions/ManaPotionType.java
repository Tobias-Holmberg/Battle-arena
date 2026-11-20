package actions;

public enum ManaPotionType {

    SMALL(5);

    private final int potionVolume;

    ManaPotionType(int potionVolume) {
        this.potionVolume = potionVolume;
    }

    public int getPotionVolume() {
        return potionVolume;
    }
}
