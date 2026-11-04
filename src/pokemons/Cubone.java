package pokemons;
import attacks.AttackList;
import static pokemons.PokemonSpecies.CUBONE;
import static pokemons.ElementType.GROUND;

public class Cubone extends Pokemon {
    private static final int MAX_HEALTH = 120;
    private static final int MAX_MANA = 25;

    public Cubone() {
        super(CUBONE, GROUND, MAX_HEALTH, MAX_MANA);

        addAttack(AttackList.BONE_CLUB);
        addAttack(AttackList.HEADBUTT);
        addAttack(AttackList.BONEMERANG);
        addAttack(AttackList.EARTHQUAKE);
    }
}

/*
        HP: 120 (basstat)
        Mana: 25
        Ground
        Super effective mot: Non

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