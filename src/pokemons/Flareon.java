package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Flareon extends Pokemon {

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 38;

    public Flareon() {
        super(PokemonSpecies.FLAREON, ElementType.FIRE, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.EMBER);
        addAction(AttackList.FIRE_FANG);
        addAction(AttackList.FLAMETHROWER);

        addAction(DefenceList.GROWL);
        addAction(DefenceList.SUNNY_DAY);
        addAction(DefenceList.WILL_O_WISP);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 115
        Mana: 25
        Fire

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Grass, Ice, Bug, Steel              (2x dmg)
        Less effective mot: Fire, Water, Rock, Dragon            (50% mindre dmg)
        No effective mot: Ingen                                  (0 dmg)

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Billig standardattack, samma som Vaporeon och Pokemons.Jolteon.

        Ember
        Damage: 15
        Mana: 5
        Typ: Fire
        Motsvarar Water Gun / Razor Leaf / Thunder Shock.

        Fire Fang
        Damage: 18
        Mana: 7
        Typ: Fire
        Motsvarar Bite (Vaporeon) och Thunder Fang (Pokemons.Jolteon).

        Flamethrower
        Damage: 25
        Mana: 10
        Typ: Fire
        Flareon starkaste attack, motsvarar Aqua Tail / Thunder / Mega Drain‑värde.
*/