package pokemons;
import attacks.AttackList;

public class Bulbasaur extends Pokemon {
    private static final String BULBASAUR = "Bulbasaur";

    private static final int MAX_HEALTH = 115;
    private static final int MAX_MANA = 25;

    public Bulbasaur(int currentHealth, int currentMana) {
        super(BULBASAUR, ElementType.GRASS, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);

        addAttack(AttackList.TACKLE);
        addAttack(AttackList.RAZOR_LEAF);
        addAttack(AttackList.POISON_POWDER);//Göra om
        addAttack(AttackList.MEGA_DRAIN);
    }
}
    /*

        HP: 115 (basstat)
        Mana: 25
        Grass
        Super effective mot: Grass

        Tackle
        Damage: 10
        Mana: 3
        Typ: Normal
        Bulbasaurs basattack, motsvarar Quick Attack hos Eeveelutions.

        Razor Leaf
        Damage: 15
        Mana: 5
        Typ: Grass
        Motsvarar Ember / Water Gun / Thunder Shock / Confusion.

        Poison Powder
        Damage: 0 (status)
        Mana: 5
        Typ: Poison
        Ger poison‑effekt som skadar varje runda.
        Motsvarar Bite / Fire Fang / Thunder Fang i “värde”, fast som kontroll‑move.

        Mega Drain
        Damage: 12
        Mana: 6
        Typ: Grass
        Helar Bulbasaur för 50% av skadan.
        Motsvarar Flamethrower / Thunder / Psychic / Aqua Tail i total nytta, men som sustain‑move.
*/
