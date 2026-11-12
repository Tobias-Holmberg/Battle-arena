package actions;

import pokemons.Pokemon;

public interface Action {

    String getDescription();

    int getManaCost();

    ActionType getActionType();

    boolean execute(Pokemon player);

    boolean execute(Pokemon player, Pokemon target);
}
