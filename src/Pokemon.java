import java.util.Scanner;

public class Pokemon extends Mana {
    public Pokemon(String name, String type, int maxHealth, int currentHealth, int maxMana, int currentMana) {
        super(name, type, maxHealth, currentHealth, maxMana, currentMana);
    }

    static Scanner PokemonName = new Scanner(System.in);

    @Override
    public void setName(String name) {

        System.out.println("Enter yours Pokemon name: ");
        String userName = PokemonName.nextLine();
        assignName(userName);
    }
    @Override
    public void setType(String type) {

        System.out.println("Enter yours Pokemon type: ");
        String userType = PokemonName.nextLine();
        assignType(userType);
    }

}
