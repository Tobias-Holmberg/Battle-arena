package pokemons;
import attacks.AttackList;

public class Sandshrew extends Pokemon {

    private static final int MAX_HEALTH = 115;

    public Sandshrew() {
        super(PokemonSpecies.SANDSHREW, ElementType.GROUND, MAX_HEALTH);

        addAttack(AttackList.SCRATCH);
        addAttack(AttackList.SAND_ATTACK); // Gör om
        addAttack(AttackList.ROLLOUT);
        addAttack(AttackList.EARTHQUAKE);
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