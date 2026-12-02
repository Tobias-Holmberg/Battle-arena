package actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Pokemon;
import pokemons.Umbreon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ManaTest {

    private Mana smallPotion;
    private int smallPotionVolume;

    private Pokemon player;

    @BeforeEach
    public void setUp(){

        smallPotion = new Mana(ManaPotionType.SMALL);
        smallPotionVolume = smallPotion.getManaPotionType().getPotionVolume();

        player = new Umbreon();
    }

    @Test
    void manaShouldRestoreManaByPotionType() {

        player.spendMana(smallPotionVolume + 1);
        int manaBeforePotion = player.getCurrentMana();

        assertTrue(smallPotion.execute(player));

        assertEquals(manaBeforePotion + smallPotionVolume, player.getCurrentMana());
    }

    @Test
    void manaShouldNotMakeCurrentManaGreaterThanMaxMana() {

        player.spendMana(1);

        assertTrue(smallPotion.execute(player));

        assertEquals(player.getMaxMana(), player.getCurrentMana());
    }

    @Test
    void manaShouldReturnFalseIfNullArgument() {
        assertFalse(smallPotion.execute(null));
    }

    @Test
    void manaShouldNotBeUsedWhenFullMana() {
        int numManaPotionsBefore = smallPotion.getPotionAmount();

        assertEquals(player.getMaxMana(), player.getCurrentMana());
        assertFalse(smallPotion.execute(player));
        assertEquals(numManaPotionsBefore, smallPotion.getPotionAmount());
    }

    @Test
    void  manaShouldDecreasePotionAmountAfterUse() {
        player.spendMana(smallPotionVolume);
        int smallPotionAmountBefore = smallPotion.getPotionAmount();

        assertTrue(smallPotion.execute(player));
        assertEquals(smallPotionAmountBefore - 1, smallPotion.getPotionAmount());
    }

    @Test
    void manaShouldReturnFalseWhenNoPotionsLeft() {
        while (smallPotion.getPotionAmount() > 0) {
            player.spendMana(player.getCurrentMana());
            assertTrue(smallPotion.execute(player));
        }
        player.spendMana(player.getCurrentMana());

        assertEquals(0, smallPotion.getPotionAmount());
        assertFalse(smallPotion.execute(player));
    }

    @Test
    void manaShouldBeRemovedFromActionsWhenPotionsAreDepleted() {
        player.addAction(smallPotion);
        assertTrue(player.getActions().contains(smallPotion));

        while (smallPotion.getPotionAmount() > 0) {
            player.spendMana(player.getCurrentMana());
            assertTrue(smallPotion.execute(player));
        }

        assertFalse(player.getActions().contains(smallPotion));
    }

}