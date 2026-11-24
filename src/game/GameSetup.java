package game;

import pokemons.Pokemon;

import java.util.Random;
import java.util.Scanner;

public class GameSetup {

    private final Scanner scanner;
    private final PokemonSelector pokemonSelector;
    private final ActionSelector playerActionSelector;
    private final ActionSelector enemyActionSelector;

    public GameSetup(Scanner scanner) {
        this.scanner = scanner;
        Random random = new Random();
        pokemonSelector = new PokemonSelector(random);
        playerActionSelector = new HumanActionSelector();
        enemyActionSelector = new RandomActionSelector(random);
    }

    public Battle createBattle() {
        printHeader("* Select a Pokémon Type *");
        Pokemon player = pokemonSelector.choosePlayerPokemon();
        printHeader("Next step is to choose a Pokémon-enemy");
        Pokemon enemy = pokemonSelector.selectRandomOrChoosePokemon();

        return new Battle(player, enemy, playerActionSelector, enemyActionSelector, pokemonSelector.isRandomEnemy());
    }

    private void printHeader(String header) {
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("\n" + header + "\n");
    }
}