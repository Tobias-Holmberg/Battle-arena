package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Geodude extends Pokemon {
    private static final int MAX_HEALTH = 125;
    private static final int MAX_MANA = 25;

    public Geodude() {
        super(PokemonSpecies.GEODUDE, ElementType.ROCK, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.ROCK_THROW);
        addAction(AttackList.MUD_SLAP);
        addAction(AttackList.ROLLOUT);
        addAction(AttackList.ROCK_SLIDE);

        addAction(DefenceList.SANDSTORM);
        addAction(DefenceList.DEFENSE_CURL);
        addAction(DefenceList.IRON_DEFENSE);
        addAction(DefenceList.PROTECT);

    }
}
/*
        HP: 125
        Mana: 25
        ROCK

        Even effective mot: De andra typer                       (Normal dmg)
        Super effective mot: Fire, Ice, Flying, Bug              (2x dmg)
        Less effective mot: Fighting, Ground, Steel              (50% mindre dmg)
        No effective mot: Ingen                                  (0 dmg)

        Rock Throw
        Damage: 12
        Mana: 3
        Typ: Rock
        Geodudes basattack. Lite starkare än Tackle, men fortfarande billig.

        Mud‑Slap
        Damage: 15
        Mana: 5
        Typ: Ground
        En svag men irriterande markattack som passar Geodudes stil.

        Rollout
        Damage: 20
        Mana: 7
        Typ: Rock
        En fysisk attack som blir starkare i längre strider.
        Samma nivå som Slam / Bite i ditt system.

        Rock Slide
        Damage: 25
        Mana: 10
        Typ: Rock
        Geodudes signaturattack innan utveckling.
        Samma styrka som Flamethrower / Ice Beam / Psychic.
*/