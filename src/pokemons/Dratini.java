package pokemons;
import attacks.AttackList;

public class Dratini extends Pokemon {

    private static final int MAX_HEALTH = 115;

    public Dratini() {
        super(PokemonSpecies.DRATINI, ElementType.DRAGON, MAX_HEALTH);

        addAttack(AttackList.WRAP);
        addAttack(AttackList.TWISTER);
        addAttack(AttackList.SLAM);
        addAttack(AttackList.DRAGON_PULSE);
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
