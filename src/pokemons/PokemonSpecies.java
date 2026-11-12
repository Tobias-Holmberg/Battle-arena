package pokemons;

import java.util.function.Supplier;

public enum PokemonSpecies {
    /*ARTICUNO(ElementType.ICE, Articuno::new),           //Ice*/
    BULBASAUR(ElementType.GRASS, Bulbasaur::new),        //Grass
    CHARMANDER(ElementType.FIRE, Charmander::new),       //Fire
    CUBONE(ElementType.GROUND, Cubone::new),              //Ground
    //DRATINI(ElementType.DRAGON, Dratini::new),             //Dragon
    EEVEE (ElementType.NORMAL, Eevee::new),                //Normal
    EPSEON(ElementType.PSYCHIC, Espeon::new),               //Psychic
    FLAREON(ElementType.FIRE, Flareon::new),             //Fire
    //GENGAR(ElementType.GHOST),               //Ghost
    //GEODUDE(ElementType.ROCK),             //Rock
    JOLTEON(ElementType.ELECTRIC, Jolteon::new),             //Electric
    //MACHAMP(ElementType.FIGHTING),             //Fighter
    MEW (ElementType.PSYCHIC, Mew::new),                    //Psychic
    //PINSIR(ElementType.BUG),               //Bug
    SANDSHREW(ElementType.GROUND, Sandshrew::new),         //Ground
    SQUIRTLE(ElementType.WATER, Squirtle::new),           //Water
    UMBREON(ElementType.DARK, Umbreon::new),             //Dark
    VAPOREON(ElementType.WATER, Vaporeon::new);           //Water*/

    private final ElementType type;
    private final Supplier<Pokemon> factory;

    PokemonSpecies(ElementType type, Supplier<Pokemon> factory) {
        this.type = type;
        this.factory = factory;
    }

    public ElementType getType() {
        return type;
    }

    public Pokemon create() {
        return factory.get();
    }
}
