package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Cubone extends Pokemon {

    private static final String CUBONE = "Cubone";
    private static final int MAX_HEALTH = 120;
    private static final int MAX_MANA = 25;

    public Cubone(int currentHealth, int currentMana) {
        super(CUBONE, ElementType.GROUND, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.BONE_CLUB);
        addAction(AttackList.HEADBUTT);
        addAction(AttackList.BONEMERANG);
        addAction(AttackList.EARTHQUAKE);
        addAction(AttackList.TACKLE);
        addAction(DefenceList.GROWL);
        addAction(DefenceList.DETECT);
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
        Cubones basattack, motsvarar Tackle / Scratch / Quick Attack i styrka.

        Headbutt
        Damage: 15
        Mana: 5
        Typ: Normal
        Stabil “mid‑tier” attack, motsvarar Ember / Water Gun / Razor Leaf / Thunder Shock.

        Bonemerang
        Damage: 18
        Mana: 7
        Typ: Ground
        Cubones signaturattack, motsvarar Bite / Fire Fang / Thunder Fang / Psybeam.

        Earthquake
        Damage: 25
        Mana: 10
        Typ: Ground
        Cubones starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder / Psychic / Dark Pulse.
*/