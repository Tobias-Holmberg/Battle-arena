package actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pokemons.Bulbasaur;
import pokemons.Pokemon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DefenceTest {
    private Defence defence_GRASS_COTTON_GUARD;
    private Defence defence_GRASS_GRASSY_TERRAIN;
    private Attack attackNORMAL;
    private Attack attackFIRE;
    private Pokemon player;

    @BeforeEach
    void setUp() {
        defence_GRASS_COTTON_GUARD = DefenceList.COTTON_GUARD;
        // new Defence("Cotton Guard", ElementType.GRASS, 3.0, 15)
        defence_GRASS_GRASSY_TERRAIN = DefenceList.GRASSY_TERRAIN;
        // new Defence("Grassy Terrain", ElementType.GRASS, 1.6, 7);
        attackNORMAL = AttackList.QUICK_ATTACK;
        // new Attack("Quick Attack", ElementType.NORMAL, 10, 3);
        attackFIRE = AttackList.FLAMETHROWER;
        // new Attack("Flamethrower", ElementType.FIRE, 25, 10);

        player = new Bulbasaur();//GRASS
    }

    @Test
    void defenceShouldDivideDamageByReductionFactor() {
        int damageBefore = attackNORMAL.getDamage();

        // NORMAL-type attack has an effectiveness multiplier of 1 against GRASS-type defence.
        int damageAfterDefence = defence_GRASS_COTTON_GUARD.reduceDamage(damageBefore, attackNORMAL.getType());

        assertEquals((int) (damageBefore/ defence_GRASS_COTTON_GUARD.getDamageReductionFactor()), damageAfterDefence);
        assertEquals(1.0,
                ElementEffectiveness.getMultiplier(attackNORMAL.getType(), defence_GRASS_COTTON_GUARD.getType()));
    }

    @Test
    void defenceEffectivenessShouldBeDependentOnAttackTypeAndDefenceType() {

        int damageBefore = attackFIRE.getDamage();

        int damageAfter = defence_GRASS_COTTON_GUARD.reduceDamage(damageBefore, attackFIRE.getType());

        // The effectiveness multiplier for a FIRE attack against a GRASS defence is 2.0,
        // which is lower than GRASS Defence COTTON_GUARD's damage reduction factor of 3.0.
        // Therefore, the actual damage is calculated by multiplying the original damage
        // by 2.0 / 3.0 (equivalent to dividing by 1.5).

        int expectedDamage = (int) (damageBefore
                * ElementEffectiveness.getMultiplier(attackFIRE.getType(), defence_GRASS_COTTON_GUARD.getType())
                / defence_GRASS_COTTON_GUARD.getDamageReductionFactor());
        assertEquals(expectedDamage, damageAfter);
    }

    @Test
    void defenceShouldHaveNoEffectWhenAttackEffectivenessExceedsReductionFactor() {
        // If the attack's effectiveness multiplier against a defence exceeds
        // the defence's damage reduction factor, the defence will have no effect
        // on the attack's damage.
        //
        // The effectiveness multiplier for a FIRE attack against a GRASS defence
        // is 2.0, which exceeds the damage reduction factor of 1.6 for the
        // GRASS defence GRASSY_TERRAIN. Therefore, the attack's damage remains
        // unchanged.

        int damageBefore = attackFIRE.getDamage();

        int damageAfter = defence_GRASS_GRASSY_TERRAIN.reduceDamage(damageBefore, attackFIRE.getType());

        assertEquals(damageBefore, damageAfter);
        assertTrue(ElementEffectiveness.getMultiplier(attackFIRE.getType(), defence_GRASS_GRASSY_TERRAIN.getType())
                > defence_GRASS_GRASSY_TERRAIN.getDamageReductionFactor());
    }

    @Test
    void defenceExecuteShouldReturnFalseIfNullArgument() {
        assertFalse(defence_GRASS_COTTON_GUARD.execute(null));
    }

    @Test
    void defenceExecuteShouldReturnFalseIfInsufficientMana() {
        player.spendMana(player.getCurrentMana() - defence_GRASS_GRASSY_TERRAIN.getManaCost() + 1);
        int manaBefore = player.getCurrentMana();

        assertFalse(defence_GRASS_COTTON_GUARD.execute(player));
        assertNull(player.getActiveDefence());
        assertEquals(manaBefore, player.getCurrentMana());
    }

    @Test
    void defenceShouldConsumeManaWhenSuccessful() {
        int manaBefore = player.getCurrentMana();

        assertTrue(defence_GRASS_COTTON_GUARD.execute(player));
        assertEquals(manaBefore - defence_GRASS_COTTON_GUARD.getManaCost(), player.getCurrentMana());
        assertNotNull(player.getActiveDefence());
        assertSame(defence_GRASS_COTTON_GUARD, player.getActiveDefence());
    }
}

