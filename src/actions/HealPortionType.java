package actions;

public enum HealPortionType {
    SMALL (10, 5),
    MEDIUM (25, 10),
    LARGE (50, 20);

    private int portionVolume;
    private int manaCost;
    HealPortionType(int portionVolume, int manaCost){
        this.portionVolume = portionVolume;
        this.manaCost = manaCost;
    }

    public int getPortionVolume() {
        return portionVolume;
    }

    public int getManaCost() {
        return manaCost;
    }
}
