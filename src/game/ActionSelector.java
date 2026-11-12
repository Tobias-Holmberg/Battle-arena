package game;

import actions.Action;
import pokemons.Pokemon;

public interface ActionSelector {
    Action selectAction(Pokemon pokemon, boolean attackRequired);
}
