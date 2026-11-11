package actions;

import pokemons.Pokemon;
import pokemons.ElementType;

public class Attack implements Action{
    private final String name;
    private final ElementType type;
    private final int manaCost;
    private final int damage;

    public Attack(String name, ElementType type, int manaCost, int damage) {
        this.name = name;
        this.type = type;
        this.manaCost = manaCost;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public ElementType getType() {
        return type;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String getDescription(){
        return type + " attack " + name + " (damage " + getDamage() + " HP, " + getManaCost() + " mana)";
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }

    @Override
    public ActionType getActionType() {
        return ActionType.ATTACK;
    }

    @Override
    public boolean execute(Pokemon player) {
        System.out.println("This action requires a target");
        return false;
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
