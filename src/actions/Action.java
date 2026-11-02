package actions;

import pokemon.Pokemon;

public interface Action {

    String getDescription();
    int getManaCost();
    boolean execute(Pokemon player, Pokemon target);
}
