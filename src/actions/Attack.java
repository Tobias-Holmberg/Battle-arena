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
    public String getDescription(){
        return type + " attack " + name + " (damage " + damage + " HP, " + manaCost + " mana)";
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
        if (!player.spendMana(manaCost)) {
            System.out.println("Insufficient mana.");
            return false;
        }
        System.out.println( "Pokemon " + player.getName() + " attacks Pokemon " + target.getName()
                + " with " + getDescription());

        double effectivenessMultiplier = ElementEffectiveness.getMultiplier(type, target.getType());
        showEffectivenessMessage(type, target.getType(), effectivenessMultiplier,
                "attack", "pokemon type");

        int actualDamage = (int) (damage * effectivenessMultiplier);

        if (target.getActiveDefence() != null) {
            actualDamage = target.getActiveDefence().reduceDamage(actualDamage, type);
            System.out.println("Pokemon " + target.getName() + " defends with "
                + target.getActiveDefence().getDescription() + " reducing actual damage to "
                + actualDamage + " HP.");

            double effectivenessMultiplierForDefence =
                    ElementEffectiveness.getMultiplier(type, target.getActiveDefence().getType());
            showEffectivenessMessage(target.getActiveDefence().getType(), type,
                    effectivenessMultiplierForDefence, "defence", "attack type");
            target.setActiveDefence(null);
        }
        target.takeDamage(actualDamage);
        return true;
    }

    private void showEffectivenessMessage(ElementType actionElementType,
                                          ElementType targetElementType,
                                          double multiplier,
                                          String actionDesc,
                                          String targetDesc) {
        String message = null;
        if (multiplier > 1.0) {
            message = " is super-effective against ";
        } else if (multiplier == 0.0) {
            message = " has no effect on ";
        } else if (multiplier < 1.0) {
            message = " is not very effective against ";
        }

        if (message != null) {
            System.out.println(actionElementType + " " + actionDesc
                            + message + targetElementType + " " + targetDesc + "!");
        }
    }
}
