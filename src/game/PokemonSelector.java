package game;

import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;
import validator.InputHelper;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class PokemonSelector {
    private final Random random;

    public PokemonSelector(Random random) {
        this.random = random;
    }

    public Pokemon choosePokemon() {
        ElementType pokemonType = choosePokemonType();
        List<PokemonSpecies> availablePokemonSpecies = getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.size() == 1) {
            return createPokemon(availablePokemonSpecies.get(0));
        }

        PokemonSpecies selectedSpecies = choosePokemonSpecies(availablePokemonSpecies);
        return createPokemon(selectedSpecies);
    }

    public Pokemon chooseEnemyPokemon() {
        System.out.println("1. Choose enemy Pokémon");
        System.out.println("2. Random enemy Pokémon");

        int choice = validator.InputHelper.readIntInInterval("Choice: ",1, 2);

        if (choice == 1) {
            return choosePokemon();
        } else {
            return getRandomPokemon();
        }
    }

    private Pokemon getRandomPokemon() {
        int index = random.nextInt(PokemonSpecies.values().length);
        return createPokemon(PokemonSpecies.values()[index]);
    }

    private ElementType choosePokemonType() {
        System.out.println("Choose Pokémon type:");
        for (ElementType type : ElementType.values()) {
            System.out.println("\t" + type);
        }
        return validator.InputHelper.chooseElementType("\nYour choice: ");
    }

    private List<PokemonSpecies> getPokemonSpeciesByType(ElementType type) {
        return Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == type)
                .toList();
    }

    private PokemonSpecies choosePokemonSpecies(List<PokemonSpecies> speciesList) {
        System.out.println("Choose your Pokémon:");

        for (int i = 0; i < speciesList.size(); i++) {
            System.out.println((i + 1) + ". " + speciesList.get(i));
        }

        int choice = validator.InputHelper.readIntInInterval("Choice: ",1, speciesList.size());
        return speciesList.get(choice - 1);
    }

    private Pokemon createPokemon(PokemonSpecies pokemonSpecies) {
        Pokemon pokemon = pokemonSpecies.create();
        System.out.println(pokemon);
        return pokemon;
    }

}
