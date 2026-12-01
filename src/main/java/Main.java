import ui.Ui;

import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        try {
            Ui ui = new Ui();
            ui.runMainMenu();
        } catch (NoSuchElementException e) {
            System.out.println("Input stream closed.");
        } finally {
            System.out.println("Exiting program...");
        }
    }
}
