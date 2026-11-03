package game;

import actions.Action;
import actions.Attack;
import pokemons.Pokemon;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
    private static final Scanner SCANNER = new Scanner(System.in);
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = " \u001B[32m";
    public static final String ANSI_YELLOW = " \u001B[33m";

    private Pokemon player1;
    private Pokemon player2;
    private Random random = new Random();

    public Battle(Pokemon player, Pokemon enemy) {
        this.player1 = player;
        this.player2 = enemy;
    }

    public boolean fightToTheDeath(){
        System.out.println("\nStarting the battle between " + ANSI_GREEN + player1 + ANSI_RESET
                + " and " + ANSI_YELLOW + player2 + ANSI_RESET + "\n");
        int round = 0;
        while(player1.getCurrentHealth() > 0 && player2.getCurrentHealth() > 0){
            round ++;
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("Round " + round + "\n" + ANSI_GREEN);
            playTurn(player1, player2, false);
            if (player2.getCurrentHealth() == 0){
                System.out.println(ANSI_RESET);
                break;
            }
            System.out.println(ANSI_YELLOW);
            playTurn(player2, player1, true);
            System.out.println(ANSI_RESET);
        }
        return player2.getCurrentHealth() == 0;
    }

    // should be improved
    private void playTurn(Pokemon player, Pokemon enemy, boolean playRandom){
        boolean hasAttacked = false;
        List <Action> actions = getAvailableActionsList(player,false);

        Action action = chooseAction(actions, playRandom);
        if (action instanceof Attack){
            hasAttacked = true;
        }
        action.execute(player,enemy);
        System.out.println(player + " vs " + enemy + "\n");

        if (!hasAttacked) {
            actions = getAvailableActionsList(player,true);
        } else {
            actions = getAvailableActionsList(player,false);
        }
        action = chooseAction(actions, playRandom);
        action.execute(player,enemy);
        System.out.println(player + " vs " + enemy + "\n");
    }

    public List <Action> getAvailableActionsList (Pokemon pokemon, boolean isAttack) {
        List <Action> actions = pokemon.getActions().stream()
                .filter(action -> action.getManaCost() <= pokemon.getCurrentMana())
                .toList();
        if (isAttack){
            actions = actions.stream()
                    .filter(action -> action instanceof Attack)
                    .toList();
        }
        return actions;
    }

    public Action chooseAction(List<Action> actions, boolean playRandom) {
        if (playRandom) {
            return chooseRandomActionFromList(actions);
        }
        return chooseActionFromList(actions);
    }

    public Action chooseRandomActionFromList (List<Action> actions){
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

    private int readIntInInterval(String prompt, int minValue, int maxValue){
        String input;
        int number;
        while (true){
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
