package Pokemons;
import Attacks.AttackList;

public class Vaporeon extends Pokemon {

    private static final String VAPOREON = "Vaporeon";
    private static final int MAX_HEALTH = 130;
    private static final int MAX_MANA = 25;

    public Vaporeon(int currentHealth, int currentMana) {
        super(VAPOREON, ElementType.WATER, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.WATER_GUN);
        addAttack(AttackList.BITE);
        addAttack(AttackList.AQUA_TAIL);
    }

    /*
    HP: 130 (basstat)
    Water
    Super effective mot: Fire, Ground, Rock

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
