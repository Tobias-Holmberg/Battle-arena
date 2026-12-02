package actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Pokemon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HealTest {
    private Heal heal;
    private HealPotionType potion;
    private Pokemon player;

    @BeforeEach
    void setUp(){
        potion = HealPotionType.LARGE;
        heal = new Heal(potion);
        player = new Bulbasaur();
    }

    @Test
    void healShouldRestoreHPByPotionVolume(){
        player.takeDamage(player.getCurrentHealth());
        int hpBefore = player.getCurrentHealth();

        heal.execute(player);

        assertEquals(hpBefore + potion.getPotionVolume(), player.getCurrentHealth());
    }

    @Test
    void healShouldConsumeManaWhenSuccessful() {
        player.takeDamage(player.getCurrentHealth());
        int manaBefore = player.getCurrentMana();

        assertTrue(heal.execute(player));

        assertEquals(manaBefore - heal.getManaCost(), player.getCurrentMana());
    }

    @Test
    void healShouldNotMakeCurrentHealthGreaterThanMaxHealth(){
        player.takeDamage(1);
        heal.execute(player);
        assertEquals(player.getMaxHealth(), player.getCurrentHealth());
    }

    @Test
    void healShouldReturnFalseIfInsufficientMana(){
        player.spendMana(player.getCurrentMana());
        int hpBefore = player.getCurrentHealth();
        int manaBefore = player.getCurrentMana();

        assertFalse(heal.execute(player));

        assertEquals(hpBefore, player.getCurrentHealth());
        assertEquals(manaBefore, player.getCurrentMana());
    }

    @Test
    void healShouldReturnFalseIfNullArgument() {
        assertFalse(heal.execute(null));
    }

}
