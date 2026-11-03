package Pokemons;
import Attacks.AttackList;

public class Squirtle extends Pokemon {

    private static final String SQUIRTLE = "Squirtle";
    private static final int MAX_HEALTH = 120;
    private static final int MAX_MANA = 25;

    public Squirtle(int currentHealth, int currentMana) {
        super(SQUIRTLE, ElementType.WATER, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.TACKLE);
        addAttack(AttackList.WATER_GUN);
        addAttack(AttackList.BITE);
        addAttack(AttackList.AQUA_TAIL);
    }
}

/*

        HP: 120 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal
        Squirtles basattack, motsvarar Quick Attack / Scratch / Tackle hos andra starters.

        Water Gun
        Damage: 15
        Mana: 5
        Typ: Water
        Squirtles standard‑vattenattack, motsvarar Ember / Razor Leaf / Thunder Shock / Confusion.

        Bite
        Damage: 18
        Mana: 7
        Typ: Dark
        Squirtles “mellanattack”, motsvarar Fire Fang / Thunder Fang / Psybeam.

        Aqua Tail
        Damage: 25
        Mana: 10
        Typ: Water
        Squirtles starkaste attack, samma som Vaporeons toppattack och motsvarar Flamethrower / Thunder / Psychic / Dark Pulse.
*/