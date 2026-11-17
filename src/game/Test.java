package game;

import pokemons.Bulbasaur;
import pokemons.Charmander;
import pokemons.Cubone;
import pokemons.Pokemon;

import java.util.Random;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Pokemon player = new Cubone(); //Bulbasaur();
        Pokemon enemy = new Charmander();

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        ActionSelector playerSelector = new HumanActionSelector(scanner);
        ActionSelector enemySelector = new RandomActionSelector(random);
        Battle battle = new Battle(player, enemy, playerSelector, enemySelector);
        if (battle.fightToTheDeath()){
            System.out.println("Player has won!");
        } else {
            System.out.println("Enemy has won!");
        }

        scanner.close();
    }
}
