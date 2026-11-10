package actions;

import pokemons.Pokemon;

public class Heal implements Action{

    private HealPortionType portion;

    public Heal(HealPortionType portion) {
        this.portion = portion;
    }

    @Override
    public String getDescription() {
        return "Heal portion " + portion.toString() + " (" + getManaCost() + "mana)";
    }

    @Override
    public int getManaCost() {
        return portion.getManaCost();
    }

    public boolean execute(Pokemon player, Pokemon enemy) {
        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }
        player.addHP(portion.getPortionVolume());
        System.out.println("Pokemon " + player.getName() + " heals himself med portion " + portion);
        return true;
    }
}
