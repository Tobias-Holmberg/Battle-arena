package pokemons;
import attacks.AttackList;
import static pokemons.ElementType.FIRE;
import static pokemons.PokemonSpecies.CHARMANDER;

public class Charmander extends Pokemon {
    private static final int MAX_HEALTH = 105;
    private static final int MAX_MANA = 25;

    public Charmander() {
        super(CHARMANDER, FIRE, MAX_HEALTH, MAX_MANA);

        addAttack(AttackList.SCRATCH);
        addAttack(AttackList.EMBER);
        addAttack(AttackList.FIRE_FANG);
        addAttack(AttackList.FLAMETHROWER);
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
