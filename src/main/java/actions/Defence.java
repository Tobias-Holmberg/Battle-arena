package actions;

import pokemons.ElementType;
import pokemons.Pokemon;

import static utils.AnsiColours.ANSI_BLUE;
import static utils.AnsiColours.ANSI_CYAN;
import static utils.AnsiColours.ANSI_RESET;

public class Defence implements Action {
    private static final double MAX_DAMAGE_REDUCTION_FACTOR = 1000;
    private final String name;
    private final ElementType type;
    private final int manaCost;
    private final double damageReductionFactor;

    public Defence(String name, ElementType type, double damageReductionFactor, int manaCost) {
        this.name = name;
        this.type = type;
        this.manaCost = manaCost;

        if (manaCost < 0) {
            throw new IllegalArgumentException("Negative mana cost.");
        }
        if (damageReductionFactor < 1) {
            throw new IllegalArgumentException("Damage reduction factor should be >= 1");
        }
        if (damageReductionFactor > MAX_DAMAGE_REDUCTION_FACTOR) {
            System.out.println("Damage reduction factor exceeds max allowed," +
                    " setting damage reduction factor to 1000.");
        }

            this.damageReductionFactor = Math.min(damageReductionFactor, MAX_DAMAGE_REDUCTION_FACTOR);
    }

    public int reduceDamage(int damage, ElementType attackType) {
        if (damage < 0) {
            throw new IllegalArgumentException("Negative damage");
        }
        double multiplier = ElementEffectiveness.getMultiplier(attackType, type);

        // defence can never increase incoming damage
        return Math.min(damage, (int) (damage * multiplier / damageReductionFactor));
    }

    public ElementType getType() {
        return type;
    }

    public double getDamageReductionFactor() {
        return damageReductionFactor;
    }

    @Override
    public String getDescription() {
        return ANSI_CYAN + name + ANSI_RESET;
    }

    @Override
    public String getStats() {
        return type + " | " + ANSI_CYAN + "Damping: " + damageReductionFactor + ANSI_RESET
                + " | " + ANSI_BLUE + "Mana: " + manaCost + ANSI_RESET;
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
        return execute(player);
    }

    @Override
    public boolean execute(Pokemon player) {
        if (player == null) {
            System.out.println("Null argument is not allowed");
            return false;
        }

        if (!player.spendMana(manaCost)) {
            System.out.println("Insufficient mana.");
            return false;
        }
        player.setActiveDefence(this);
        System.out.println(player.getColouredName() + " sets defence " + getDescription());
        return true;
    }
}
