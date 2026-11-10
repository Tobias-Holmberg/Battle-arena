package test;

import actions.Heal;
import actions.HealPortionType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Charmander;
import pokemons.Pokemon;

import static org.junit.jupiter.api.Assertions.*;

public class HealTest {
    private Heal heal;
    private HealPortionType portion;
    private Pokemon player;
    private Pokemon enemy;

    @BeforeEach
    void setUp(){
        portion = HealPortionType.LARGE;
        heal = new Heal(portion);
        player = new Bulbasaur();
        enemy = new Charmander();
    }

    @Test
    void healShouldAlwaysAddHPbyPortion(){
        player.takeDamage(player.getCurrentHealth());
        int hpBefore = player.getCurrentHealth();
        heal.execute(player, enemy);

        assertEquals(hpBefore + portion.getPortionVolume(), player.getCurrentHealth());
    }

    @Test
    void healShouldNotMakeCurrentHealthGreaterThanMaxHealth(){
        heal.execute(player, enemy);
        assertTrue(player.getMaxHealth() >= player.getCurrentHealth());
    }

    @Test
    void checkThatPokemonCannotHealHimselfIfInsufficientMana(){
        player.spendMana(player.getMaxMana());
        assertFalse(heal.execute(player, enemy));
    }

}
