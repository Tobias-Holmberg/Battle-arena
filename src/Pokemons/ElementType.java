package Pokemons;

public enum PokemonType {
    BUG("Bug"),
    DARK("Dark"),
    DRAGON("Dragon"),
    ELECTRIC("Electric"),
    FIGHTING("Fighting"),
    FIRE("Fire"),
    FLYING("Flying"),
    GHOST("Ghost"),
    GRASS("Grass"),
    GROUND("Ground"),
    ICE("Ice"),
    NORMAL("Normal"),
    POISON("Poison"),
    PSYCHIC("Psychic"),
    ROCK("Rock"),
    STEEL("Steel"),
    WATER("Water");

    private final String displayname;

    PokemonType(String displayname) {this.displayname = displayname;}
    public String getDisplayName() {return displayname;}
}
