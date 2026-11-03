package actions;

import pokemons.Pokemon;

public interface Action {

    String getDescription();
    int getManaCost();
    boolean execute(Pokemon player, Pokemon target);
}
