package game;

import pokemons.Pokemon;

import java.util.Random;

public class GameSetup {

    private final PokemonSelector pokemonSelector;
    private final ActionSelector playerActionSelector;
    private final ActionSelector enemyActionSelector;

    public GameSetup() {
        Random random = new Random();
        pokemonSelector = new PokemonSelector(random);
        playerActionSelector = new HumanActionSelector();
        enemyActionSelector = new RandomActionSelector(random);
    }

    public Battle createBattle() {
        printHeader("* Select a Pokémon Type *");
        Pokemon player = pokemonSelector.choosePokemon();
        printHeader("* Choose a Pokémon-enemy *");
        Pokemon enemy = pokemonSelector.chooseEnemyPokemon();
        return new Battle(player, enemy, playerActionSelector, enemyActionSelector);
    }

    private void printHeader(String header) {
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("\n" + header + "\n");
    }
}


// Snygga till utskrift