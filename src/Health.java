public abstract class Health extends PokemonFactory{

    private final int MaxHealth;
    private int CurrentHealth;

    public Health(String name, String type, int maxHealth, int currentHealth) {
        super(name, type);
        MaxHealth = maxHealth;
        CurrentHealth = currentHealth;
    }

    public int getMaxHealth() {return MaxHealth;}
    public int getCurrentHealth() {return CurrentHealth;}




}
