package game;

import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;

import java.util.Arrays;
import java.util.List;
import java.util.Random;


public class PokemonSelector {

    private final Random random;
    private boolean randomEnemy;

    public PokemonSelector(Random random) {
        this.random = random;
    }

    public Pokemon choosePlayerPokemon(String pokemonColour) {

        ElementType pokemonType = choosePokemonType();
        List<PokemonSpecies> availablePokemonSpecies = getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.isEmpty()) {
            System.out.println("No available Pokémons of this type");
            return choosePlayerPokemon(pokemonColour);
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
  
    public Pokemon chooseEnemyPokemon(String pokemonColour) {
        System.out.println("1. Choose enemy Pokémon");
        System.out.println("2. Random enemy Pokémon");

        int choice = validator.InputHelper.readIntInInterval("\nChoice: ",1, 2);

        if (choice == 1) {
            return choosePlayerPokemon(pokemonColour);
        } else {
            return getRandomPokemon(pokemonColour);
        }
    }
  
    //
    private Pokemon getRandomPokemon(String pokemonColour) {
        int index = random.nextInt(PokemonSpecies.values().length);
        Pokemon pokemon = PokemonSpecies.values()[index].create();
        pokemon.setAnsiColourCode(pokemonColour);
        System.out.println("\nA wild " + pokemon  + " appeared!");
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

    private List<PokemonSpecies> getPokemonSpeciesByType(ElementType type) {
        return Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == type)
                .toList();
    }

    //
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

}

