package pokemon;

import actions.Action;
import java.util.ArrayList;
import java.util.List;

public abstract class Pokemon {

    private final String name;
    private final String type;
    private final int maxHealth;
    private int currentHealth;
    private final int maxMana;
    private int currentMana;
    private final List<Action> actions = new ArrayList<>();

    public Pokemon(String name, String type, int maxHealth, int maxMana) {
        this.name = name;
        this.type = type;
        this.maxMana = maxMana;
        this.maxHealth = maxHealth;
        currentHealth = maxHealth;
        currentMana = maxMana;
    }

    public String getName() {
        return name;
    }

    public String getType() {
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

    public void addAction (Action action){
        actions.add(action);
    }


    public void takeDamage(int damage){
        if (damage < 0){
            throw new IllegalArgumentException("Negative damage");
        }
        currentHealth = Math.max(0, currentHealth - damage);
    }
}
