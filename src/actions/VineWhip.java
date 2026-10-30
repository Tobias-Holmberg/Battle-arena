package actions;

import pokemon.Pokemon;

public class VineWhip implements Attack{
    private static final int MANA_COST = 3;
    public static final int DAMAGE = 10;
    @Override
    public String getDescription() {
        return "grass attack Vine Whip";
    }

    @Override
    public int getManaCost() {
        return 3;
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
