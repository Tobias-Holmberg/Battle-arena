package actions;

import pokemons.Pokemon;
import pokemons.ElementType;

public class Attack implements Action{
    private final String name;
    private final ElementType type;
    private final int manaCost;
    private final int damage;

    public Attack(String name, ElementType type, int damage, int manaCost) {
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
    public int getManaCost() {
        return manaCost;
    }

    @Override
    public ActionType getActionType() {
        return ActionType.ATTACK;
    }

//-------------------------------------------------------------------------------------------------------

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_RED = "\u001B[31m";

    // Utskrift för attacker
    @Override
    public String getDescription() {
        return "\t    " + name;
    }

    @Override
    public String getStats() {
        return type + " | " + ANSI_RED + "Damage: " + damage + ANSI_RESET
                + " | " + ANSI_BLUE + "Mana: " + manaCost +ANSI_RESET+ " |";
    }

//-------------------------------------------------------------------------------------------------------

    @Override
    public boolean execute(Pokemon player) {
        System.out.println("This action requires a target");
        return false;
    }

    @Override
    public boolean execute(Pokemon player, Pokemon target) {
        if (player == null || target == null) {
            return false;
        }

        if (!player.spendMana(manaCost)) {
            System.out.println("Insufficient mana.");
            return false;
        }

        System.out.println("Pokemon " + player.getName() + " attacks Pokemon " + target.getName()
                + " with " + getDescription());

        double effectivenessMultiplier = ElementEffectiveness.getMultiplier(type, target.getType());
        int actualDamage = (int) (damage * effectivenessMultiplier);

        showEffectivenessMessage(type, target.getType(), damage, actualDamage,
                "attack", "pokemon type");
        System.out.println("Actual damage is " + actualDamage + " HP");

        if (target.getActiveDefence() != null) {
            int expectedDamage = (int) (actualDamage / target.getActiveDefence().getDamageReductionFactor());
            actualDamage = target.getActiveDefence().reduceDamage(actualDamage, type);

            System.out.println("\nPokemon " + target.getName() + " defends with "
                    + target.getActiveDefence().getDescription() + " reducing actual damage to "
                    + actualDamage + " HP.");

            showEffectivenessMessage(target.getActiveDefence().getType(), type,
                    -expectedDamage, -actualDamage, "defence", "attack type");

            target.setActiveDefence(null);
        }
        target.takeDamage(actualDamage);
        return true;
    }

    private void showEffectivenessMessage(ElementType actionElementType,
                                          ElementType targetElementType,
                                          int expectedDamage,
                                          int actualDamage,
                                          String actionDesc,
                                          String targetDesc) {
        String message = null;
        if (actualDamage > expectedDamage) {
            message = " is super-effective against ";
        } else if (actualDamage < expectedDamage) {
            if (actualDamage == 0) {
                message = " has no effect on ";
            } else {
                message = " is not very effective against ";
            }
        }

        if (message != null) {
            System.out.println(actionElementType + " " + actionDesc
                            + message + targetElementType + " " + targetDesc + "!");
        }
    }
}
