package pokemons;

public enum PokemonSpecies {

    ARTICUNO("Articuno"),           //Ice
    BULBASAUR ("Bulbasaur"),        //Grass
    CHARMANDER("Charmander"),       //Fire
    CUBONE("Cubone"),               //Ground
    DRATINI("Dratini"),             //Dragon
    EEVEE ("Eevee"),                //Normal
    EPSEON("Espeon"),               //Psychic
    FLAREON("Flareon"),             //Fire
    GENGAR("Gengar"),               //Ghost
    GEODUDE("Geodude"),             //Rock
    JOLTEON("Jolteon"),             //Electric
    MACHAMP("Machamp"),             //Fighter
    MEW ("Mew"),                    //Psychic
    PINSIR("Pinsir"),               //Bug
    SANDSHREW("Sandshrew"),         //Ground
    SQUIRTLE("Squirtle"),           //Water
    UMBREON("Umbreon"),             //Dark
    VAPOREON("Vaporeon");           //Water

    private final String displayElement;

    PokemonSpecies(String displayElement) {this.displayElement = displayElement;}
    public String getDisplayName() {return displayElement;}
}

