package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Pidgey extends Pokemon {

    private static final int MAX_HEALTH = 110;
    private static final int MAX_MANA = 25;

    public Pidgey() {
        super(PokemonSpecies.PIDGEY, ElementType.FLYING, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.TACKLE);
        addAction(AttackList.GUST);
        addAction(AttackList.WING_ATTACK);
        addAction(AttackList.FLY);

        addAction(DefenceList.SAND_ATTACK);
        addAction(DefenceList.TAILWIND);
        addAction(DefenceList.FEATHER_DANCE);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 110
        Mana: 25
        FLYING

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Grass, Fighting, Bug                 (2x dmg)
        Less effective mot: Electric, Rock, Steel                (50% mindre dmg)
        No effective mot: Ingen

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal

        Gust
        Damage: 15
        Mana: 5
        Typ: Flying

        Wing Attack
        Damage: 18
        Mana: 7
        Typ: Flying

        Fly
        Damage: 25
        Mana: 10
        Typ: Flying
*/