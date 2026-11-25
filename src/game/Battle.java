package game;

import actions.Action;
import actions.ActionType;
import pokemons.Pokemon;
import static utils.AnsiColours.*;

public class Battle {
    private final int numActionsPerTurn = 2;
    private final Pokemon player1;
    private final Pokemon player2;
    private final ActionSelector player1Selector;
    private final ActionSelector player2Selector;
    private final Boolean randomEnemy;

    public Battle(Pokemon player1, Pokemon player2,
                  ActionSelector player1Selector,
                  ActionSelector player2Selector,
                  boolean randomEnemy) {

        this.player1 = player1;
        this.player2 = player2;
        this.player1Selector = player1Selector;
        this.player2Selector = player2Selector;
        this.randomEnemy = randomEnemy;
    }

    // can be improved
    public String fightToTheDeath() {

        // Kollar om det är random eller vald pokemon som enemy
        if (randomEnemy) { printBattleRandom();}
        else { printBattleStart();}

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

//-----------------------------------------------------------------------------------------------------------------
    // Print methods for live battle

    // Choose a pokemon
    private void printBattleStart(){
        System.out.println("\nYou choose" + ANSI_YELLOW + player2 + ANSI_RESET + "\nStarting the battle....\n");
    }

    // Find a random pokemon
    private void printBattleRandom(){
        System.out.println("\nA wild" + ANSI_YELLOW + player2 + ANSI_RESET + " appeared!\n");
    }

    private void printPlayersStatus() {

    }

    private void printPlayersStatus(Pokemon player, Pokemon enemy) {
        System.out.println(player + " vs " + enemy + "\n");
    }
}
