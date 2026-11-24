package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.Arrays;
import java.util.List;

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

        List<Action> actions = getAvailableActions(pokemon, actionType);

        return chooseAction(actions);
    }

    // Player meny
    private ActionType chooseActionType(Pokemon player) {
        List<ActionType> actionTypesForCurrentMana = getAvailableActionTypesList(player);
        System.out.println("What will " + player.getName() + " do? ");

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
                .filter(actionType -> actionType != ActionType.HEAL ||
                        (player.getCurrentHealth() < player.getMaxHealth()))
                .filter(actionType -> actionType != ActionType.MANA ||
                        (player.getCurrentMana() < player.getMaxMana()))
                .toList();
    }

    private List<Action> getAvailableActions(Pokemon pokemon, ActionType actionType) {
        return pokemon.getActions().stream()
                .filter(action -> action.getActionType() == actionType)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .toList();
    }

//--------------------------------------------------------------------------------------------------------

    // Skriver ut attack 1-4 bredvid varandra
    public Action chooseAction(List<Action> actions) {

        for (int i = 0; i < actions.size(); i += 4) {
            // Name
            for (int j = i; j < Math.min(i + 4, actions.size()); j++) {

                System.out.printf("%-37s", (j + 1) + ". " + actions.get(j).getDescription());
            }

            System.out.println();

            // Stats
            for (int j = i; j < Math.min(i + 4, actions.size()); j++) {

                System.out.printf("%-55s", actions.get(j).getStats());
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

