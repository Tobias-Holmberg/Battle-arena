package Pokemons;

import Attacks.Attacks;

import java.util.ArrayList;
import java.util.List;

public class Pokemon {
    private String name;
    private ElementType type;

    private final int MaxHealth;
    private final int MaxMana;

    private int CurrentHealth;
    private int CurrentMana;

    private final List<Attacks> attacks = new ArrayList<>();

    //----------------------------------------------------------------------------------

    public Pokemon(String name, ElementType type, int maxHealth, int currentHealth, int maxMana, int currentMana) {
        this.name = name;
        MaxHealth = maxHealth;
        CurrentHealth = currentHealth;
        MaxMana = maxMana;
        CurrentMana = currentMana;
    }

    //----------------------------------------------------------------------------------
    // Getters
    public String getName() {return name;}
    public ElementType getType() {return type;}

    public int getMaxHealth() {return MaxHealth;}
    public int getMaxMana() {return MaxMana;}

    public int getCurrentHealth() {return CurrentHealth;}
    public int getCurrentMana() {return CurrentMana;}

    public List<Attacks> getAttacks() {return attacks;}

    //----------------------------------------------------------------------------------
    // Setters
    public void setName(String name) {this.name = name;}
    public void setType(ElementType type) {this.type = type;}

    public void setCurrentHealth(int currentHealth) {CurrentHealth = currentHealth;}
    public void setCurrentMana(int currentMana) {CurrentMana = currentMana;}

    //----------------------------------------------------------------------------------

    public void addAttack(Attacks attack) {attacks.add(attack);}
}
