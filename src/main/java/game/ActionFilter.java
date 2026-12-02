package game;

import actions.Action;
import actions.ActionType;
import actions.Attack;
import pokemons.ElementType;
import pokemons.Pokemon;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActionFilter {

    public static List<Action> getAvailableActions(Pokemon pokemon, boolean attackRequired) {
        List<Action> availableActions = pokemon.getActions().stream()
                .filter(action -> !attackRequired || action.getActionType() == ActionType.ATTACK)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .filter(action -> action.getActionType() != ActionType.HEAL ||
                        (pokemon.getCurrentHealth() < pokemon.getMaxHealth()))
                .filter(action -> action.getActionType() != ActionType.MANA ||
                        (pokemon.getCurrentMana() < pokemon.getMaxMana()))
                .collect(Collectors.toCollection(ArrayList::new));

        // if actions list is empty or attack is required and no attack is available, add Base Attack
         if (availableActions.isEmpty() || (attackRequired && availableActions.stream()
                 .noneMatch(action -> action.getActionType() == ActionType.ATTACK))) {
             availableActions.add(new Attack("Base Attack", ElementType.NORMAL, 3, 0));
         }

        return availableActions;
    }
}
