package attacks;

import pokemons.ElementType;

public class Attack {
    private final String name;
    private final ElementType type;
    private final int damage;
    private final int manaCost;

    public Attack(String name, ElementType type, int damage, int manaCost) {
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