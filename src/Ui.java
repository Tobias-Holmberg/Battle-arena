import game.Battle;
import game.GameRunner;
import game.GameSetup;
import java.util.Scanner;

public class Ui {

    static Scanner userInput = new Scanner(System.in);

//-----------------------------------------------------------------------------------------------

    private void printMainMenu() {
        System.out.println("\n⚔️ Welcome, Trainer, to the Battle Arena! ⚔️\n");
        System.out.println("1. Start a new game");
        System.out.println("2. Show results table");
        System.out.println("3. Exit the game\n");
    }

    public void runMainMenu() {
        boolean running = true;

        while (running) {
            printMainMenu();
            int input = validator.InputHelper.readIntInInterval("\nEnter your choice: ",
                    1, 3);

            switch (input) {
                case 1 -> startNewGame();
                case 2 -> showResults();
                case 3 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void startNewGame() {
        GameSetup gameSetup = new GameSetup(userInput);
        Battle battle = gameSetup.createBattle();
        GameRunner gameRunner = new GameRunner();
        gameRunner.run(battle);
    }

    private void showResults() {

    }
}
