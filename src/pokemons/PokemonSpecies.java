package pokemons;

import java.util.function.Supplier;

public enum PokemonSpecies {
    ARTICUNO(ElementType.ICE, Articuno::new),               //Ice
    BULBASAUR(ElementType.GRASS, Bulbasaur::new),           //Grass
    CHARMANDER(ElementType.FIRE, Charmander::new),          //Fire
    CUBONE(ElementType.GROUND, Cubone::new),                //Ground
    DRATINI(ElementType.DRAGON, Dratini::new),              //Dragon
    EEVEE (ElementType.NORMAL, Eevee::new),                 //Normal
    EPSEON(ElementType.PSYCHIC, Espeon::new),               //Psychic
    FLAREON(ElementType.FIRE, Flareon::new),                //Fire
    GENGAR(ElementType.GHOST, Gengar::new),                 //Ghost
    GEODUDE(ElementType.ROCK, Geodude::new),                //Rock
    JOLTEON(ElementType.ELECTRIC, Jolteon::new),            //Electric
    KOFFING(ElementType.POISON, Koffing::new),              //Poison
    MACHAMP(ElementType.FIGHTING, Machamp::new),            //Fighter
    MEW (ElementType.PSYCHIC, Mew::new),                    //Psychic
    PIDGEY(ElementType.PSYCHIC, Pidgey::new),               //Flying
    PINSIR(ElementType.BUG, Pinsir::new),                   //Bug
    SANDSHREW(ElementType.GROUND, Sandshrew::new),          //Ground
    STEELIX(ElementType.STEEL, Steelix::new),               //Steel
    SQUIRTLE(ElementType.WATER, Squirtle::new),             //Water
    UMBREON(ElementType.DARK, Umbreon::new),                //Dark
    VAPOREON(ElementType.WATER, Vaporeon::new);             //Water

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
