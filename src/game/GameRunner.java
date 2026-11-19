package game;

public class GameRunner {
    public void run(Battle battle) {
        if (battle.fightToTheDeath()){
            System.out.println("Player has won!");
        } else {
            System.out.println("Enemy has won!");
        }

        // Display result
        // Save result to results table
    }
}
