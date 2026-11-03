package Attacks;
import Pokemons.ElementType;

public class AttackList {

    //BUG ATTACKS

    //DARK ATTACKS
    public static final Attacks BITE = new Attacks("Bite", ElementType.DARK, 18, 7);
    public static final Attacks PURSUIT = new Attacks("Pursuit", ElementType.DARK, 15, 5);
    public static final Attacks DARK_PULSE = new Attacks("Dark Pulse", ElementType.DARK, 25, 10);

    //DRAGON ATTACKS

    //ELECTRIC ATTACKS
    public static final Attacks THUNDER_SHOCK = new Attacks("Thunder Shock", ElementType.ELECTRIC, 15, 5);
    public static final Attacks THUNDER_FANG = new Attacks("Thunder Fang", ElementType.ELECTRIC, 18, 7);
    public static final Attacks THUNDER = new Attacks("Thunder", ElementType.ELECTRIC, 25, 10);


    //FIGHTING ATTACKS

    //FIRE ATTACKS
    public static final Attacks EMBER = new Attacks("Ember", ElementType.FIRE, 15, 5);
    public static final Attacks FIRE_FANG = new Attacks("Fire Fang", ElementType.FIRE, 18, 7);
    public static final Attacks FLAMETHROWER = new Attacks("Flamethrower", ElementType.FIRE, 25, 10);


    //FLYING ATTACKS

    //GHOST ATTACKS

    //GRASS ATTACKS
    public static final Attacks RAZOR_LEAF = new Attacks("Razor Leaf", ElementType.GRASS, 15, 5);
    public static final Attacks MEGA_DRAIN = new Attacks("Mega Drain", ElementType.GRASS, 12, 6);


    //GROUND ATTACKS
    public static final Attacks SAND_ATTACK = new Attacks("Sand Attack", ElementType.GROUND, 0, 5);
    public static final Attacks EARTHQUAKE = new Attacks("Earthquake", ElementType.GROUND, 25, 10);
    public static final Attacks BONE_CLUB = new Attacks("Bone Club", ElementType.GROUND, 10, 3);
    public static final Attacks BONEMERANG = new Attacks("Bonemerang", ElementType.GROUND, 18, 7);


    //ICE ATTACKS

    //NORMAL ATTACKS
    public static final Attacks QUICK_ATTACK = new Attacks("Quick Attack", ElementType.NORMAL, 10, 3);
    public static final Attacks TACKLE = new Attacks("Tackle", ElementType.NORMAL, 10, 3);
    public static final Attacks SCRATCH = new Attacks("Scratch", ElementType.NORMAL, 10, 3);
    public static final Attacks POUND = new Attacks("Pound", ElementType.NORMAL, 10, 3);
    public static final Attacks SWIFT = new Attacks("Swift", ElementType.NORMAL, 25, 10);
    public static final Attacks HEADBUTT = new Attacks("Headbutt", ElementType.NORMAL, 15, 5);

    //POISON ATTACKS
    public static final Attacks POISON_POWDER = new Attacks("Poison Powder", ElementType.POISON, 0, 5);

    //PSYCHIC ATTACKS
    public static final Attacks CONFUSION = new Attacks("Confusion", ElementType.PSYCHIC, 15, 5);
    public static final Attacks PSYCHIC = new Attacks("Psychic", ElementType.PSYCHIC, 25, 10);
    public static final Attacks PSYBEAM = new Attacks("Psybeam", ElementType.PSYCHIC, 18, 7);

    //ROCK ATTACKS
    public static final Attacks ROLLOUT = new Attacks("ROLLOUT", ElementType.ROCK, 18, 7);
    public static final Attacks ANCIENT_POWER = new Attacks("Ancient Power", ElementType.ROCK, 18, 7);

    //STEEL ATTACKS

    // WATER ATTACKS
    public static final Attacks WATER_GUN = new Attacks("Water gun", ElementType.WATER, 15, 5);
    public static final Attacks AQUA_TAIL = new Attacks("Aqua Tail", ElementType.WATER, 25, 10);
}