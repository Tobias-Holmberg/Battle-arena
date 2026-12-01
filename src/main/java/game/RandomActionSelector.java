package game;

import actions.Action;
import pokemons.Pokemon;

import java.util.List;
import java.util.Random;

import static game.ActionFilter.getAvailableActions;

public class RandomActionSelector implements ActionSelector {

    private final Random random;

    public RandomActionSelector(Random random) {
        this.random = random;
    }

    @Override
    public Action selectAction(Pokemon pokemon, boolean attackRequired) {
        List<Action> actions = getAvailableActions(pokemon, attackRequired);

        if (actions.isEmpty()) {
            throw new IllegalStateException("No available actions for " + pokemon.getName());
        }
        int index = random.nextInt(actions.size());
        return actions.get(index);
    }
}
