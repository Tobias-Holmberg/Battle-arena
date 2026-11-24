package pokemons;

import actions.*;

import java.util.ArrayList;
import java.util.List;

public abstract class Pokemon {

    private final PokemonSpecies name;
    private final ElementType type;

    private final int maxHealth;
    private int currentHealth;

    private final int maxMana;
    private int currentMana;

    private final List<Action> actions = new ArrayList<>();
    private Defence activeDefence;

    public Pokemon(PokemonSpecies name, ElementType type, int maxHealth, int maxMana) {
        this.name = name;
        this.type = type;
        this.maxMana = maxMana;
        this.maxHealth = maxHealth;
        currentHealth = maxHealth;
        currentMana = maxMana;

        //addAction(new Attack("Base Attack", ElementType.NORMAL, 3, 0));
        addAction(new Defence("Base Defence", ElementType.NORMAL,  1.1, 0));

        addAction(new Heal(HealPotionType.SMALL));
        addAction(new Heal(HealPotionType.MEDIUM));
        addAction(new Heal(HealPotionType.LARGE));
        addAction(new Mana(ManaPotionType.SMALL));
        addAction(new Mana(ManaPotionType.MEDIUM));
        addAction(new Mana(ManaPotionType.LARGE));
    }

    public PokemonSpecies getName() {
        return name;
    }

    public ElementType getType() {
        return type;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getCurrentMana() {
        return currentMana;
    }

    public List<Action> getActions() {
        return actions;
    }

    public Defence getActiveDefence() {
        return activeDefence;
    }

    public void addAction (Action action){
        actions.add(action);
    }


    public void takeDamage(int damage){
        if (damage < 0){
            throw new IllegalArgumentException("Negative damage");
        }
        currentHealth = Math.max(0, currentHealth - damage);
    }

    public boolean spendMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Negative mana");
        }
        if (currentMana < mana) {
            return false;
        }
        currentMana -= mana;
        return true;
    }

    public void setActiveDefence(Defence defence){
        activeDefence = defence;
    }

    public void addHP(int hp) {
       if (hp < 0) {
            throw new IllegalArgumentException("Negative portion is not allowed");
        }
        //pokemon.addHP(-20);

        currentHealth += hp;
        currentHealth = Math.min(maxHealth, currentHealth);
    }

    public void addMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Negative portion is not allowed");
        }

        currentMana += mana;
        currentMana = Math.min(maxMana, currentMana);
    }
    public boolean isAlive(){
        return currentHealth > 0;
    }


//--------------------------------------------------------------------------------------------------
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = " \u001B[32m";
    public static final String ANSI_BLUE = "\u001B[34m";

    @Override
    public String toString(){
        return getName() + ANSI_RESET
                + " |" + ANSI_GREEN + "HP: " + getCurrentHealth() + ANSI_RESET
                + " | " + ANSI_BLUE +"Mana: " + getCurrentMana() + ANSI_RESET + " |";
    }
}
