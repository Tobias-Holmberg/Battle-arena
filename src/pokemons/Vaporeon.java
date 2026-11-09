package pokemons;
import attacks.AttackList;

public class Vaporeon extends Pokemon {

    private static final int MAX_HEALTH = 130;

    public Vaporeon() {
        super(PokemonSpecies.VAPOREON, ElementType.WATER, MAX_HEALTH);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.WATER_GUN);
        addAttack(AttackList.BITE);
        addAttack(AttackList.AQUA_TAIL);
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
}
