public class Charmander extends PokemonFactory{
    private static final String CHARMANDER = "Charmander";
    //private static final String TYPE = "Fire";

    private static final int MAX_HEALTH = 75;
    private static final int MAX_MANA = 25;


    public Charmander(String name, PokemonType type, int maxHealth, int currentHealth, int maxMana, int currentMana) {
        super(CHARMANDER, PokemonType.FIRE, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);
    }

    /*
    Ny Charmander HP: 75
    Ny Charmander mana: 25

    🔥 1. Ember
        Skada: 12
        Mana: 4
        → Charmanders motsvarighet till Razor Leaf / Water Gun.

    🔥 2. Fire Fang
        Skada: 18
        Mana: 7
        → Lite dyrare, motsvarar Vaporeons Aqua Tail i styrka.

    🐾 3. Scratch
        Skada: 10
        Mana: 3
        → Billig attack, motsvarar Bulbasaurs Tackle och Vaporeons Quick Attack.

    🔥 4. Flamethrower
        Skada: 25
        Mana: 10
        → Charmanders “stora attack”, motsvarar Vaporeons starkare moves.
    */
}
