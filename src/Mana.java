public abstract class Mana extends Health{

    private final int MaxMana;
    private int CurrentMana;

    public Mana(String name, String type, int maxHealth, int currentHealth, int maxMana, int currentMana) {
        super(name, type, maxHealth, currentHealth);
        MaxMana = maxMana;
        CurrentMana = currentMana;
    }

    public int getMaxMana() {return MaxMana;}
    public int getCurrentMana() {return CurrentMana;}
}
