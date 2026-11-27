package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Mew extends Pokemon {

    private static final int MAX_HEALTH = 135;
    private static final int MAX_MANA = 25;

    public Mew() {
        super(PokemonSpecies.MEW, ElementType.PSYCHIC, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.POUND);
        addAction(AttackList.CONFUSION);
        addAction(AttackList.ANCIENT_POWER);
        addAction(AttackList.PSYCHIC);

        addAction(DefenceList.LIGHT_SCREEN);
        addAction(DefenceList.REFLECT);
        addAction(DefenceList.AMNESIA);
        addAction(DefenceList.COSMIC_POWER);
    }
}
/*
        HP: 135
        Mana: 25
        Water

        Even effective mot: De andra typer                  (Normal dmg)
        Super effective mot: Fighting, Poison               (2x dmg)
        Less effective mot: Psychic, Steel                  (50% mindre dmg)
        No effective mot: Dark                              (0 dmg)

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