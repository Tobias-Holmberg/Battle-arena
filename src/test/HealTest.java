package test;

import actions.Heal;
import actions.HealPotionType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Charmander;
import pokemons.Pokemon;

import static org.junit.jupiter.api.Assertions.*;

public class HealTest {
    private Heal heal;
    private HealPotionType potion;
    private Pokemon player;
    private Pokemon enemy;

    @BeforeEach
    void setUp(){
        potion = HealPotionType.LARGE;
        heal = new Heal(potion);
        player = new Bulbasaur();
        enemy = new Charmander();
    }

    @Test
    void healShouldAlwaysAddHPbyPotion(){
        player.takeDamage(player.getCurrentHealth());
        int hpBefore = player.getCurrentHealth();
        heal.execute(player, enemy);

        assertEquals(hpBefore + potion.getPotionVolume(), player.getCurrentHealth());
    }

    @Test
    void healShouldNotMakeCurrentHealthGreaterThanMaxHealth(){
        heal.execute(player, enemy);
        assertTrue(player.getMaxHealth() >= player.getCurrentHealth());
    }

    @Test
    void checkThatPokemonCannotHealItselfIfInsufficientMana(){
        player.spendMana(player.getMaxMana());
        assertFalse(heal.execute(player, enemy));
    }

}
