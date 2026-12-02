package pokemons;

import actions.AttackList;
import actions.DefenceList;

public class Koffing extends Pokemon {

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 34;

    public Koffing() {
        super(PokemonSpecies.KOFFING, ElementType.POISON, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.TACKLE);
        addAction(AttackList.SMOG);
        addAction(AttackList.SLUDGE);
        addAction(AttackList.SLUDGE_BOMB);

        addAction(DefenceList.TOXIC);
        addAction(DefenceList.HAZE);
        addAction(DefenceList.WILL_O_WISP);
        addAction(DefenceList.TOXIC_SPIKES);

    }
}
/*
        HP: 115
        Mana: 25
        POISON

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Grass                              (2x dmg)
        Less effective mot: Poison, Ground, Rock, Ghost         (50% mindre dmg)
        No effective mot: Steel

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal

        Smog
        Damage: 15
        Mana: 5
        Typ: Poison

        Sludge
        Damage: 18
        Mana: 7
        Typ: Poison

        Sludge Bomb
        Damage: 25
        Mana: 10
        Typ: Poison
*/