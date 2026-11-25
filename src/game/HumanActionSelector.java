package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.Arrays;
import java.util.List;

import static game.ActionFilter.getAvailableActions;
import static validator.InputHelper.readIntInInterval;

public class HumanActionSelector implements ActionSelector {

    @Override
    public Action selectAction(Pokemon pokemon, boolean attackRequired) {
        if (attackRequired) {
            System.out.println("ATTACK required");
        }
        ActionType actionType = attackRequired
                ? ActionType.ATTACK
                : chooseActionType(pokemon);

        List<Action> actions = getAvailableActions(pokemon, attackRequired).stream()
                .filter(action -> action.getActionType() == actionType)
                .toList();

        return chooseAction(actions);
    }

    private ActionType chooseActionType(Pokemon pokemon) {
        List<Action> availableActions = getAvailableActions(pokemon, false);
        List<ActionType> availableActionTypes = Arrays.stream(ActionType.values())
                .filter(actionType -> availableActions.stream()
                        .anyMatch(action -> action.getActionType() == actionType))
                .toList();

        System.out.println("What will " + pokemon.getName() + " do? ");

        for (int i = 0; i < availableActionTypes.size(); i++) {
            System.out.println((i + 1) + ". " + availableActionTypes.get(i));
        }
        int choice = readIntInInterval("\nChoice (1-" + availableActionTypes.size() + "): ",
                1, availableActionTypes.size());
        return availableActionTypes.get(choice - 1);
    }

    // Skriver ut attacker 1-2 och sen 3-4 och sen 5
    public Action chooseAction(List<Action> actions) {

        for (int i = 0; i < actions.size(); i += 4) {

            Action left = actions.get(i);

            Action right = null;

            if (i + 1 < actions.size()) {
                right = actions.get(i + 1);
            }
            System.out.printf("%-30s     %-30s%n", (i + 1) + ". " + left.getDescription(),
                    right == null ? "" : (i + 2) + ". " + right.getDescription()
            );

            System.out.printf("%-30s     %-30s%n%n", "   " + left.getStats(),
                    right == null ? "" : "   " + right.getStats()
            );
        }

        int choice = readIntInInterval(
                "\nChoice (1-" + actions.size() + "): ",
                1, actions.size()
        );
        return actions.get(choice - 1);
    }
}

