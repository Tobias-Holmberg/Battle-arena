package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Pinsir extends Pokemon {

    private static final int MAX_HEALTH = 125;
    private static final int MAX_MANA = 29;

    public Pinsir() {
        super(PokemonSpecies.PINSIR, ElementType.BUG, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.VICE_GRIP);
        addAction(AttackList.BUG_BITE);
        addAction(AttackList.SUBMISSION);
        addAction(AttackList.X_SCISSOR);

        addAction(DefenceList.HARDEN);
        addAction(DefenceList.BULK_UP);
        addAction(DefenceList.IRON_DEFENSE);
        addAction(DefenceList.DETECT);
    }
}
/*
        HP: 125
        Mana: 25
        Bug

        Even effective mot: De andra typer                                  (Normal dmg)
        Super effective mot: Grass, Psychic, Dark                           (2x dmg)
        Less effective mot: Fire, Fighting, Poison, Flying, Ghost, Steel    (50% mindre dmg)
        No effective mot: ingen                                             (0 dmg)

        Vice Grip
        Damage: 12
        Mana: 3
        Typ: Normal
        Pinsir klassiska basattack. Starkare än Tackle men fortfarande billig.

        Bug Bite
        Damage: 15
        Mana: 5
        Typ: Bug
        Stabil Bug‑attack som passar Pinsir fysiska stil.

        Submission
        Damage: 22
        Mana: 8
        Typ: Fighting
        En tung närstridsattack som speglar Pinsir brutala styrka.
        Samma nivå som Air Cutter / Confusion / Bite i ditt system, fast fysisk.

        X‑Scissor
        Damage: 28
        Mana: 10
        Typ: Bug
        Pinsir signaturattack.
        Lite starkare än Bug Buzz (25) eftersom Pinsir är ren fysisk
*/