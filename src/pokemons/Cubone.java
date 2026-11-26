package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Cubone extends Pokemon {

    private static final int MAX_HEALTH = 120;
    private static final int MAX_MANA = 25;

    public Cubone() {
        super(PokemonSpecies.CUBONE, ElementType.GROUND, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.BONE_CLUB);
        addAction(AttackList.HEADBUTT);
        addAction(AttackList.BONEMERANG);
        addAction(AttackList.EARTHQUAKE);
        addAction(AttackList.TACKLE);

        addAction(DefenceList.SAND_ATTACK);
        addAction(DefenceList.SANDSTORM);
        addAction(DefenceList.PROTECT);
        addAction(DefenceList.ENDURE);
    }
}
/*
        HP: 120
        Mana: 25
        Ground

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Grass, Ground, Flying, Dragon      (2x dmg)
        Less effective mot: Fire, Water, Steel                  (50% mindre dmg)
        No effective mot: Flying                                (0 dmg)

        Bone Club
        Damage: 10
        Mana: 3
        Typ: Ground
        Cubone basattack, motsvarar Tackle / Scratch / Quick Attack i styrka.

        Headbutt
        Damage: 15
        Mana: 5
        Typ: Normal
        Stabil “mid‑tier” attack, motsvarar Ember / Water Gun / Razor Leaf / Thunder Shock.

        Bonemerang
        Damage: 18
        Mana: 7
        Typ: Ground
        Cubone signaturattack, motsvarar Bite / Fire Fang / Thunder Fang / Psybeam.

        Earthquake
        Damage: 25
        Mana: 10
        Typ: Ground
        Cubone starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder / Psychic / Dark Pulse.
*/