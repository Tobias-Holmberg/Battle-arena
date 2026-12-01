package ui;

import game.Battle;
import game.GameRunner;
import game.GameSetup;
import game.PokemonSelector;
import network.GameServer;
import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;
import utils.AnsiColours;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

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
        PokemonSelectionMenu selecton =
                new PokemonSelectionMenu(gameSetup.getPokemonSelector());

        Pokemon player = selecton.choosePokemon(AnsiColours.ANSI_CYAN);
        Pokemon enemy = selecton.chooseEnemyPokemon(AnsiColours.ANSI_YELLOW);

        Battle battle = gameSetup.createBattle(player, enemy);

        GameRunner gameRunner = new GameRunner(playerName);
        gameRunner.run(battle);
    }

    private void showResults() {
        Path historyFile = Path.of(GameServer.HISTORY_FILENAME);

        try (BufferedReader in = Files.newBufferedReader(historyFile, StandardCharsets.UTF_8)) {

            String header = in.readLine();
            String separator = in.readLine();
            String firstResult;
            //skip empty lines
            do {
                firstResult = in.readLine();
            } while (firstResult != null && firstResult.isBlank());

            if (firstResult == null) {
                System.out.println("No match results available yet.");
                return;
            }

            if (header != null) System.out.println(header);
            if (separator != null) System.out.println(separator);
            System.out.println(firstResult);

            String line;
            while ((line = in.readLine()) != null) {
                if (!line.isBlank()) {
                    System.out.println(line);
                }
            }

        } catch (NoSuchFileException e) {
            System.out.println("No history file found.");
        } catch (IOException e) {
            System.out.println("An error occurred while reading the history file: " + e.getMessage());
        }
    }
}
