package actions;

import pokemons.Pokemon;

import static utils.AnsiColours.ANSI_BLUE;
import static utils.AnsiColours.ANSI_GREEN;
import static utils.AnsiColours.ANSI_RESET;

public class Mana implements Action{

    private final ManaPotionType manaPotionType;
    private int potionAmount;

    public Mana(ManaPotionType potion) {
        manaPotionType = potion;
        potionAmount = potion.getAmountPotions();
    }

    public ManaPotionType getManaPotionType() {
        return manaPotionType;
    }

    public int getPotionAmount() {
        return potionAmount;
    }

    //-------------------------------------------------------------------------------------------------------

    // Mana Utskrift
    @Override
    public String getDescription() {
        return ANSI_BLUE + manaPotionType + " potion +" + manaPotionType.getPotionVolume() + " Mana" + ANSI_RESET;
    }

    @Override
    public String getStats() {
        return  "Available: " + ANSI_GREEN + potionAmount + ANSI_RESET;
    }

//-------------------------------------------------------------------------------------------------------

    @Override
    public int getManaCost(){
        return 0;
    }

    @Override
    public ActionType getActionType() {
        return ActionType.MANA;
    }

    @Override
    public boolean execute(Pokemon player, Pokemon enemy) {
        return execute(player);
    }

    @Override
    public boolean execute(Pokemon player) {
        if (player == null) {
            System.out.println("Null argument is not allowed");
            return false;
        }

        if (player.getCurrentMana() == player.getMaxMana()) {
            System.out.println(player.getColouredName() + " already has full mana.");
            return false;
        }

        if (potionAmount < 1) {
            return false;
        }

        player.addMana(manaPotionType.getPotionVolume());
        potionAmount--;

        System.out.println(player.getColouredName() + " restores its mana using a "
                + getDescription() + ".");

        if (potionAmount == 0) {
            player.getActions().remove(this);
            System.out.println(player.getColouredName() + " has run out of "
                    + ANSI_BLUE + manaPotionType + ANSI_RESET + " potions.");
        }
        return true;
    }
}
