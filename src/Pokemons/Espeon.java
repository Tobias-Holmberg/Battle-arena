package Pokemons;
import Attacks.AttackList;

public class Espeon extends Pokemon {

    private static final String EPSEON = "Espeon";
    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 25;

    public Espeon(int currentHealth, int currentMana) {
        super(EPSEON, ElementType.PSYCHIC, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.CONFUSION);
        addAttack(AttackList.PSYBEAM);
        addAttack(AttackList.PSYCHIC);
    }
}
/*
        HP: 115 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Standardattack som alla Eeveelutions delar.

        Confusion
        Damage: 15
        Mana: 5
        Typ: Psychic
        Motsvarar Water Gun / Ember / Thunder Shock / Razor Leaf i styrka.

        Psybeam
        Damage: 18
        Mana: 7
        Typ: Psychic
        Motsvarar Bite, Fire Fang, Thunder Fang.

        Psychic
        Damage: 25
        Mana: 10
        Typ: Psychic
        Espeons starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder.
*/