package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Squirtle extends Pokemon {

    private static final int MAX_HEALTH = 120;
    private static final int MAX_MANA = 25;

    public Squirtle() {
        super(PokemonSpecies.SQUIRTLE, ElementType.WATER, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.TACKLE);
        addAction(AttackList.WATER_GUN);
        addAction(AttackList.BITE);
        addAction(AttackList.AQUA_TAIL);

        addAction(DefenceList.WITHDRAW);
        addAction(DefenceList.HAZE);
        addAction(DefenceList.RAIN_DANCE);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 120
        Mana: 25
        Water

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Fire, Ground Rock                  (2x dmg)
        Less effective mot: Water, Grass, Dragon                (50% mindre dmg)
        No effective mot: Ingen                                 (0 dmg)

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