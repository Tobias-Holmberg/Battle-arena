package pokemons;
import attacks.AttackList;

public class Sandshrew extends Pokemon {

    private static final String SANDSHREW = "Sandshrew";
    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 25;

    public Sandshrew(int currentHealth, int currentMana) {
        super(SANDSHREW, ElementType.GROUND, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.SCRATCH);
        addAttack(AttackList.SAND_ATTACK); // Gör om
        addAttack(AttackList.ROLLOUT);
        addAttack(AttackList.EARTHQUAKE);
    }
}
/*
        HP: 115 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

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