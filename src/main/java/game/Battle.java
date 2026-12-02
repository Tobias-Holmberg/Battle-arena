package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;
import static utils.AnsiColours.*;

public class Battle {

    private static final String SEPARATOR_LINE =
            "--------------------------------------------------------------------------------------\n";
    private static final String SEPARATOR_ENEMY_TURN =
            "-------------------------------------Enemy's turn-------------------------------------\n";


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

        if (!player1.isAlive() || !player2.isAlive()) {
            throw new IllegalStateException("Both Pokémon must be alive before the battle starts.");
        }

        printBattleStart();
        int round = 0;

        while (player1.isAlive() && player2.isAlive()) {
            round++;
            printRoundInfo(round);

            playTurn(player1, player2, player1Selector);

            if (!player2.isAlive()) {
                break;
            }

            printSeparatorBetweenTurns();

            playTurn(player2, player1, player2Selector);
        }

        printBattleEnd(round);
        return getBattleResultMessage(player1, player2, round);
    }

    private void printRoundInfo(int round) {
        System.out.println(SEPARATOR_LINE);
        System.out.println(ANSI_GREEN + "Round " + round + ANSI_RESET + "\n");
    }

    private void printSeparatorBetweenTurns() {
        System.out.println(SEPARATOR_ENEMY_TURN);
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
        System.out.println("\nStarting the battle between " + player1 + " and " + player2 + "\n");
    }

    private void printBattleEnd(int numRounds) {
        String result = player1.isAlive()
                ? " has defeated "
                : " has been defeated by ";
        System.out.println("\n" + player1 + result + player2  + " in " + numRounds + " rounds\n");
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