package validator;

import pokemons.ElementType;

import java.util.Locale;
import java.util.Scanner;

public class InputHelper {

    private static final Scanner SCANNER = new Scanner(System.in);


    public static int readIntInInterval(String prompt, int minValue, int maxValue) {

        if (maxValue < minValue) {
            throw new IllegalArgumentException("Maximum value cannot be less than minimum value.");
        }

        String input;
        int number;
        while (true) {
            System.out.print(prompt);
            input = SCANNER.nextLine().trim();
            try {
                number = Integer.parseInt(input);
                if (number >= minValue && number <= maxValue) {
                    return number;
                }
                System.out.println("Please enter a number between " + minValue
                        + " and " + maxValue);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static ElementType chooseElementType(String prompt) {
        while (true) {
            System.out.print(prompt);

            String input = SCANNER.nextLine().trim().toUpperCase(Locale.ROOT);

            try {
                return ElementType.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Pokémon type. Please try again.");
            }
        }
    }

    public static String readUserName(String prompt, int maxLength) {
        if (maxLength < 1) {
            throw new IllegalArgumentException(
                    "Maximum name length must be greater than zero.");
        }

        String name;
        while (true) {
            System.out.print(prompt + " (max " + maxLength + " characters): ");
            name = SCANNER.nextLine().trim();
            if (!name.isBlank() && name.length() <= maxLength) {
                return name;
            }
            System.out.println("Only non-empty names, max " + maxLength + " characters are allowed, try again.");
        }
    }
}
