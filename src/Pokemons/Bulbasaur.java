public class Bulbasaur extends PokemonFactory {
    private static final String BULBASAUR = "Pokemons.Bulbasaur";
    //private static final String TYPE = "Grass";

    private static final int MAX_HEALTH = 80;
    private static final int MAX_MANA = 25;

    public Bulbasaur(String name, PokemonType type, int maxHealth, int currentHealth, int maxMana, int currentMana) {
        super(BULBASAUR, PokemonType.GRASS, MAX_HEALTH, currentHealth, MAX_MANA, currentMana);
    }

    @Override
    public Boolean checkTargetType() {
        if (this.getType().equals(PokemonType.FIRE)) {
            //Water gun * 2 damage

        }
        return true;
    }

    /*

    Ny Pokemons.Bulbasaur HP: 80
    Ny Pokemons.Bulbasaur mana: 25

    🌿 1. Razor Leaf
        Skada: 15
        Mana: 5
        → Motsvarar Vaporeons Water Gun i styrka.

    ☠️ 2. Poison Powder
        Effekt: Poison
        Mana: 5
        → Ger Pokemons.Bulbasaur en unik fördel som Vaporeon inte har.

    🌿 3. Mega Drain
        Skada: 12
        Helar 50% av skadan
        Mana: 6
        → Ger Pokemons.Bulbasaur hållbarhet som matchar Vaporeons tank‑känsla.

    🐾 4. Tackle
        Skada: 10
        Mana: 3
        → Billig attack, motsvarar Vaporeons Quick Attack.
     */
}
