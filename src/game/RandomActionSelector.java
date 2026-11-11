package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.List;
import java.util.Random;

public class RandomActionSelector implements ActionSelector {

    private final Random random;

    public RandomActionSelector(Random random) {
        this.random = random;
    }

    @Override
    public Action selectAction(Pokemon pokemon, boolean attackRequired) {
        List<Action> actions = pokemon.getActions().stream()
                .filter(action -> !attackRequired || action.getActionType() == ActionType.ATTACK)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .toList();
        int index = random.nextInt(actions.size());
        return actions.get(index);
    }
}
