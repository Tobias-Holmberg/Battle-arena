package actions;
import pokemons.ElementType;

public class AttackList {

    //BUG ATTACKS

    //DARK ATTACKS
    public static final Attack BITE = new Attack("Bite", ElementType.DARK, 18, 7);
    public static final Attack PURSUIT = new Attack("Pursuit", ElementType.DARK, 15, 5);
    public static final Attack DARK_PULSE = new Attack("Dark Pulse", ElementType.DARK, 25, 10);

    //DRAGON ATTACKS

    //ELECTRIC ATTACKS
    public static final Attack THUNDER_SHOCK = new Attack("Thunder Shock", ElementType.ELECTRIC, 15, 5);
    public static final Attack THUNDER_FANG = new Attack("Thunder Fang", ElementType.ELECTRIC, 18, 7);
    public static final Attack THUNDER = new Attack("Thunder", ElementType.ELECTRIC, 25, 10);


    //FIGHTING ATTACKS

    //FIRE ATTACKS
    public static final Attack EMBER = new Attack("Ember", ElementType.FIRE, 15, 5);
    public static final Attack FIRE_FANG = new Attack("Fire Fang", ElementType.FIRE, 18, 7);
    public static final Attack FLAMETHROWER = new Attack("Flamethrower", ElementType.FIRE, 25, 10);


    //FLYING ATTACKS

    //GHOST ATTACKS

    //GRASS ATTACKS
    public static final Attack RAZOR_LEAF = new Attack("Razor Leaf", ElementType.GRASS, 15, 5);
    public static final Attack MEGA_DRAIN = new Attack("Mega Drain", ElementType.GRASS, 12, 6);


    //GROUND ATTACKS
    public static final Attack SAND_ATTACK = new Attack("Sand Attack", ElementType.GROUND, 12, 5);
    public static final Attack EARTHQUAKE = new Attack("Earthquake", ElementType.GROUND, 25, 10);
    public static final Attack BONE_CLUB = new Attack("Bone Club", ElementType.GROUND, 10, 3);
    public static final Attack BONEMERANG = new Attack("Bonemerang", ElementType.GROUND, 18, 7);


    //ICE ATTACKS

    //NORMAL ATTACKS
    public static final Attack QUICK_ATTACK = new Attack("Quick Attack", ElementType.NORMAL, 10, 3);
    public static final Attack TACKLE = new Attack("Tackle", ElementType.NORMAL, 10, 3);
    public static final Attack SCRATCH = new Attack("Scratch", ElementType.NORMAL, 10, 3);
    public static final Attack POUND = new Attack("Pound", ElementType.NORMAL, 10, 3);
    public static final Attack SWIFT = new Attack("Swift", ElementType.NORMAL, 25, 10);
    public static final Attack HEADBUTT = new Attack("Headbutt", ElementType.NORMAL, 15, 5);

    //POISON ATTACKS
    public static final Attack POISON_POWDER = new Attack("Poison Powder", ElementType.POISON, 12, 5);

    //PSYCHIC ATTACKS
    public static final Attack CONFUSION = new Attack("Confusion", ElementType.PSYCHIC, 15, 5);
    public static final Attack PSYCHIC = new Attack("Psychic", ElementType.PSYCHIC, 25, 10);
    public static final Attack PSYBEAM = new Attack("Psybeam", ElementType.PSYCHIC, 18, 7);

    //ROCK ATTACKS
    public static final Attack ROLLOUT = new Attack("ROLLOUT", ElementType.ROCK, 18, 7);
    public static final Attack ANCIENT_POWER = new Attack("Ancient Power", ElementType.ROCK, 18, 7);

    //STEEL ATTACKS

    // WATER ATTACKS
    public static final Attack WATER_GUN = new Attack("Water gun", ElementType.WATER, 15, 5);
    public static final Attack AQUA_TAIL = new Attack("Aqua Tail", ElementType.WATER, 25, 10);
}