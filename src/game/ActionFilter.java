package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.List;

public class ActionFilter {

    public static List<Action> getAvailableActions(Pokemon pokemon, boolean attackRequired) {
        return pokemon.getActions().stream()
                .filter(action -> !attackRequired || action.getActionType() == ActionType.ATTACK)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .filter(action -> action.getActionType() != ActionType.HEAL ||
                        (pokemon.getCurrentHealth() < pokemon.getMaxHealth()))
                .filter(action -> action.getActionType() != ActionType.MANA ||
                        (pokemon.getCurrentMana() < pokemon.getMaxMana()))
                .toList();
    }
}
