package pokemons;

import actions.AttackList;
import actions.DefenceList;

public class Steelix extends Pokemon {

    private static final int MAX_HEALTH = 140;
    private static final int MAX_MANA = 32;

    public Steelix() {
        super(PokemonSpecies.STEELIX, ElementType.STEEL, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.IRON_TAIL);
        addAction(AttackList.ROCK_THROW);
        addAction(AttackList.CRUNCH);
        addAction(AttackList.EARTHQUAKE);

        addAction(DefenceList.SANDSTORM);
        addAction(DefenceList.HARDEN);
        addAction(DefenceList.IRON_DEFENSE);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 140
        Mana: 25
        STEEL

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Ice, Rock                          (2x dmg)
        Less effective mot: Fire, Water, Electric, Steel        (50% mindre dmg)
        No effective mot: Ingen

        Iron Tail
        Damage: 12
        Mana: 3
        Typ: Steel

        Rock Throw
        Damage: 15
        Mana: 5
        Typ: Rock

        Crunch
        Damage: 20
        Mana: 7
        Typ: Dark

        Earthquake
        Damage: 25
        Mana: 10
        Typ: Ground
*/