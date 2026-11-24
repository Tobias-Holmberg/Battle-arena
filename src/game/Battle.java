package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;

public class Battle {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = " \u001B[32m";
    public static final String ANSI_YELLOW = " \u001B[33m";

    private final int numActionsPerTurn = 2;
    private final Pokemon player1;
    private final Pokemon player2;
    private final ActionSelector player1Selector;
    private final ActionSelector player2Selector;

    public Battle(Pokemon player1, Pokemon player2,
                  ActionSelector player1Selector, ActionSelector player2Selector) {
        this.player1 = player1;
        this.player2 = player2;
        this.player1Selector = player1Selector;
        this.player2Selector = player2Selector;
    }

    // can be improved
    public String fightToTheDeath() {
        printBattleStart();
        int round = 0;

        while (player1.isAlive() && player2.isAlive()) {
            round++;
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("Round " + round + "\n" + ANSI_GREEN);

            playTurn(player1, player2, player1Selector);

            if (!player2.isAlive()) {
                System.out.println(ANSI_RESET);
                break;
            }
            System.out.println(ANSI_YELLOW);

            playTurn(player2, player1, player2Selector);
            System.out.println(ANSI_RESET);
        }

        printBattleEnd(round);
        return getBattleResultMessage(player1, player2, round);
    }

    private String getBattleResultMessage(Pokemon player1, Pokemon player2, int numRounds) {
        String result = player1.isAlive()
                ? "WIN"
                : "LOSS";

        return String.format("%30s |%30s | %6s | %6d ",
                player1.getName() + " (" + player1.getCurrentHealth() + " HP, " + player1.getCurrentMana() + " mana)",
                player2.getName() + " (" + player2.getCurrentHealth() + " HP, " + player2.getCurrentMana() + " mana)",
                result,
                numRounds);
    }

    private void playTurn(Pokemon player, Pokemon enemy, ActionSelector selector) {
        boolean hasAttacked = false;

        for (int i = 0; i < numActionsPerTurn && enemy.isAlive(); i++) {
            boolean attackRequired = (i == 1 && !hasAttacked);
            Action action = selector.selectAction(player, attackRequired);
            boolean executed = executeAction(action, player, enemy);
            if (executed && action.getActionType() == ActionType.ATTACK) {
                hasAttacked = true;
            }
            printPlayersStatus(player, enemy);
        }
    }

    private void printBattleStart() {
        System.out.println("\nStarting the battle between " + ANSI_GREEN + player1 + ANSI_RESET
                + " and " + ANSI_YELLOW + player2 + ANSI_RESET + "\n");
    }

    private void printBattleEnd(int numRounds) {
            String result = player1.isAlive()
                    ? " has defeated "
                    : " has been defeated by ";
        System.out.println("\n " + ANSI_GREEN + player1 + ANSI_RESET
                + result + ANSI_YELLOW + player2 + ANSI_RESET + " in " + numRounds + " rounds\n");
    }

    private boolean executeAction(Action action, Pokemon player, Pokemon enemy) {
        if (action.getActionType().isRequiresTarget()) {
            return action.execute(player, enemy);
        } else {
            return action.execute(player);
        }
    }

    private void printPlayersStatus(Pokemon player, Pokemon enemy) {
        System.out.println(player + " vs " + enemy + "\n");
    }


}
