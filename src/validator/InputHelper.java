package validator;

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
}
