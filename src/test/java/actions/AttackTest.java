package actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Charmander;
import pokemons.Pokemon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AttackTest {

    private Attack attackFIRE;
    private Attack attackNORMAL;
    private Defence defenceNORMAL;
    private Pokemon player;
    private Pokemon target;
    private int targetHPBeforeAttack;

    @BeforeEach
    void setUp() {
        attackFIRE = AttackList.FLAMETHROWER;
        // new Attack("Flamethrower", ElementType.FIRE, 25, 10);
        attackNORMAL = AttackList.QUICK_ATTACK;
        // new Attack("Quick Attack", ElementType.NORMAL, 10, 3);
        defenceNORMAL = DefenceList.GROWL;
        // new Defence("Growl", ElementType.NORMAL, 1.5, 5);

        player = new Charmander(); //FIRE
        target = new Bulbasaur(); //GRASS

        targetHPBeforeAttack = target.getCurrentHealth();
    }

    @Test
    void attackShouldCauseDamageToTarget() {

        attackNORMAL.execute(player,target);

        // NORMAL-type attack has an effectiveness multiplier of 1 against GRASS-type Pokemon.
        // Damage should equal the attack attribute value.

        assertEquals(attackNORMAL.getDamage(), targetHPBeforeAttack - target.getCurrentHealth());
    }

    @Test
    void attackShouldFailIfPlayerHasInsufficientMana() {
        player.spendMana(player.getCurrentMana() - attackNORMAL.getManaCost() + 1);
        int playerManaBeforeAttack = player.getCurrentMana();

        assertFalse(attackNORMAL.execute(player, target));

        assertEquals(playerManaBeforeAttack, player.getCurrentMana());
        assertEquals(targetHPBeforeAttack, target.getCurrentHealth());
    }

    @Test
    void attackShouldConsumeManaWhenSuccessful() {
        int manaBeforeAttack = player.getCurrentMana();

        boolean attackIsSuccessful = attackNORMAL.execute(player,target);

        assertEquals(attackNORMAL.getManaCost(), manaBeforeAttack - player.getCurrentMana());
        assertTrue(attackIsSuccessful);
    }

    @Test
    void attackDamageShouldBeModifiedBasedOnAttackTypeAndTargetType() {
        double effectivenessMultiplier = ElementEffectiveness.getMultiplier(attackFIRE.getType(), target.getType());

        attackFIRE.execute(player, target);

        int expectedDamage = (int) (attackFIRE.getDamage() * effectivenessMultiplier);

        assertEquals(expectedDamage, targetHPBeforeAttack - target.getCurrentHealth());
    }

    @Test
    void attackDamageShouldBeReducedWhenTargetHasActiveDefence() {
        target.setActiveDefence(defenceNORMAL);

        attackNORMAL.execute(player, target);

        // NORMAL-type attack has an effectiveness multiplier of 1 against GRASS-type Pokemon.
        // NORMAL-type attack has an effectiveness multiplier of 1 against NORMAL-type defence.
        int expectedDamage = (int) (attackNORMAL.getDamage() / defenceNORMAL.getDamageReductionFactor());

        assertEquals(expectedDamage, targetHPBeforeAttack - target.getCurrentHealth());
    }

    @Test
    void attackShouldRemoveActiveDefenceAfterUse() {
        target.setActiveDefence(defenceNORMAL);

        attackNORMAL.execute(player, target);

        assertNull(target.getActiveDefence());
    }

    @Test
    void attackShouldReturnFalseIfAnyOfArgumentsIsNull() {
        assertFalse(attackNORMAL.execute(null, target));
        assertFalse(attackNORMAL.execute(player, null));
        assertFalse(attackNORMAL.execute(null, null));
    }



}
