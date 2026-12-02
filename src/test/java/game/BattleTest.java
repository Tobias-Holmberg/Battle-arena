package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Charmander;
import pokemons.Pokemon;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class BattleTest {
    private Pokemon player1;
    private Pokemon player2;

    private ActionSelector player1Selector;
    private ActionSelector player2Selector;

    private Battle battle;

    @BeforeEach
    void setUp() {
        player1 = new Charmander();
        player2 = new Bulbasaur();
        player1Selector = new RandomActionSelector(new Random());
        player2Selector = new RandomActionSelector(new Random());

        battle = new Battle(player1, player2, player1Selector, player2Selector);
    }

    @Test
    void afterBattleOnlyOnePokemonShouldBeAlive() {
        assertTrue(player1.isAlive());
        assertTrue(player2.isAlive());

        battle.fightToTheDeath();

        assertNotEquals(player1.isAlive(), player2.isAlive());
    }

    @Test
    void battleResultContainsWinIfPlayer1IsAliveAndLossOtherwise() {
        String battleResult = battle.fightToTheDeath();
        if (player1.isAlive()) {
            assertTrue(battleResult.contains("WIN"));
            assertFalse(player2.isAlive());
        } else {
            assertTrue(battleResult.contains("LOSS"));
            assertTrue(player2.isAlive());
        }
    }

    @Test
    void fightToTheDeathThrowsIllegalStateExceptionIfPlayer1IsDeadBeforeBattle() {
        player1.takeDamage(player1.getCurrentHealth());
        assertThrows(IllegalStateException.class, () -> battle.fightToTheDeath());
    }

    @Test
    void fightToTheDeathThrowsIllegalStateExceptionIfPlayer2IsDeadBeforeBattle() {
        player2.takeDamage(player2.getCurrentHealth());
        assertThrows(IllegalStateException.class, () -> battle.fightToTheDeath());
    }

    @Test
    void fightToTheDeathThrowsIllegalStateExceptionIfBothPokemonAreDeadBeforeBattle() {
        player1.takeDamage(player1.getCurrentHealth());
        player2.takeDamage(player2.getCurrentHealth());
        assertThrows(IllegalStateException.class, () -> battle.fightToTheDeath());
    }


}
