package pokemons;

import attacks.AttackList;

public class Machamp extends Pokemon {

    private static final int MAX_HEALTH = 130;

    public Machamp() {
        super(PokemonSpecies.MACHAMP, ElementType.FIGHTING, MAX_HEALTH);

        addAttack(AttackList.KARATE_CHOP);
        addAttack(AttackList.LOW_SWEEP);
        addAttack(AttackList.SEISMIC_TOSS);
        addAttack(AttackList.DYNAMIC_PUNCH);
    }
}
/*

        HP: 130
        Mana: 25
        Fighter

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Normal, Ice, Rock, Dark, Steel      (2x dmg)
        Less effective mot: Poison, Flying, Psychic, Bug         (50% mindre dmg)
        No effective mot: Ghost                                  (0 dmg)

        Karate Chop
        Damage: 15
        Mana: 4
        Typ: Fighting
        Starkare basattack än Tackle/Quick Attack, passar Machamps råstyrka.

        Low Sweep
        Damage: 18
        Mana: 6
        Typ: Fighting
        En snabb, hård Fighting‑attack.
        Samma nivå som Air Cutter / Confusion i ditt system.

        Seismic Toss
        Damage: 22
        Mana: 8
        Typ: Fighting
        En klassisk Machamp‑attack. Tung, fysisk och pålitlig.

        Dynamic Punch
        Damage: 30
        Mana: 12
        Typ: Fighting
        Machamps signaturattack.
        Starkare än X‑Scissor (28) och Shadow Ball (25), men dyr i mana.
*/