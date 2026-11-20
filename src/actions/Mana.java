package actions;

import pokemons.Pokemon;

public class Mana implements Action{

    private final ManaPotionType manaPotionType;
    private int potionAmount;

    public Mana(ManaPotionType potion) {
        manaPotionType = potion;
        potionAmount = potion.getAmountPotions();
    }

    @Override
    public String getDescription() {
        return manaPotionType.name();
    }

    // Kanske behöver göra om då det kostar inte någon mana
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

        player.addMana(getManaCost());
        System.out.println("Mana " + player.getName() + " has been added to " + potion.name());
        return true;
    }

    @Override
    public boolean execute(Pokemon player) {
        if (player == null) {
            System.out.println("Null argument is not allowed");
            return false;
        }

        if (player.getCurrentMana() == player.getMaxMana()) {
            System.out.println("Pokémon " + player.getName() + " already has full mana.");
            return false;
        }

        if (potionAmount < 1) {
            return false;
        }

        player.addMana(manaPotionType.getPotionVolume());
        potionAmount--;

        System.out.println("Pokémon " + player.getName() + " restores its mana using a " + manaPotionType + " potion.");

        if (potionAmount == 0) {
            player.getActions().remove(this);
            System.out.println("Pokémon " + player.getName() + " has run out of " + manaPotionType + " potions.");
        }
        return true;
    }
}
