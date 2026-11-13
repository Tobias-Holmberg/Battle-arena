package actions;

import pokemons.ElementType;
import pokemons.Pokemon;

public class Defence implements Action{
    private final String name;
    private final ElementType type;
    private final int manaCost;
    private final double damageReductionFactor;
    private final static double MAX_DAMAGE_REDUCTION_FACTOR = 1000;

    public Defence(String name, ElementType type, double damageReductionFactor, int manaCost) {
        this.name = name;
        this.type = type;
        this.manaCost = manaCost;

        if (damageReductionFactor < 1) {
            throw new IllegalArgumentException("Damage reduction factor should be >= 1");
        } else {
            this.damageReductionFactor = Math.min(damageReductionFactor, MAX_DAMAGE_REDUCTION_FACTOR);
        }
    }

    public int reduceDamage(int damage, ElementType attackType) {
        double multiplier = ElementEffectiveness.getMultiplier(attackType, type);

        if (multiplier == 0) {
            return 0;
        }

        double modifiedDamageReductionFactor = damageReductionFactor / multiplier;

        modifiedDamageReductionFactor = modifiedDamageReductionFactor < 1
                ? 1 // defence can never increase incoming damage
                : Math.min(modifiedDamageReductionFactor, MAX_DAMAGE_REDUCTION_FACTOR);

        return Math.max(0, (int) (damage/modifiedDamageReductionFactor));
    }

    public ElementType getType() {
        return type;
    }

    @Override
    public String getDescription(){
        return type + " defence " + name + " (damage reduction factor " + damageReductionFactor
                + ", " + manaCost + " mana)";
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
        if (!player.spendMana(manaCost)) {
            System.out.println("Insufficient mana.");
            return false;
        }
        player.setActiveDefence(this);
        System.out.println("Pokemon " + player.getName() + " sets defence " + getDescription());
        return true;
    }
}
