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
        List<Action> availableActions = getAvailableActions(pokemon, attackRequired);

        if (attackRequired) {
            System.out.println("ATTACK required");
            return chooseAction(availableActions);
        }

        ActionType actionType = chooseActionType(pokemon);

        List<Action> actionsOfType = availableActions.stream()
                .filter(action -> action.getActionType() == actionType)
                .toList();

        return chooseAction(actionsOfType);
    }

    private ActionType chooseActionType(Pokemon pokemon) {
        List<Action> availableActions = getAvailableActions(pokemon, false);
        List<ActionType> availableActionTypes = Arrays.stream(ActionType.values())
                .filter(actionType -> availableActions.stream()
                        .anyMatch(action -> action.getActionType() == actionType))
                .toList();

        System.out.println("What will " + pokemon.getColouredName() + " do? ");

        for (int i = 0; i < availableActionTypes.size(); i++) {
            System.out.println((i + 1) + ". " + availableActionTypes.get(i));
        }
        int choice = readIntInInterval("\nChoice (1-" + availableActionTypes.size() + "): ",
                1, availableActionTypes.size());
        return availableActionTypes.get(choice - 1);
    }

    // Skriver ut attack 1-4 bredvid varandra
    private Action chooseAction(List<Action> actions) {

        for (int i = 0; i < actions.size(); i += 4) {
            // Name
            for (int j = i; j < Math.min(i + 4, actions.size()); j++) {
                System.out.print(utils.TextFormatter.center(
                        (j + 1) + ".  " + actions.get(j).getDescription(), 37));
                //System.out.printf("%-37s", (j + 1) + ". " + actions.get(j).getDescription());
            }

            System.out.println();

            // Stats
            for (int j = i; j < Math.min(i + 4, actions.size()); j++) {
                System.out.print(utils.TextFormatter.center(
                        actions.get(j).getStats(), 37));
                //System.out.printf("%-55s", actions.get(j).getStats());
            }
            System.out.println("\n");
        }
        int choice = readIntInInterval(
                "\nChoice (1-" + actions.size() + "): ",
                1, actions.size()
        );
        return actions.get(choice - 1);
    }
}

