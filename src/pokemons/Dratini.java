package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Dratini extends Pokemon {

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 42;

    public Dratini() {
        super(PokemonSpecies.DRATINI, ElementType.DRAGON, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.WRAP);
        addAction(AttackList.TWISTER);
        addAction(AttackList.SLAM);
        addAction(AttackList.DRAGON_PULSE);

        addAction(DefenceList.MIST);
        addAction(DefenceList.DRAGON_DANCE);
        addAction(DefenceList.THUNDER_WAVE);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 115
        Mana: 25
        Dragon

        Even effective mot: ingen (Normal dmg)
        Super effective mot: Dragon
        Less effective mot: Steel
        No effective mot: Flying

        Wrap
        Damage: 10
        Mana: 3
        Typ: Normal
        Dratini klassiska basattack. Svag men irriterande.

        Twister
        Damage: 15
        Mana: 5
        Typ: Dragon
        Första riktiga Dragon‑attacken. Samma nivå som Ember/Water Gun.

        Slam
        Damage: 20
        Mana: 7
        Typ: Normal
        En tung fysisk attack som passar Dratini kroppsstyrka.

        Dragon Pulse
        Damage: 25
        Mana: 10
        Typ: Dragon
        Dratini starkaste attack innan utveckling.
        Samma nivå som Ice Beam / Flamethrower / Psychic i ditt system.
*/