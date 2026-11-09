import pokemons.ElementType;
import pokemons.Pinsir;
import pokemons.Pokemon;
import pokemons.PokemonSpecies;

public class Ui {

    //  Main Meny
    public static void mainMenyUiInfo() {
        System.out.println("⚔️ Welcome, Trainer, to the Battle Arena! ⚔️\n");
        System.out.println("1. Select a Pokémon to fight with");
        System.out.println("2. Create and register your own Pokémon");
        System.out.println("3. Find a Pokémon to battle");
        System.out.println("4. Heal all your Pokémon");
        System.out.println("5. Exit the game");
        System.out.print("\nEnter your choice: ");
    }
    public static void mainMenyUi() {
        mainMenyUiInfo();
        int input = InputHelper.checkNumInput();
        switch(input){
            case 1->{choosePokemon();}       // Choice existing Pokemon searchPokemon();
            case 2->{}                       //  Don't accept number as string to Reg
            case 3->{System.out.println("3");} //Play  //findPokemond();
            case 4->{} //Heal  //Heals()
            case 5->{} //Exit  //exit();
            default -> {} //Error msg
        }
    }
//-----------------------------------------------------------------------------------------------

    // Options 1
    public static void choosePokemonInfo() {
        System.out.print("\nEnter your choice: ");
    }

    public static void choosePokemon() {

        choosePokemonInfo();
        ElementType type = InputHelper.checkElementType();

        switch (type) {
            case BUG -> {System.out.println("Bug test");}
            case DARK -> {}
            case DRAGON -> {}
            case ELECTRIC -> {}
            case FIGHTING -> {}
            case FIRE -> {}
            case FLYING -> {}
            case GHOST -> {}
            case GRASS -> {}
            case GROUND -> {}
            case ICE -> {}
            case NORMAL -> {}
            case POISON -> {}
            case PSYCHIC -> {}
            case ROCK -> {}
            case STEEL -> {}
            case WATER -> {}
            default -> {}
        }
    }







/*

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
