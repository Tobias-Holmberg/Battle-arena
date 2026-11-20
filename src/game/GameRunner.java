package game;

import network.GameClient;

public class GameRunner {

    public void run(Battle battle) {
        String result = battle.fightToTheDeath();

        System.out.println(result);

        GameClient client = new GameClient();
        // Save result to results table
        client.startClient("test", result);
    }
}
