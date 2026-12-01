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

    public PokemonSelector getPokemonSelector() {
        return pokemonSelector;
    }

    public Battle createBattle(Pokemon player, Pokemon enemy) {
        player.setLabel(playerName + "'s");
        enemy.setLabel("Enemy's");
        return new Battle(player, enemy, playerActionSelector, enemyActionSelector);
    }

}
