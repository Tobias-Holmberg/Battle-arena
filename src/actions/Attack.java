package actions;

import pokemon.Pokemon;

public abstract class Attack implements Action{
    private final int manaCost;
    private final int damage;

    public Attack(int manaCost, int damage) {
        this.manaCost = manaCost;
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String getDescription(){
        return "(damage " + getDamage() + " HP, " + getManaCost() + " mana)";
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }

    @Override
    public boolean execute(Pokemon player, Pokemon target) {
        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }
        System.out.println( "Pokemon " + player.getName() + " attacks Pokemon " + target.getName()
                + " with " + getDescription());
        int actualDamage = getDamage();
        if (target.getActiveDefence() != null) {
            actualDamage = target.getActiveDefence().reduceDamage(actualDamage);
            System.out.println("Pokemon " + target.getName() + " defends with "
                + target.getActiveDefence().getDescription() + " reducing actual damage to "
                + actualDamage + " HP.");
            target.setActiveDefence(null);
        }
        target.takeDamage(actualDamage);
        return true;
    }
}
