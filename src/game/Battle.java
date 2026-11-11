package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = " \u001B[32m";
    public static final String ANSI_YELLOW = " \u001B[33m";
    private static final Scanner SCANNER = new Scanner(System.in);
    private final Pokemon player1;
    private final Pokemon player2;
    private final Random random = new Random();

    public Battle(Pokemon player, Pokemon enemy) {
        this.player1 = player;
        this.player2 = enemy;
    }

    public boolean fightToTheDeath() {
        System.out.println("\nStarting the battle between " + ANSI_GREEN + player1 + ANSI_RESET
                + " and " + ANSI_YELLOW + player2 + ANSI_RESET + "\n");
        int round = 0;
        while (player1.getCurrentHealth() > 0 && player2.getCurrentHealth() > 0) {
            round++;
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("Round " + round + "\n" + ANSI_GREEN);
            playTurn(player1, player2, false);
            if (player2.getCurrentHealth() == 0) {
                System.out.println(ANSI_RESET);
                break;
            }
            System.out.println(ANSI_YELLOW);
            playTurn(player2, player1, true);
            System.out.println(ANSI_RESET);
        }
        return player2.getCurrentHealth() == 0;
    }

    // can be improved
    private void playTurn(Pokemon player, Pokemon enemy, boolean playRandom) {
        boolean hasAttacked = false;

        //First action
        Action action = selectAction(player, playRandom, false);
        boolean executed = executeAction(action, player, enemy);
        if (executed && action.getActionType() == ActionType.ATTACK) {
            hasAttacked = true;
        }
        System.out.println(player + " vs " + enemy + "\n");

        //Second action
        action = selectAction(player, playRandom, !hasAttacked);
        executeAction(action, player, enemy);
        System.out.println(player + " vs " + enemy + "\n");
    }

    private Action selectAction(Pokemon player, boolean playRandom, boolean attackRequired) {
        ActionType actionType;
        if (attackRequired) {
            actionType = ActionType.ATTACK;
        } else {
            actionType = chooseActionType(player, playRandom);
        }

        List<Action> actions = getAvailableActionsList(player, actionType);
        return chooseAction(actions, playRandom);
    }

    private ActionType chooseActionType(Pokemon player, boolean playRandom) {
        List<ActionType> actionTypesForCurrentMana = getAvailableActionTypesList(player);
        if (playRandom) {
            int idRandom = random.nextInt(actionTypesForCurrentMana.size());
            return actionTypesForCurrentMana.get(idRandom);
        }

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
                .filter(actionType -> !getAvailableActionsList(player, actionType).isEmpty())
                .toList();
    }

    public List<Action> getAvailableActionsList(Pokemon pokemon, ActionType actionType) {
        return pokemon.getActions().stream()
                .filter(action -> action.getActionType() == actionType)
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .toList();
    }

    public Action chooseAction(List<Action> actions, boolean playRandom) {
        if (playRandom) {
            return chooseRandomActionFromList(actions);
        }
        return chooseActionFromList(actions);
    }

    public Action chooseRandomActionFromList(List<Action> actions) {
        int index = random.nextInt(actions.size());
        return actions.get(index);
    }

    public Action chooseActionFromList(List<Action> actions) {
        System.out.println("Choose action: ");
        for (int i = 0; i < actions.size(); i++) {
            System.out.println((i + 1) + ". " + actions.get(i).getDescription());
        }
        int choice = readIntInInterval("\nChoice (1-" + actions.size() + "): ",
                1, actions.size());
        return actions.get(choice - 1); // index = choice - 1
    }

    private boolean executeAction(Action action, Pokemon player, Pokemon enemy) {
        if (action.getActionType().isRequiresTarget()) {
            return action.execute(player, enemy);
        } else {
            return action.execute(player);
        }
    }

    private int readIntInInterval(String prompt, int minValue, int maxValue) {
        String input;
        int number;
        while (true) {
            System.out.print(prompt);
            input = SCANNER.nextLine().trim();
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
