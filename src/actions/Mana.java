package actions;

import pokemons.Pokemon;

public class Mana implements Action{

    private final ManaPotionType manaPotionType;

    public Mana(ManaPotionType potion) {
        manaPotionType = potion;
    }

    @Override
    public String getDescription() {
        return "Mana potion " + manaPotionType;
    }

    @Override
    public String getStats() {
        return "+Mana: " + manaPotionType.getPotionVolume() + "   Available: ";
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
        return execute(player);
    }

    @Override
    public boolean execute(Pokemon player) {
        player.addMana(manaPotionType.getPotionVolume());
        return true;
    }
}
