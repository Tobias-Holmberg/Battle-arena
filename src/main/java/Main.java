import ui.Ui;

import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {

        try {
            Ui ui = new Ui();
            ui.runMainMenu();
        }
        catch (NoSuchElementException _) {

        }
        finally {
            System.out.println("Exiting program...");
        }
    }
}
