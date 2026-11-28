package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Charmander extends Pokemon {
    private static final int MAX_HEALTH = 105;
    private static final int MAX_MANA = 25;

    public Charmander() {
        super(PokemonSpecies.CHARMANDER, ElementType.FIRE, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.SCRATCH);
        addAction(AttackList.EMBER);
        addAction(AttackList.FIRE_FANG);
        addAction(AttackList.FLAMETHROWER);

        addAction(DefenceList.SUNNY_DAY);
        addAction(DefenceList.SMOKESCREEN);
        addAction(DefenceList.WILL_O_WISP);
        addAction(DefenceList.PROTECT);
    }
}
    /*
        HP: 105
        Mana: 25
        Fire

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Grass, Ice, Bug, Steel              (2x dag)
        Less effective mot: Fire, Water, Rock, Dragon            (50% mindre dmg)
        No effective mot: Ingen                                  (0 dmg)

        Scratch
        Damage: 10
        Mana: 3
        Typ: Normal
        Charmander basattack, motsvarar Quick Attack / Tackle.

        Ember
        Damage: 15
        Mana: 5
        Typ: Fire
        Charmander standard‑eldattack, motsvarar Water Gun / Razor Leaf / Thunder Shock / Confusion.

        Fire Fang
        Damage: 18
        Mana: 7
        Typ: Fire
        Charmander “mellanattack”, motsvarar Bite / Thunder Fang / Psybeam.

        Flamethrower
        Damage: 25
        Mana: 10
        Typ: Fire
        Charmander starkaste attack, motsvarar Aqua Tail / Thunder / Psychic / Dark Pulse.
    */