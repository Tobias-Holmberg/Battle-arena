package ui;

import game.PokemonSelector;
import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;
import validator.InputHelper;

import java.util.List;

public class PokemonSelectionMenu {
    private final PokemonSelector selector;

    public PokemonSelectionMenu(PokemonSelector selector) {
        this.selector = selector;
    }

    public Pokemon choosePokemon(String colour) {
        printHeader("* Select your Pokémon Type *");

        while (true) {
            ElementType type = choosePokemonType();
            List<PokemonSpecies> species = selector.getPokemonSpeciesByType(type);

            if (species.isEmpty()) {
                System.out.println("No Pokémon of this type are available. Choose another type.");
                continue;
            }

            Pokemon pokemon = species.size() == 1
                    ? species.get(0).create()
                    : choosePokemonSpecies(species).create();

            pokemon.setAnsiColourCode(colour);
            System.out.println("\nYou chose Pokémon " + pokemon);
            return pokemon;
        }
    }

    public Pokemon chooseEnemyPokemon(String colour) {
        printHeader("* Choose a Pokémon-enemy *");
        System.out.println("1. Choose enemy Pokémon");
        System.out.println("2. Random enemy Pokémon");

        int choice = InputHelper.readIntInInterval("\nChoice: ", 1, 2);

        if (choice == 1) {
            return choosePokemon(colour);
        }

        Pokemon enemy = selector.getRandomPokemon();
        enemy.setAnsiColourCode(colour);
        System.out.println("\nA wild " + enemy + " appeared!");
        return enemy;
    }

    private ElementType choosePokemonType() {
        int count = 0;
        for (ElementType type : ElementType.values()) {
            count++;
            System.out.printf("%-20s", "* " + type);
            if (count % 4 == 0) {
                System.out.println();
            }
        }
        return InputHelper.chooseElementType("\n\nEnter type: ");
    }

    private PokemonSpecies choosePokemonSpecies(List<PokemonSpecies> species) {
        if (species.isEmpty()) {
            throw new IllegalArgumentException("Empty Pokémon species list.");
        }

        System.out.println("\nChoose your " + species.get(0).getType() + " Pokémon!");
        for (int i = 0; i < species.size(); i++) {
            System.out.println((i + 1) + ". " + species.get(i));
        }

        int choice = InputHelper.readIntInInterval("\nChoice: ", 1, species.size());
        return species.get(choice - 1);
    }

    private void printHeader(String text) {
        System.out.println("\n------------------------------------------------------------------------------------");
        System.out.println(text + "\n");
    }
}