package Pokemons;
import Attacks.AttackList;

public class Flareon extends Pokemon {

    private static final String FLAREON = "Flareon";
    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 25;

    public Flareon(int currentHealth, int currentMana) {
        super(FLAREON, ElementType.FIRE, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.QUICK_ATTACK);
        addAttack(AttackList.EMBER);
        addAttack(AttackList.FIRE_FANG);
        addAttack(AttackList.FLAMETHROWER);
    }
}
/*
        HP: 115 (basstat)
        Mana: 25
        Water
        Super effective mot: Fire, Ground, Rock

        Quick Attack
        Damage: 10
        Mana: 3
        Typ: Normal
        Billig standardattack, samma som Vaporeon och Pokemons.Jolteon.

        Ember
        Damage: 15
        Mana: 5
        Typ: Fire
        Motsvarar Water Gun / Razor Leaf / Thunder Shock.

        Fire Fang
        Damage: 18
        Mana: 7
        Typ: Fire
        Motsvarar Bite (Vaporeon) och Thunder Fang (Pokemons.Jolteon).

        Flamethrower
        Damage: 25
        Mana: 10
        Typ: Fire
        Flareons starkaste attack, motsvarar Aqua Tail / Thunder / Mega Drain‑värde.
*/

