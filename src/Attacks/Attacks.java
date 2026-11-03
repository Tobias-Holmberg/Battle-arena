package Attacks;

import Pokemons.ElementType;

public class Attacks {
    private String name;
    private ElementType type;
    private int damage;
    private int manaCost;

    public Attacks(String name, ElementType type, int damage, int manaCost) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.manaCost = manaCost;
    }

    //----------------------------------------------------------------------------------
    // Getters
    public String getName() {return name;}
    public ElementType getType() {return type;}
    public int getDamage() {return damage;}
    public int getManaCost() {return manaCost;}
}