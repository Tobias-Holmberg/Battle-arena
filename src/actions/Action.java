package actions;

import pokemon.Pokemon;

public interface Action {

    String getDescription();
    int getManaCost();
    void execute(Pokemon player, Pokemon target);
}
