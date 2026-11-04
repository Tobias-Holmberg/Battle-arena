package pokemons;

import attacks.Attack;

import java.util.ArrayList;
import java.util.List;

public class Pokemon {

    private PokemonSpecies name;
    private ElementType type;

    private final int MaxHealth;
    private final int MaxMana;

    private int CurrentHealth;
    private int CurrentMana;

    private final List<Attack> attacks = new ArrayList<>();

    //----------------------------------------------------------------------------------

    public Pokemon(PokemonSpecies name, ElementType type, int maxHealth, int maxMana) {
        this.name = name;
        this.type = type;
        MaxHealth = maxHealth;
        MaxMana = maxMana;
        CurrentHealth = maxHealth;
        CurrentMana = MaxMana;
    }

    //----------------------------------------------------------------------------------
    // Getters
    public PokemonSpecies getName() {return name;}
    public ElementType getType() {return type;}

    public int getMaxHealth() {return MaxHealth;}
    public int getMaxMana() {return MaxMana;}

    public int getCurrentHealth() {return CurrentHealth;}
    public int getCurrentMana() {return CurrentMana;}

    public List<Attack> getAttacks() {return attacks;}

    //----------------------------------------------------------------------------------
    // Setters
    public void setName(PokemonSpecies name) {this.name = name;}
    public void setType(ElementType type) {this.type = type;}

    public void setCurrentHealth(int currentHealth) {CurrentHealth = currentHealth;}
    public void setCurrentMana(int currentMana) {CurrentMana = currentMana;}

    //----------------------------------------------------------------------------------

    public void addAttack(Attack attack) {attacks.add(attack);}
}
