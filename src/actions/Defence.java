package actions;

import pokemons.Pokemon;

public abstract class Defence implements Action{
    private final int manaCost;

    public Defence(int manaCost) {
        this.manaCost = manaCost;
    }

    public abstract int reduceDamage(int damage);

    @Override
    public String getDescription(){
        return getManaCost() + " mana";
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }

    @Override
    public boolean execute (Pokemon player, Pokemon target){
        if (!player.spendMana(getManaCost())) {
            System.out.println("Insufficient mana.");
            return false;
        }
        player.setActiveDefence(this);
        System.out.println("Pokemon " + player.getName() + " sets defence " + getDescription());
        return true;
    }
}
