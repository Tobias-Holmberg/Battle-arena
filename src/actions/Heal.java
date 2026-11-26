package actions;

import pokemons.Pokemon;

import static utils.AnsiColours.*;

public class Heal implements Action{

    private final HealPotionType potion;

    public Heal(HealPotionType potion) {
        this.potion = potion;
    }

//-------------------------------------------------------------------------------------------------------

    // Heal utskrift
    @Override
    public String getDescription(){
        return ANSI_GREEN + potion + " potion +" + potion.getPotionVolume() + " HP" + ANSI_RESET;
        //" Health Potion " + potion + " HP: " + potion.getPotionVolume();
        //potion + " + HP : " + potion.getPotionVolume();
    }

    @Override
    public String getStats(){
        return "Cost: " + ANSI_BLUE + getManaCost() + " Mana" + ANSI_RESET;
    }

//-------------------------------------------------------------------------------------------------------


    @Override
    public int getManaCost() {
        return potion.getManaCost();
    }

    @Override
    public ActionType getActionType() {
        return ActionType.HEAL;
    }

    @Override
    public boolean execute(Pokemon player, Pokemon enemy) {
        return execute(player);
    }

    public boolean execute(Pokemon player) {
        if (player == null) {
            System.out.println("Null argument is not allowed");
            return false;
        }

        if (player.getCurrentHealth() == player.getMaxHealth()) {
            System.out.println("Pokémon " + player.getColouredName() + " already has full health.");
            return false;
        }

        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }

        player.addHP(potion.getPotionVolume());
        System.out.println("Pokemon " + player.getColouredName() + " heals itself using a "
                + getDescription() + ".");
        return true;
    }
}
