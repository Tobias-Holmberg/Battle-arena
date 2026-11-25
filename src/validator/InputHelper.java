package validator;

import pokemons.ElementType;

import java.util.Scanner;

public class InputHelper {

    private final static Scanner scanner = new Scanner(System.in);


    public static int readIntInInterval(String prompt, int minValue, int maxValue) {
        String input;
        int number;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            try {
                number = Integer.parseInt(input);
                if (number >= minValue && number <= maxValue) {
                    return number;
                }
                System.out.println("Number should be in interval [" + minValue
                        + ", " + maxValue + "], try again");
            } catch (NumberFormatException e) {
                System.out.println("Cannot convert to integer, try again");
            }
        }
    }

    public static ElementType chooseElementType(String prompt) {
        while (true) {
            System.out.print(prompt);

            String input = scanner.nextLine().trim().toUpperCase();

            try {
                return ElementType.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown type, try again.");
            }
        }
    }

    public static String readUserName(String prompt, int maxLength) {
        String name;
        while (true) {
            System.out.print(prompt + " (<= " + maxLength + " char): ");
            name = scanner.nextLine().trim();
            if (!name.isBlank() && name.length() <= maxLength) {
                return name;
            }
            System.out.println("Only non-empty names, max " + maxLength + " char are allowed, try again.");
        }
    }
}
