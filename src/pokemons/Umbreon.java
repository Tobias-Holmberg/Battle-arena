package pokemons;
import attacks.AttackList;

public class Umbreon extends Pokemon {

    private static final String UMBREON = "Umbreon";
    private static final int MAX_HEALTH = 140;
    private static final int MAX_MANA = 25;

    public Umbreon(int currentHealth, int currentMana) {
        super(UMBREON, ElementType.DARK, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.PURSUIT);
        addAttack(AttackList.BITE);
        addAttack(AttackList.DARK_PULSE);
    }
}

/*

        HP: 140 (basstat)
        Mana: 25
        DARK
        Super effective mot: Fire, Ground, Rock

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Umbreons basattack, samma som alla Eeveelutions.

        Pursuit
        Damage: 15
        Mana: 5
        Typ: Dark
        Motsvarar Ember / Water Gun / Confusion / Thunder Shock i styrka.

        Bite
        Damage: 18
        Mana: 7
        Typ: Dark
        Motsvarar Fire Fang / Thunder Fang / Psybeam.

        Dark Pulse
        Damage: 25
        Mana: 10
        Typ: Dark
        Umbreons starkaste attack, motsvarar Flamethrower / Thunder / Psychic / Aqua Tail.
*/
