package actions;

import pokemon.Pokemon;

public class Ember implements Attack{

    private static final int MANA_COST = 4;
    private static final int DAMAGE = 40;

    @Override
    public String getDescription() {
        return "Fire attack Ember";
    }

    @Override
    public int getManaCost() {
        return MANA_COST;
    }

    public int getDamage(){
        return DAMAGE;
    }

    @Override
    public void execute(Pokemon player, Pokemon target) {
        System.out.println("Pokemon " + target.getName() + " takes " + getDamage() + " HP damage.");
        target.takeDamage(DAMAGE);
    }
}
