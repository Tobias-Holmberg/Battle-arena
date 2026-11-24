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

    public Pokemon choosePokemon() {

        ElementType pokemonType = choosePokemonType();
        List<PokemonSpecies> availablePokemonSpecies = getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.isEmpty()) {
            System.out.println("No available Pokémons of this type");
            return choosePokemon();
        }

        if (availablePokemonSpecies.size() == 1) {
            return createPokemon(availablePokemonSpecies.get(0));
        }

        PokemonSpecies selectedSpecies = choosePokemonSpecies(availablePokemonSpecies);
        return createPokemon(selectedSpecies);
    }

    //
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

    //
    private Pokemon getRandomPokemon() {
        int index = random.nextInt(PokemonSpecies.values().length);
        return createPokemon(PokemonSpecies.values()[index]);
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
        return validator.InputHelper.chooseElementType("\nEnter type: ");
    }

    //
    private List<PokemonSpecies> getPokemonSpeciesByType(ElementType type) {
        return Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == type)
                .toList();
    }

    //
    private PokemonSpecies choosePokemonSpecies(List<PokemonSpecies> speciesList) {
        System.out.println("Choose your Pokémon:");

        for (int i = 0; i < speciesList.size(); i++) {
            System.out.println((i + 1) + ". " + speciesList.get(i));
        }

        int choice = validator.InputHelper.readIntInInterval("Choice: ",1, speciesList.size());
        return speciesList.get(choice - 1);
    }

    // Ändra denna
    private Pokemon createPokemon(PokemonSpecies pokemonSpecies) {

        Pokemon pokemon = pokemonSpecies.create();

        System.out.println(pokemon);

        return pokemon;
    }

}
