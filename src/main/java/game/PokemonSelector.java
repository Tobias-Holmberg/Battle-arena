package game;

import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;

import java.util.Arrays;
import java.util.List;
import java.util.Random;


public class PokemonSelector {

    private final Random random;

    public PokemonSelector(Random random) {
        this.random = random;
    }

    public Pokemon getRandomPokemon() {
        int index = random.nextInt(PokemonSpecies.values().length);
        return PokemonSpecies.values()[index].create();
    }

    public List<PokemonSpecies> getPokemonSpeciesByType(ElementType type) {
        return Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == type)
                .toList();
    }



}

