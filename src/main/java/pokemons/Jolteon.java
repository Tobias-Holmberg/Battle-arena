package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Jolteon extends Pokemon {

    private static final int MAX_HEALTH = 110;
    private static final int MAX_MANA = 42;

    public Jolteon() {
        super(PokemonSpecies.JOLTEON, ElementType.ELECTRIC, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.THUNDER_SHOCK);
        addAction(AttackList.THUNDER_FANG);
        addAction(AttackList.THUNDER);

        addAction(DefenceList.SAND_ATTACK);
        addAction(DefenceList.LIGHT_SCREEN);
        addAction(DefenceList.THUNDER_WAVE);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 110
        Mana: 25
        Electric

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Water, Flying                       (2x dmg)
        Less effective mot: Electric, Grass, Dragon              (50% mindre dmg)
        No effective mot: Ground                                 (0 dmg)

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