package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class HumanActionSelector implements ActionSelector {

    private final Scanner scanner;

    public HumanActionSelector(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Action selectAction(Pokemon pokemon, boolean attackRequired) {
        if (attackRequired) {
            System.out.println("ATTACK required");
        }
        ActionType actionType = attackRequired
                ? ActionType.ATTACK
                : chooseActionType(pokemon);

        List<Action> actions = getAvailableActions(pokemon, actionType);

        return chooseAction(actions);
    }

    private ActionType chooseActionType(Pokemon player) {
        List<ActionType> actionTypesForCurrentMana = getAvailableActionTypesList(player);
        System.out.println("Choose action type:");
        for (int i = 0; i < actionTypesForCurrentMana.size(); i++) {
            System.out.println((i + 1) + ". " + actionTypesForCurrentMana.get(i));
        }
        int choice = readIntInInterval("\nChoice (1-" + actionTypesForCurrentMana.size() + "): ",
                1, actionTypesForCurrentMana.size());
        return actionTypesForCurrentMana.get(choice - 1);
    }

    private List<ActionType> getAvailableActionTypesList(Pokemon player) {
        return Arrays.stream(ActionType.values())
                .filter(actionType -> !getAvailableActions(player, actionType).isEmpty())
                .toList();
    }

    private List<Action> getAvailableActions(Pokemon pokemon, ActionType actionType) {
        return pokemon.getActions().stream()
                .filter(action -> action.getActionType() == actionType)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .toList();
    }

    public Action chooseAction(List<Action> actions) {
        System.out.println("Choose action: ");
        for (int i = 0; i < actions.size(); i++) {
            System.out.println((i + 1) + ". " + actions.get(i).getDescription());
        }
        int choice = readIntInInterval("\nChoice (1-" + actions.size() + "): ",
                1, actions.size());
        return actions.get(choice - 1); // index = choice - 1
    }

    private int readIntInInterval(String prompt, int minValue, int maxValue) {
        String input;
        int number;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            try {
                number = Integer.parseInt(input);
                if (number >= minValue && number <= maxValue) {
                    return number;
                }
                System.out.println("Number should be in interval [" + minValue
                        + ", " + maxValue + "], try again");
            } catch (NumberFormatException e) {
                System.out.println("Cannot convert to integer, try again");
            }
        }
    }
}
