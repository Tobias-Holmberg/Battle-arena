package test;

import actions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Charmander;
import pokemons.Pokemon;
import pokemons.Umbreon;
import static org.junit.jupiter.api.Assertions.*;

public class ManaTest {

    private Mana smallPotion;
    private Mana largePotion;

    private Pokemon player;
    private Pokemon enemy;

    @BeforeEach
    public void setUp(){

        smallPotion = new Mana(ManaPotionType.SMALL);
        largePotion = new Mana(ManaPotionType.LARGE);

        player = new Umbreon();
        enemy = new Charmander();
    }

    @Test
    void manaShouldRestoreManaByPotionType(){

        Attack attack = AttackList.DARK_PULSE;

        int manaAtStart = player.getCurrentMana();

        attack.execute(player, enemy);

        int manaAfterAttack =  player.getCurrentMana();

        assertTrue(manaAfterAttack < manaAtStart);

        smallPotion.execute(player);

        assertEquals(manaAfterAttack + ManaPotionType.SMALL.getPotionVolume(), player.getCurrentMana());
    }

    @Test
    void manaShouldNotMakeCurrentManaGreaterThanMaxMana(){

        Attack attack = AttackList.DARK_PULSE;

        attack.execute(player,enemy);

        largePotion.execute(player);

        assertEquals(player.getMaxMana(), player.getCurrentMana());
    }

    @Test
    void manaShouldReturnFalseIfNullArgument(){
        assertFalse(largePotion.execute(null));
    }

}