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

import java.io.*;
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
        PokemonSelector selector = gameSetup.getPokemonSelector();

        printSetupHeader("* Select your Pokémon Type *");
        Pokemon player = choosePokemon(selector, AnsiColours.ANSI_CYAN);

        printSetupHeader("* Choose a Pokémon-enemy *");
        Pokemon enemy = chooseEnemyPokemon(selector, AnsiColours.ANSI_YELLOW);

        Battle battle = gameSetup.createBattle(player, enemy);

        GameRunner gameRunner = new GameRunner(playerName);
        gameRunner.run(battle);
    }

    private Pokemon choosePokemon(PokemonSelector selector, String pokemonColour) {

        ElementType pokemonType = choosePokemonType();
        List<PokemonSpecies> availablePokemonSpecies = selector.getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.isEmpty()) {
            System.out.println("No available Pokémons of this type");
            return choosePokemon(selector, pokemonColour);
        }

        Pokemon pokemon;
        if (availablePokemonSpecies.size() == 1) {
            pokemon = availablePokemonSpecies.get(0).create();
        } else {
            PokemonSpecies selectedSpecies = choosePokemonSpecies(availablePokemonSpecies);
            pokemon = selectedSpecies.create();
        }

        pokemon.setAnsiColourCode(pokemonColour);

        System.out.println("\nYou chose Pokémon " + pokemon);
        return pokemon;
    }

    // Method displays Pokémon element
    private ElementType choosePokemonType() {

        int count = 0;

        for (ElementType type : ElementType.values()) {
            count ++;
            System.out.printf("%-20s", "* " + type);
            if(count % 4 == 0){
                System.out.println();
            }
        }
        return validator.InputHelper.chooseElementType("\n\nEnter type: ");
    }

    private PokemonSpecies choosePokemonSpecies(List<PokemonSpecies> speciesList) {
        if (speciesList.isEmpty()) {
            throw new IllegalArgumentException("Empty Pokémon species list.");
        }

        System.out.println("\nChoose your " + speciesList.get(0).getType() + " Pokémon!");

        for (int i = 0; i < speciesList.size(); i++) {
            System.out.println((i + 1) + ". " + speciesList.get(i));
        }

        int choice = validator.InputHelper.readIntInInterval("\nChoice: ",1, speciesList.size());
        return speciesList.get(choice - 1);
    }

    private Pokemon chooseEnemyPokemon(PokemonSelector selector, String pokemonColour) {
        System.out.println("1. Choose enemy Pokémon");
        System.out.println("2. Random enemy Pokémon");

        int choice = validator.InputHelper.readIntInInterval("\nChoice: ",1, 2);

        Pokemon enemy = choice == 1
            ? choosePokemon(selector, pokemonColour)
            : selector.getRandomPokemon();

        enemy.setAnsiColourCode(pokemonColour);
        if (choice == 2) {
            System.out.println("\nA wild " + enemy  + " appeared!");
        }
        return enemy;
    }

    private void printSetupHeader(String header) {
        System.out.println("\n------------------------------------------------------------------------------------");
        System.out.println(header + "\n");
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
