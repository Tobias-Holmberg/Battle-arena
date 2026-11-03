package game;

import pokemon.Bulbasaur;
import pokemon.Charmander;
import pokemon.Pokemon;

public class Test {
    public static void main(String[] args) {
        Pokemon player = new Bulbasaur();
        Pokemon enemy = new Charmander();
        Battle battle = new Battle(player, enemy);
        if (battle.fightToTheDeath()){
            System.out.println("Player has won!");
        } else {
            System.out.println("Enemy has won!");
        }
    }
}
