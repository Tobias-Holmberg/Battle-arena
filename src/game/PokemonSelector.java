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
    private boolean randomEnemy;

    public PokemonSelector(Random random) {
        this.random = random;
    }


    private Pokemon getRandomPokemon() {
        int index = random.nextInt(PokemonSpecies.values().length);
        return createPokemon(PokemonSpecies.values()[index],false);
    }


    private List<PokemonSpecies> getPokemonSpeciesByType(ElementType type) {
        return Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == type)
                .toList();
    }

//----------------------------------------------------------------------------------------------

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

//----------------------------------------------------------------------------------------------

    // Meny för Pokemon där det finns flera av samma type
    private PokemonSpecies choosePokemonSpecies(List<PokemonSpecies> speciesList, ElementType pokemonType) {
        System.out.println("\nChoose your " + pokemonType.getDisplayName() + " Pokémon!");

        for (int i = 0; i < speciesList.size(); i++) {
            System.out.println((i + 1) + ". " + speciesList.get(i));
        }

        int choice = validator.InputHelper.readIntInInterval("Choice: ",1, speciesList.size());
        return speciesList.get(choice - 1);
    }
//----------------------------------------------------------------------------------------------

    // Skapar pokemon och skriver ut stats kanske ändra
    private Pokemon createPokemon(PokemonSpecies pokemonSpecies, boolean showInfo) {

        Pokemon pokemon = pokemonSpecies.create();

        if (showInfo) {
            System.out.println("\nYou choose " + pokemon);
        }

        return pokemon;
    }

//--------------------------------------------------------------------------------------------------------

    // Player choose their own Pokemon
    public Pokemon choosePlayerPokemon(){

        ElementType pokemonType = choosePokemonType();

        List<PokemonSpecies> availablePokemonSpecies = getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.size() == 1) {
            return createPokemon(availablePokemonSpecies.get(0), true);
        }

        PokemonSpecies selectedSpecies = choosePokemonSpecies(availablePokemonSpecies,pokemonType);
        return createPokemon(selectedSpecies, true);
    }

    // Player choose own Enemy Pokemon
    private Pokemon chooseEnemyPokemon(){

        ElementType pokemonType = choosePokemonType();

        List<PokemonSpecies> availablePokemonSpecies = getPokemonSpeciesByType(pokemonType);

        if (availablePokemonSpecies.size() == 1) {
            return createPokemon(availablePokemonSpecies.get(0), false);
        }

        PokemonSpecies selectedSpecies = choosePokemonSpecies(availablePokemonSpecies, pokemonType);
        return createPokemon(selectedSpecies, false);
    }

    // Checks if user selected random Pokemon or choose the enemy pokemon
    public Pokemon selectRandomOrChoosePokemon() {
        System.out.println("1. Choose enemy Pokémon");
        System.out.println("2. Random enemy Pokémon");

        int choice = validator.InputHelper.readIntInInterval("Choice: ",1, 2);

        if (choice == 1) {
            randomEnemy = false;
            return chooseEnemyPokemon();
        } else {
            randomEnemy = true;
            return getRandomPokemon();
        }
    }

    // Getter för att skriva ut rätt meny val i Battle
    public boolean isRandomEnemy(){
        return randomEnemy;
    }
}
