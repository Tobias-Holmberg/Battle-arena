package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Bulbasaur extends Pokemon {

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 32;

    public Bulbasaur() {
        super(PokemonSpecies.BULBASAUR, ElementType.GRASS, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.TACKLE);
        addAction(AttackList.RAZOR_LEAF);
        addAction(AttackList.POISON_POWDER);
        addAction(AttackList.MEGA_DRAIN);

        addAction(DefenceList.GRASSY_TERRAIN);
        addAction(DefenceList.TOXIC);
        addAction(DefenceList.LEECH_SEED);
        addAction(DefenceList.SLEEP_POWDER);

    }
}
/*
        HP: 115
        Mana: 25
        Grass

        Even effective mot: De andra typer                                      (Normal dmg)
        Super effective mot: Water, Ground, Rock                                (2x dag)
        Less effective mot: Fire, Grass, Poison, Flying, Bug, Dragon, Steel     (50% mindre dmg)
        No effective mot: Ingen                                                 (0 dmg)

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal
        Bulbasaurs basattack, motsvarar Quick Attack hos Eeveelutions.

        Razor Leaf
        Damage: 15
        Mana: 5
        Typ: Grass
        Motsvarar Ember / Water Gun / Thunder Shock / Confusion.

        Poison Powder
        Damage: 0 (status)
        Mana: 5
        Typ: Poison
        Ger poison‑effekt som skadar varje runda.
        Motsvarar Bite / Fire Fang / Thunder Fang i “värde”, fast som kontroll‑move.

        Mega Drain
        Damage: 12
        Mana: 6
        Typ: Grass
        Helar Bulbasaur för 50% av skadan.
        Motsvarar Flamethrower / Thunder / Psychic / Aqua Tail i total nytta, men som sustain‑move.
*/
