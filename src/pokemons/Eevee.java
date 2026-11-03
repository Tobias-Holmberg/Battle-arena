package pokemons;
import attacks.AttackList;

public class Eevee extends Pokemon {

    private static final String EEVEE = "Eevee";
    private static final int MAX_HEALTH = 110;
    private static final int MAX_MANA = 25;

    public Eevee(int currentHealth, int currentMana) {
        super(EEVEE, ElementType.NORMAL, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.TACKLE);
        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.BITE);
        addAttack(AttackList.SWIFT);
    }
}

/*
        HP: 110 (basstat)
        Mana: 25
        Normal
        Super effective mot: Non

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