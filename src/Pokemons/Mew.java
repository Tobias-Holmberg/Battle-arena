package Pokemons;
import Attacks.AttackList;

public class Mew extends Pokemon {

    private static final String MEW = "Mew";
    private static final int MAX_HEALTH = 135;
    private static final int MAX_MANA = 25;

    public Mew(int currentHealth, int currentMana) {
        super(MEW, ElementType.PSYCHIC, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.POUND);
        addAttack(AttackList.CONFUSION);
        addAttack(AttackList.ANCIENT_POWER);
        addAttack(AttackList.PSYCHIC);
    }
}
/*
        HP: 135 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

        Pound
        Damage: 10
        Mana: 3
        Typ: Normal
        Mews basattack, motsvarar Tackle / Scratch / Quick Attack.

        Confusion
        Damage: 15
        Mana: 5
        Typ: Psychic
        Standard Psychic‑attack, motsvarar Ember / Water Gun / Razor Leaf / Thunder Shock.

        Ancient Power
        Damage: 18
        Mana: 7
        Typ: Rock
        Ger Mew en “mellanattack” som visar dess mångsidighet.
        Motsvarar Bite / Fire Fang / Thunder Fang / Psybeam.

        Psychic
        Damage: 25
        Mana: 10
        Typ: Psychic
        Mews starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder / Dark Pulse / Earthquake.
*/