package actions;

import pokemons.ElementType;
import pokemons.Pokemon;

public class Defence implements Action{
    private final String name;
    private final ElementType type;
    private final int manaCost;
    private final double damageReductionFactor;

    public Defence(String name, ElementType type, int manaCost, double damageReductionFactor) {
        this.name = name;
        this.type = type;
        this.manaCost = manaCost;

        if (damageReductionFactor < 1) {
            throw new IllegalArgumentException("Damage reduction factor should be >= 1");
        } else {
            this.damageReductionFactor = damageReductionFactor;
        }
    }

    public int reduceDamage(int damage) {
        return Math.max(0, (int) (damage/damageReductionFactor));
    }

    @Override
    public String getDescription(){
        return type + " defence " + name + " (damage reduction factor " + damageReductionFactor
                + ", " + getManaCost() + " mana)";
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }

    @Override
    public ActionType getActionType() {
        return ActionType.DEFENCE;
    }

    @Override
    public boolean execute(Pokemon player, Pokemon target) {
        return execute (player);
    }

    @Override
    public boolean execute (Pokemon player){
        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }
        player.setActiveDefence(this);
        System.out.println("Pokemon " + player.getName() + " sets defence " + getDescription());
        return true;
    }
}
