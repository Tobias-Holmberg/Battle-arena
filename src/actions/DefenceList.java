
package actions;

import pokemons.ElementType;

public class DefenceList {

    // BUG - protective formations and distraction
    public static final Defence STRING_SHOT =
            new Defence("String Shot", ElementType.BUG, 1.3, 5);
    public static final Defence RAGE_POWDER =
            new Defence("Rage Powder", ElementType.BUG, 2.0, 10);
    public static final Defence DEFEND_ORDER =
            new Defence("Defend Order", ElementType.BUG, 3.2, 17);

    // DARK - disruption and weakening
    public static final Defence TAUNT =
            new Defence("Taunt", ElementType.DARK, 1.4, 5);
    public static final Defence TORMENT =
            new Defence("Torment", ElementType.DARK, 2.0, 11);
    public static final Defence EMBARGO =
            new Defence("Embargo", ElementType.DARK, 2.8, 15);
    public static final Defence PARTING_SHOT =
            new Defence("Parting Shot", ElementType.DARK, 3.8, 20);

    // DRAGON - powerful defensive abilities
    public static final Defence DRAGON_DANCE =
            new Defence("Dragon Dance", ElementType.DRAGON, 1.8, 9);
    public static final Defence CLANGOROUS_SOUL =
            new Defence("Clangorous Soul", ElementType.DRAGON, 4.0, 20);

    // ELECTRIC - paralysis and disruption
    public static final Defence CHARGE =
            new Defence("Charge", ElementType.ELECTRIC, 1.8, 8);
    public static final Defence THUNDER_WAVE =
            new Defence("Thunder Wave", ElementType.ELECTRIC, 2.5, 12);
    public static final Defence EERIE_IMPULSE =
            new Defence("Eerie Impulse", ElementType.ELECTRIC, 3.5, 18);

    // FIGHTING - physical toughness and blocking
    public static final Defence COACHING =
            new Defence("Coaching", ElementType.FIGHTING, 1.7, 8);
    public static final Defence BULK_UP =
            new Defence("Bulk Up", ElementType.FIGHTING, 2.5, 10);
    public static final Defence QUICK_GUARD =
            new Defence("Quick Guard", ElementType.FIGHTING, 3.5, 15);
    public static final Defence DETECT =
            new Defence("Detect", ElementType.FIGHTING, 4.0, 20);
    public static final Defence MAT_BLOCK =
            new Defence("Mat Block", ElementType.FIGHTING, 4.5, 22);

    // FIRE - burning and deterrence
    public static final Defence SUNNY_DAY =
            new Defence("Sunny Day", ElementType.FIRE, 1.5, 6);
    public static final Defence WILL_O_WISP =
            new Defence("Will-O-Wisp", ElementType.FIRE, 2.5, 12);
    public static final Defence BURNING_BULWARK =
            new Defence("Burning Bulwark", ElementType.FIRE, 4.0, 20);

    // FLYING - evasion and agility
    public static final Defence DEFOG =
            new Defence("Defog", ElementType.FLYING, 1.3, 5);
    public static final Defence TAILWIND =
            new Defence("Tailwind", ElementType.FLYING, 2.2, 10);
    public static final Defence FEATHER_DANCE =
            new Defence("Feather Dance", ElementType.FLYING, 3.5, 17);

    // GHOST - supernatural protection
    public static final Defence CONFUSE_RAY =
            new Defence("Confuse Ray", ElementType.GHOST, 1.8, 9);
    public static final Defence GRUDGE =
            new Defence("Grudge", ElementType.GHOST, 3.0, 15);
    public static final Defence DESTINY_BOND =
            new Defence("Destiny Bond", ElementType.GHOST, 5.0, 20);

    // GRASS - natural barriers and status effects
    public static final Defence GRASSY_TERRAIN =
            new Defence("Grassy Terrain", ElementType.GRASS, 1.6, 7);
    public static final Defence LEECH_SEED =
            new Defence("Leech Seed", ElementType.GRASS, 2.3, 10);
    public static final Defence COTTON_GUARD =
            new Defence("Cotton Guard", ElementType.GRASS, 3.0, 15);
    public static final Defence SLEEP_POWDER =
            new Defence("Sleep Powder", ElementType.GRASS, 5.0, 20);

    // GROUND - environmental protection
    public static final Defence SAND_ATTACK =
            new Defence("Sand Attack", ElementType.GROUND, 1.4, 5);
    public static final Defence MUD_SPORT =
            new Defence("Mud Sport", ElementType.GROUND, 2.2, 10);

    // ICE - barriers and weather protection
    public static final Defence MIST =
            new Defence("Mist", ElementType.ICE, 1.7, 8);
    public static final Defence HAZE =
            new Defence("Haze", ElementType.ICE, 2.3, 11);
    public static final Defence SNOWSCAPE =
            new Defence("Snowscape", ElementType.ICE, 3.0, 14);
    public static final Defence AURORA_VEIL =
            new Defence("Aurora Veil", ElementType.ICE, 4.5, 22);

    // NORMAL - versatile protection
    public static final Defence GROWL =
            new Defence("Growl", ElementType.NORMAL, 1.3, 5);
    public static final Defence SMOKESCREEN =
            new Defence("Smokescreen", ElementType.NORMAL, 1.7, 8);
    public static final Defence DEFENSE_CURL =
            new Defence("Defense Curl", ElementType.NORMAL, 2.2, 10);
    public static final Defence SUBSTITUTE =
            new Defence("Substitute", ElementType.NORMAL, 3.2, 15);
    public static final Defence PROTECT =
            new Defence("Protect", ElementType.NORMAL, 10, 20);
    public static final Defence ENDURE =
            new Defence("Endure", ElementType.NORMAL, 100, 25);

    // POISON - weakening opponents
    public static final Defence POISON_GAS =
            new Defence("Poison Gas", ElementType.POISON, 1.5, 6);
    public static final Defence TOXIC =
            new Defence("Toxic", ElementType.POISON, 2.2, 10);
    public static final Defence TOXIC_SPIKES =
            new Defence("Toxic Spikes", ElementType.POISON, 3.0, 16);
    public static final Defence ACID_ARMOR =
            new Defence("Acid Armor", ElementType.POISON, 4.0, 20);

    // PSYCHIC - mental barriers and resilience
    public static final Defence LIGHT_SCREEN =
            new Defence("Light Screen", ElementType.PSYCHIC, 2.0, 10);
    public static final Defence REFLECT =
            new Defence("Reflect", ElementType.PSYCHIC, 2.6, 14);
    public static final Defence AMNESIA =
            new Defence("Amnesia", ElementType.PSYCHIC, 3.5, 18);
    public static final Defence COSMIC_POWER =
            new Defence("Cosmic Power", ElementType.PSYCHIC, 4.5, 22);

    // ROCK - environmental protection
    public static final Defence SANDSTORM =
            new Defence("Sandstorm", ElementType.ROCK, 1.8, 9);
    public static final Defence WIDE_GUARD =
            new Defence("Wide Guard", ElementType.ROCK, 3.8, 20);

    // STEEL - exceptional physical defence
    public static final Defence IRON_DEFENSE =
            new Defence("Iron Defense", ElementType.STEEL, 2.5, 13);

    // WATER - fluid movement and elemental protection
    public static final Defence WITHDRAW =
            new Defence("Withdraw", ElementType.WATER, 1.8, 8);
    public static final Defence RAIN_DANCE =
            new Defence("Rain Dance", ElementType.WATER, 2.5, 12);
    public static final Defence WATER_SPORT =
            new Defence("Water Sport", ElementType.WATER, 3.5, 19);
}

