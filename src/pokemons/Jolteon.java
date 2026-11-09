package pokemons;
import actions.AttackList;

public class Jolteon extends Pokemon {

    private static final String JOLTEON = "Jolteon";
    private static final int MAX_HEALTH = 110;
    private static final int MAX_MANA = 25;

    public Jolteon() {
        super(JOLTEON, ElementType.ELECTRIC, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.THUNDER_SHOCK);
        addAction(AttackList.THUNDER_FANG);
        addAction(AttackList.THUNDER);
    }
}
/*
        HP: 110 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Billig standardattack, samma som Vaporeon.

        Thunder Shock
        Damage: 15
        Mana: 5
        Typ: Electric
        Motsvarar Water Gun / Razor Leaf / Ember i styrka.

        Thunder Fang
        Damage: 18
        Mana: 7
        Typ: Electric
        Motsvarar Vaporeons Bite och Charmanders Fire Fang.

        Thunder
        Damage: 25
        Mana: 10
        Typ: Electric
        Jolteons starkaste attack, motsvarar Aqua Tail / Flamethrower.
*/