package pokemons;
import attacks.AttackList;

public class Espeon extends Pokemon {

    private static final int MAX_HEALTH = 115;

    public Espeon() {
        super(PokemonSpecies.EPSEON, ElementType.PSYCHIC, MAX_HEALTH);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.CONFUSION);
        addAttack(AttackList.PSYBEAM);
        addAttack(AttackList.PSYCHIC);
    }
}
/*
        HP: 115
        Mana: 25
        Psychic

        Even effective mot: De andra typer                  (Normal dmg)
        Super effective mot: Fighting, Poison               (2x dmg)
        Less effective mot: Psychic, Steel                  (50% mindre dmg)
        No effective mot: Dark                              (0 dmg)

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Standardattack som alla Eeveelutions delar.

        Confusion
        Damage: 15
        Mana: 5
        Typ: Psychic
        Motsvarar Water Gun / Ember / Thunder Shock / Razor Leaf i styrka.

        Psybeam
        Damage: 18
        Mana: 7
        Typ: Psychic
        Motsvarar Bite, Fire Fang, Thunder Fang.

        Psychic
        Damage: 25
        Mana: 10
        Typ: Psychic
        Espeons starkaste attack, motsvarar Flamethrower / Aqua Tail / Thunder.
*/