import game.Battle;
import game.GameRunner;
import game.GameSetup;
import pokemons.ElementType;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class Ui {

    static Scanner userInput = new Scanner(System.in);

//-----------------------------------------------------------------------------------------------

    private void printMainMenu() {
        System.out.println("\n⚔️ Welcome, Trainer, to the Battle Arena! ⚔️\n");
        System.out.println("1. Start a new game");
        System.out.println("2. Show results table");
        System.out.println("3. Exit the game\n");
    }

    public void runMainMenu() {
        boolean running = true;

        while (running) {
            printMainMenu();
            int input = validator.InputHelper.readIntInInterval("\nEnter your choice: ",
                    1, 3);

            switch (input) {
                case 1 -> startNewGame();
                case 2 -> showResults();
                case 3 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void startNewGame() {
        GameSetup gameSetup = new GameSetup(userInput);
        Battle battle = gameSetup.createBattle();
        GameRunner gameRunner = new GameRunner();
        gameRunner.run(battle);
    }

    private void showResults() {

    }






    public static void mainMenyUiInfo() {
        System.out.println("⚔️ Welcome, Trainer, to the Battle Arena! ⚔️\n");
        //System.out.println("1. Create and register your own Pokémon");
        System.out.println("2. Select a Pokémon to fight with");
        System.out.println("3. Find a Pokémon to battle");
        //System.out.println("4. Heal all your Pokémon");
        System.out.println("5. Exit the game");
        //System.out.print("\nEnter your choice: ");
    }
    public static void mainMenyUi() {
        mainMenyUiInfo();
        int input = validator.InputHelper.readIntInInterval("\nEnter your choice: ", 1, 5);
        switch(input){
            case 1->{}
            case 2->{choosePokemon();} // Choice existing Pokemon searchPokemon();
            case 3->{} //Play  //findPokemond();
            case 4->{} //Heal  //Heals()
            case 5->{} //Exit  //exit();
            default -> {} //Error msg
        }
    }

    private static Pokemon choosePokemon() {
        System.out.println("Choose pokémon type:");
        for (ElementType elementType : ElementType.values()) {
            System.out.println(elementType);
        }
        ElementType pokemonType;

        while (true) {
            System.out.print("Your choice: ");
            String input = userInput.nextLine().trim().toUpperCase();
            try {
                pokemonType = Enum.valueOf(ElementType.class, input);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown type, try again.");
            }
        }

        ElementType finalPokemonType = pokemonType;
        List<PokemonSpecies> pokemonsList = Arrays.stream(PokemonSpecies.values())
                .filter(pokemonSpecies -> pokemonSpecies.getType() == finalPokemonType)
                .toList();
        if (pokemonsList.size() == 1) {
            Pokemon userPokemon = pokemonsList.get(0).create();
            System.out.println(userPokemon);
            return userPokemon;
        }
        for (int i = 0; i < pokemonsList.size(); i++) {
            System.out.println((i + 1) + ". " + pokemonsList.get(i));
        }

        int index = validator.InputHelper.readIntInInterval("Choice: ",0,pokemonsList.size());
        Pokemon userPokemon = pokemonsList.get(index-1).create();
        System.out.println(userPokemon);
        return userPokemon;
    }











    /*
//-----------------------------------------------------------------------------------------------



    public static void PokemonsInfo() {
        System.out.println("1. Fire ");
        System.out.println("2. Grass");
        System.out.println("3. Water");
        System.out.println("4. ");
        System.out.println("5. Exit the game");
        System.out.print("\nEnter your choice: ");
    }

    public static void switchtype() {

        String input = userInput.nextLine();// ändra sen
        switch (input) { // Type Enum
            case "Bug" -> {}
            case "Dark" -> {}
            case "Dragon" -> {}
            case "Electric" -> {}
            case "Fighting" -> {}
            case "Fire" -> {}
            case "Flying" -> {}
            case "Ghost" -> {}
            case "Grass" -> {}
            case "Ground" -> {}
            case "Ice" -> {}
            case "Normal" -> {}
            case "Poison" -> {}
            case "Psychic" -> {}
            case "Rock" -> {}
            case "Steel" -> {}
            case "Water" -> { }// Skpar objekt Vaporeon
            default -> {}
        }
    }





//-----------------------------------------------------------------------------------------------

    public static void registerPokemonInfo() {
        System.out.println("1. Give your Pokémon a name");      //Lop tills man får ett namn
        System.out.println("2. Assign a type");                 //Lop tills man får en giltig type
        System.out.println("3. Pick your Pokémon’s attacks");   //Behöver en arraylist med olika attacker per element
        System.out.println("4. Select a defensive trait");      //Behöver en arraylist med olika defensive per element
        System.out.print("Choose an option: ");
    }

    public static void registerPokemonUi() {
        registerPokemonInfo();
        int input = userInput.nextInt();
        switch(input){
            case 1->{}
            case 2->{}
            case 3->{}
            case 4->{}
            default -> {}
        }
    }

//-----------------------------------------------------------------------------------------------

    public static void combatUiInfo() {
        System.out.println("1. Attack");
        System.out.println("2. Deffance");
        System.out.println("3. ");
        System.out.println("4. Heal");
        System.out.println("Select your next move: ");
    }
    public static void combatUi() {
        combatUiInfo();
        int input = userInput.nextInt();
        switch(input){
            case 1->{}
            case 2->{}
            case 3->{}
            case 4->{}
            default -> {}
        }
    }

//-----------------------------------------------------------------------------------------------

    public static void attackInfoUi() {
        System.out.println("1. Name");
        System.out.println("2. Name2");
        System.out.println("3. Name3 ");
        System.out.println("Select your attack: ");
    }
    public static void attackUi() {
        attackInfoUi();
        int input = userInput.nextInt();
        switch(input){
            case 1->{}
            case 2->{}
            case 3->{}
            default -> {}
        }
    }

//-----------------------------------------------------------------------------------------------

    public static void defenseInfoUi() {
        System.out.println("1. defense");
        System.out.println("2. defense");
        System.out.println("3. defense ");
        System.out.println("Select your defense: ");
    }
    public static void defenseUi() {
        defenseInfoUi();
        int input = userInput.nextInt();
        switch(input){
            case 1->{}
            case 2->{}
            case 3->{}
            default -> {}
        }
    }
//-----------------------------------------------------------------------------------------------
    public static void healInfoUi() {
        System.out.println("1. Small");
        System.out.println("2. medium");
        System.out.println("3. Large ");
        System.out.println("Select your heal: ");
    }
    public static void healUi() {
        healInfoUi();
        int input = userInput.nextInt();
        switch(input){
            case 1->{}
            case 2->{}
            case 3->{}
            default -> {}
        }
    }

     */

}
