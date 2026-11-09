import pokemons.ElementType;

import java.util.Scanner;

public class InputHelper {

    private static final String OUTBOUND_NUM_INPUT_ = "Error: Invalid input. Enter a number 1-3";
    private static final String INVALID_NUM_INPUT_ = "Error: Invalid input. Enter a number";
    private static final String INVALID_ELEMENT_INPUT_ = "Error: Invalid input. Enter a valid Element";

    static final Scanner userInput = new Scanner(System.in);



    public static ElementType checkElementType() {

        while (true) {
            String input = userInput.nextLine().trim();

            for (ElementType type : ElementType.values()) {
                if (type.getDisplayName().equalsIgnoreCase(input)) {
                    return type;
                }
            }
            System.out.println(INVALID_ELEMENT_INPUT_);
        }
    }




    public static int checkNumInput(){
        String input = userInput.nextLine().trim();
        try {
            return Integer.parseInt(input);
        }
        catch (NumberFormatException e){
            System.out.println(INVALID_NUM_INPUT_);
            return -1;
        }
    }
}
