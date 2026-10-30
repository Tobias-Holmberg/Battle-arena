package game;

import actions.Action;
import pokemon.Pokemon;

public class Battle {
    Pokemon player;
    Pokemon enemy;

    public Battle(Pokemon player, Pokemon enemy) {
        this.player = player;
        this.enemy = enemy;
    }

    public boolean fightToTheDeath(){
        while(player.getCurrentHealth() > 0 && enemy.getCurrentHealth() > 0){
            playTurn(player, enemy, false);
            if (enemy.getCurrentHealth() == 0){
                break;
            }
            playTurn(enemy, player, true);
        }
        return enemy.getCurrentHealth() == 0;
    }

    // should be improved
    private void playTurn(Pokemon player, Pokemon enemy, boolean playRandom){
        Action action = player.getActions().get(0); // should be possible to choose from the list
        System.out.println("Pokemon " + player.getName() + "(" + player.getCurrentHealth()
                + " HP) attacks pokemon " + enemy.getName() + "(" + enemy.getCurrentHealth()
                + " HP) with " + action.getDescription() + ".");
        action.execute(player, enemy);
        System.out.println("Pokemon " + enemy.getName() + " has " + enemy.getCurrentHealth()
                + " HP left.");



    }
}
