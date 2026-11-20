package actions;

import pokemons.Pokemon;

public class Mana implements Action{

    private final ManaPotionType potion;

    public Mana(ManaPotionType potion) {
        this.potion = potion;
    }

    @Override
    public String getDescription() {
        return potion.name();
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
        player.addMana(potion.getPotionVolume());
        return true;
    }
}
