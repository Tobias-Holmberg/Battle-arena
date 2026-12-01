package ui;

import game.Battle;
import game.GameRunner;
import game.GameSetup;
import network.GameServer;

import java.io.*;

public class Ui {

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
            int input = validator.InputHelper.readIntInInterval("Enter your choice: ",
                    1, 3);

            switch (input) {
                case 1 -> startNewGame();
                case 2 -> showResults();
                case 3 -> {
                    running = false;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void startNewGame() {
        String playerName = validator.InputHelper.readUserName("\nEnter your name", 15);
        GameSetup gameSetup = new GameSetup(playerName);
        Battle battle = gameSetup.createBattle();
        GameRunner gameRunner = new GameRunner(playerName);
        gameRunner.run(battle);
    }

    private void showResults() {
        if (!GameServer.hasMatchResults()) {
            System.out.println("No match results available yet.");
            return;
        }

        try (BufferedReader in = new BufferedReader(new FileReader(GameServer.HISTORY_FILENAME))) {
            String line;

            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No history file found.");
        } catch (IOException e) {
            System.out.println("An error occurred while reading the history file: " + e.getMessage());
        }
    }
}
