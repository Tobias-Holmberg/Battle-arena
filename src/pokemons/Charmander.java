package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Charmander extends Pokemon {

    private static final String CHARMANDER = "Charmander";
    private static final int MAX_HEALTH = 105;
    private static final int MAX_MANA = 25;

    public Charmander() {
        super(CHARMANDER, ElementType.FIRE, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.SCRATCH);
        addAction(AttackList.EMBER);
        addAction(AttackList.FIRE_FANG);
        addAction(AttackList.FLAMETHROWER);
        addAction(DefenceList.GROWL);
        addAction(DefenceList.SMOKESCREEN);
        addAction(DefenceList.PROTECT);
    }
}
    /*
        HP: 105 (basstat)
        Mana: 25
        Fire
        Super effective mot: Grass

        Scratch
        Damage: 10
        Mana: 3
        Typ: Normal
        Charmanders basattack, motsvarar Quick Attack / Tackle.

        Ember
        Damage: 15
        Mana: 5
        Typ: Fire
        Charmanders standard‑eldattack, motsvarar Water Gun / Razor Leaf / Thunder Shock / Confusion.

        Fire Fang
        Damage: 18
        Mana: 7
        Typ: Fire
        Charmanders “mellanattack”, motsvarar Bite / Thunder Fang / Psybeam.

        Flamethrower
        Damage: 25
        Mana: 10
        Typ: Fire
        Charmanders starkaste attack, motsvarar Aqua Tail / Thunder / Psychic / Dark Pulse.
    */
