package actions;

import pokemons.Pokemon;

public class Heal implements Action{

    private final HealPotionType potion;

    public Heal(HealPotionType potion) {
        this.potion = potion;
    }

//-------------------------------------------------------------------------------------------------------

    // Heal utskrift
    @Override
    public String getDescription(){
        return potion + " potion + " + potion.getPotionVolume() + "Hp";
        //" Health Potion " + potion + " HP: " + potion.getPotionVolume();
        //potion + " + HP : " + potion.getPotionVolume();
    }

    @Override
    public String getStats(){
        return "\tCost: " + getManaCost() + " Mana";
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
            System.out.println("Pokémon " + player.getName() + " already has full health.");
            return false;
        }

        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }

        player.addHP(potion.getPotionVolume());
        System.out.println("Pokemon " + player.getName() + " heals itself using a " + potion + " potion.");
        return true;
    }
}
