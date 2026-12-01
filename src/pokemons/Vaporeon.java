package pokemons;
import actions.AttackList;
import actions.DefenceList;

public class Vaporeon extends Pokemon {

    private static final int MAX_HEALTH = 130;
    private static final int MAX_MANA = 46;

    public Vaporeon() {
        super(PokemonSpecies.VAPOREON, ElementType.WATER, MAX_HEALTH, MAX_MANA);

        addAction(AttackList.QUICK_ATTACK);
        addAction(AttackList.WATER_GUN);
        addAction(AttackList.BITE);
        addAction(AttackList.AQUA_TAIL);

        addAction(DefenceList.HAZE);
        addAction(DefenceList.RAIN_DANCE);
        addAction(DefenceList.ACID_ARMOR);
        addAction(DefenceList.PROTECT);
    }
}
/*
        HP: 130
        Mana: 25
        Water

        Even effective mot: Resten                              (Normal dmg)
        Super effective mot: Fire, Ground Rock                  (2x dmg)
        Less effective mot: Water, Grass, Dragon                (50% mindre dmg)
        No effective mot: Ingen                                 (0 dmg)

        Quick Attack ✅
        Damage: 10
        Mana: 3
        Typ: Normal
        Billig och snabb attack.

        Water Gun ✅
        Damage: 15
        Mana: 5
        Typ: Water
        Vaporeon standard‑attack, motsvarar Razor Leaf / Ember.

        Bite ✅
        Damage: 18
        Mana: 7
        Typ: Dark
        Lite starkare, motsvarar Fire Fang i styrka.

        Aqua Tail ✅
        Damage: 25
        Mana: 10
        Typ: Water
        Vaporeon starkaste attack, motsvarar Flamethrower.
*/