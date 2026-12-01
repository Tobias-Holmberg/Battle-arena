package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Umbreon extends Pokemon {

    private static final int MAX_HEALTH = 140;
    private static final int MAX_MANA = 44;

    public Umbreon() {
        super(PokemonSpecies.UMBREON, ElementType.DARK, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.PURSUIT);
        addAction(AttackList.BITE);
        addAction(AttackList.DARK_PULSE);

        addAction(DefenceList.TAUNT);
        addAction(DefenceList.CONFUSE_RAY);
        addAction(DefenceList.LIGHT_SCREEN);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 140
        Mana: 25
        DARK

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Psychic, Ghost                     (2x dmg)
        Less effective mot: Fighting, Dark                      (50% mindre dmg)
        No effective mot: Ingen                                 (0 dmg)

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
