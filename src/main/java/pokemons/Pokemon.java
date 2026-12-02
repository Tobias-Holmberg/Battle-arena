package pokemons;

import actions.Action;
import actions.Defence;
import actions.Heal;
import actions.HealPotionType;
import actions.Mana;
import actions.ManaPotionType;

import java.util.ArrayList;
import java.util.List;

import static utils.AnsiColours.ANSI_BLUE;
import static utils.AnsiColours.ANSI_GREEN;
import static utils.AnsiColours.ANSI_RESET;

public abstract class Pokemon {

    private final PokemonSpecies name;
    private final ElementType type;

    private final int maxHealth;
    private int currentHealth;

    private final int maxMana;
    private int currentMana;

    private final List<Action> actions = new ArrayList<>();
    private Defence activeDefence;

    private String ansiColourCode = ANSI_RESET;
    private String label = "";

    public Pokemon(PokemonSpecies name, ElementType type, int maxHealth, int maxMana) {
        if (maxHealth <= 0 || maxMana <= 0) {
            throw new IllegalArgumentException("maxHealth and maxMana should be greater than zero.");
        }

        this.name = name;
        this.type = type;
        this.maxMana = maxMana;
        this.maxHealth = maxHealth;
        currentHealth = maxHealth;
        currentMana = maxMana;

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

    public String getColouredName() {
        return ansiColourCode + label + name + ANSI_RESET;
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

    public void setAnsiColourCode(String ansiColourCode) {
        if (ansiColourCode == null || !ansiColourCode.matches("\u001B\\[[;\\d]*m")) {
            throw new IllegalArgumentException("Invalid ANSI colour code: " + ansiColourCode);
        }

        this.ansiColourCode = ansiColourCode;
    }

    public void setLabel(String label) {
        if(label == null || label.isBlank()) {
            System.out.println("Empty label is not allowed");
            return;
        }
        this.label = label + " ";
    }

    @Override
    public String toString(){
        return ansiColourCode + label + name + ANSI_RESET
                + " | " + ANSI_GREEN + "HP: " + currentHealth + ANSI_RESET
                + " | " + ANSI_BLUE +"Mana: " + currentMana + ANSI_RESET + " |";
    }

    public void addHP(int hp) {
       if (hp < 0) {
            throw new IllegalArgumentException("Negative potion is not allowed");
        }

        currentHealth += hp;
        currentHealth = Math.min(maxHealth, currentHealth);
    }

    public void addMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Negative potion is not allowed");
        }

        currentMana += mana;
        currentMana = Math.min(maxMana, currentMana);
    }
    public boolean isAlive(){
        return currentHealth > 0;
    }
}
