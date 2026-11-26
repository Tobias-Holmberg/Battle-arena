package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Eevee extends Pokemon {

    private static final int MAX_HEALTH = 110;
    private static final int MAX_MANA = 25;

    public Eevee() {
        super(PokemonSpecies.EEVEE, ElementType.NORMAL, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.TACKLE);
        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.BITE);
        addAction(AttackList.SWIFT);

        addAction(DefenceList.GROWL);
        addAction(DefenceList.SAND_ATTACK);
        addAction(DefenceList.DETECT);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 110
        Mana: 25
        Normal

        Even effective mot: ingen (Normal dmg)
        Super effective mot: ingen
        Less effective mot: Rock, Steel (50% mindre dmg)
        No effective mot: Ghost

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal
        Eevees basattack, motsvarar Quick Attack / Scratch / Tackle hos andra.

        Quick Attack
        Damage: 15
        Mana: 5
        Typ: Normal
        Snabb attack, motsvarar Ember / Water Gun / Razor Leaf / Thunder Shock / Confusion i styrka.

        Bite
        Damage: 18
        Mana: 7
        Typ: Dark
        Eevees “mellanattack”, motsvarar Fire Fang / Thunder Fang / Psybeam / Bite hos Squirtle.

        Swift
        Damage: 25
        Mana: 10
        Typ: Normal
        Eevees starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder / Psychic / Dark Pulse.
        Träffar alltid.
*/