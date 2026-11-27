package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Sandshrew extends Pokemon {

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 25;

    public Sandshrew() {
        super(PokemonSpecies.SANDSHREW, ElementType.GROUND, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.SCRATCH);
        addAction(AttackList.SAND_ATTACK);
        addAction(AttackList.ROLLOUT);
        addAction(AttackList.EARTHQUAKE);

        addAction(DefenceList.SAND_ATTACK);
        addAction(DefenceList.SANDSTORM);
        addAction(DefenceList.DEFENSE_CURL);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 115
        Mana: 25
        Ground

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Grass, Ground, Flying, Dragon      (2x dmg)
        Less effective mot: Fire, Water, Steel                  (50% mindre dmg)
        No effective mot: Flying                                (0 dmg)

        Scratch
        Damage: 10
        Mana: 3
        Typ: Normal
        Sandshrews basattack, motsvarar Tackle / Quick Attack / Scratch hos andra.

        Sand Attack
        Damage: 0 (status)
        Mana: 5
        Typ: Ground
        Sänker motståndarens träffsäkerhet.
        Motsvarar Bulbasaurs Poison Powder som kontroll‑move.

        Rollout
        Damage: 18
        Mana: 7
        Typ: Rock
        Sandshrews “mellanattack”, motsvarar Bite / Fire Fang / Thunder Fang / Psybeam.

        Earthquake
        Damage: 25
        Mana: 10
        Typ: Ground
        Sandshrews starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder / Psychic / Dark Pulse.

*/