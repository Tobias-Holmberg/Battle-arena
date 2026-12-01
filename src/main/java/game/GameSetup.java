package game;

import pokemons.Pokemon;

import java.util.Random;

import static utils.AnsiColours.ANSI_CYAN;
import static utils.AnsiColours.ANSI_YELLOW;

public class GameSetup {

    private final PokemonSelector pokemonSelector;
    private final ActionSelector playerActionSelector;
    private final ActionSelector enemyActionSelector;
    private final String playerName;

    public GameSetup(String playerName) {
        this.playerName = playerName;
        Random random = new Random();
        pokemonSelector = new PokemonSelector(random);
        playerActionSelector = new HumanActionSelector();
        enemyActionSelector = new RandomActionSelector(random);
    }

    public Battle createBattle() {
        printHeader("* Select your Pokémon Type *");
        Pokemon player = pokemonSelector.choosePlayerPokemon(ANSI_CYAN);
        player.setLabel(playerName + "'s");

        printHeader("* Choose a Pokémon-enemy *");
        Pokemon enemy = pokemonSelector.chooseEnemyPokemon(ANSI_YELLOW);
        enemy.setLabel("Enemy's");

        return new Battle(player, enemy, playerActionSelector, enemyActionSelector);
    }

    private void printHeader(String header) {
        System.out.println("\n------------------------------------------------------------------------------------");
        System.out.println(header + "\n");
    }
}
