package pokemons;

import attacks.AttackList;

public class Gengar extends Pokemon {

    private static final int MAX_HEALTH = 120;

    public Gengar() {
        super(PokemonSpecies.GENGAR, ElementType.GHOST, MAX_HEALTH);

        addAttack(AttackList.LICK);
        addAttack(AttackList.POISON_JAB);
        addAttack(AttackList.SHADOW_BALL);
        addAttack(AttackList.DARK_PULSE);
    }
}
/*
        HP: 120
        Mana: 25
        Ghost

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Ghost, Psychic                      (2x dmg)
        Less effective mot: Dark, Steel                          (50% mindre dmg)
        No effective mot: Normal                                 (0 dmg)

        Lick
        Damage: 12
        Mana: 3
        Typ: Ghost
        Basattack som passar en spöktyp. Lite starkare än Tackle.

        Poison Jab
        Damage: 18
        Mana: 6
        Typ: Poison
        En snabb, giftig attack.
        Samma nivå som Air Cutter / Confusion i ditt system.

        Shadow Ball
        Damage: 25
        Mana: 10
        Typ: Ghost
        Gengar signaturattack.
        Samma styrka som Flamethrower / Ice Beam / Psychic.

        Dark Pulse
        Damage: 28
        Mana: 12
        Typ: Dark
        En extra tung specialattack som ger Gengar lite mer toppkraft.
        Starkare än Shadow Ball men dyrare.
*/
