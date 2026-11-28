package actions;
import pokemons.ElementType;

public class AttackList {

    //BUG ATTACKS
    public static final Attack BUG_BITE = new Attack("Bug Bite", ElementType.BUG, 15, 5);
    public static final Attack X_SCISSOR = new Attack("X-Scissor", ElementType.BUG, 28, 10);

    //DARK ATTACKS
    public static final Attack BITE = new Attack("Bite", ElementType.DARK, 18, 7);
    public static final Attack PURSUIT = new Attack("Pursuit", ElementType.DARK, 15, 5);
    public static final Attack DARK_PULSE = new Attack("Dark Pulse", ElementType.DARK, 25, 10);
    public static final Attack CRUNCH = new Attack("Crunch", ElementType.DARK, 20, 7);

    //DRAGON ATTACKS
    public static final Attack TWISTER = new Attack("Twister", ElementType.DRAGON, 15, 5);
    public static final Attack DRAGON_PULSE = new Attack("Dragon Pulse", ElementType.DRAGON, 25, 10);

    //ELECTRIC ATTACKS
    public static final Attack THUNDER_SHOCK = new Attack("Thunder Shock", ElementType.ELECTRIC, 15, 5);
    public static final Attack THUNDER_FANG = new Attack("Thunder Fang", ElementType.ELECTRIC, 18, 7);
    public static final Attack THUNDER = new Attack("Thunder", ElementType.ELECTRIC, 25, 10);

    //FIGHTING ATTACKS
    public static final Attack SUBMISSION = new Attack("Submission", ElementType.FIGHTING, 22, 8);
    public static final Attack KARATE_CHOP = new Attack("Karate Chop", ElementType.FIGHTING, 15, 4);
    public static final Attack LOW_SWEEP = new Attack("Low Sweep", ElementType.FIGHTING, 18, 6);
    public static final Attack SEISMIC_TOSS = new Attack("Seismic Toss", ElementType.FIGHTING, 20, 7);
    public static final Attack DYNAMIC_PUNCH = new Attack("Dynamic Punch", ElementType.FIGHTING, 25, 12);

    //FIRE ATTACKS
    public static final Attack EMBER = new Attack("Ember", ElementType.FIRE, 15, 5);
    public static final Attack FIRE_FANG = new Attack("Fire Fang", ElementType.FIRE, 18, 7);
    public static final Attack FLAMETHROWER = new Attack("Flamethrower", ElementType.FIRE, 25, 10);

    //FLYING ATTACKS
    public static final Attack GUST = new Attack("Gust", ElementType.FLYING, 10, 3);
    public static final Attack AIR_CUTTER = new Attack("Air Cutter", ElementType.FLYING, 18, 7);
    public static final Attack FLY = new Attack("Fly", ElementType.FLYING, 25, 10);
    public static final Attack WING_ATTACK = new Attack("Wing Attack", ElementType.FLYING, 18, 7);

    //GHOST ATTACKS
    public static final Attack LICK = new Attack("Lick", ElementType.GHOST, 12, 3);
    public static final Attack SHADOW_BALL = new Attack("Shadow Ball", ElementType.GHOST, 25, 10);

    //GRASS ATTACKS
    public static final Attack RAZOR_LEAF = new Attack("Razor Leaf", ElementType.GRASS, 15, 5);
    public static final Attack MEGA_DRAIN = new Attack("Mega Drain", ElementType.GRASS, 17, 6);

    //GROUND ATTACKS
    public static final Attack SAND_ATTACK = new Attack("Sand Attack", ElementType.GROUND, 13, 4);
    public static final Attack EARTHQUAKE = new Attack("Earthquake", ElementType.GROUND, 25, 10);
    public static final Attack BONE_CLUB = new Attack("Bone Club", ElementType.GROUND, 10, 3);
    public static final Attack BONEMERANG = new Attack("Bonemerang", ElementType.GROUND, 18, 7);
    public static final Attack MUD_SLAP = new Attack("Mud Slap", ElementType.GROUND, 15, 5);

    //ICE ATTACKS
    public static final Attack ICE_SHARD = new Attack("Ice Shard", ElementType.ICE, 15, 5);
    public static final Attack ICE_BEAM = new Attack("Ice Beam", ElementType.ICE, 25, 10);

    //NORMAL ATTACKS
    public static final Attack QUICK_ATTACK = new Attack("Quick Attack", ElementType.NORMAL, 12, 4);
    public static final Attack TACKLE = new Attack("Tackle", ElementType.NORMAL, 10, 3);
    public static final Attack SCRATCH = new Attack("Scratch", ElementType.NORMAL, 10, 3);
    public static final Attack POUND = new Attack("Pound", ElementType.NORMAL, 10, 3);
    public static final Attack SWIFT = new Attack("Swift", ElementType.NORMAL, 25, 10);
    public static final Attack HEADBUTT = new Attack("Headbutt", ElementType.NORMAL, 15, 5);
    public static final Attack VICE_GRIP = new Attack("Vice Grip", ElementType.NORMAL, 12, 3);
    public static final Attack WRAP = new Attack("Wrap", ElementType.NORMAL, 10, 3);
    public static final Attack SLAM = new Attack("Slam", ElementType.NORMAL, 20, 7);

    //POISON ATTACKS
    public static final Attack POISON_POWDER = new Attack("Poison Powder", ElementType.POISON, 15, 5);
    public static final Attack POISON_JAB = new Attack("Poison JaB", ElementType.POISON, 18, 6);
    public static final Attack SMOG = new Attack("Smog", ElementType.POISON, 15, 5);
    public static final Attack SLUDGE = new Attack("Sludge", ElementType.POISON, 18, 7);
    public static final Attack SLUDGE_BOMB = new Attack("Sludge Bombe", ElementType.POISON, 25, 10);

    //PSYCHIC ATTACKS
    public static final Attack CONFUSION = new Attack("Confusion", ElementType.PSYCHIC, 15, 5);
    public static final Attack PSYCHIC = new Attack("Psychic", ElementType.PSYCHIC, 25, 10);
    public static final Attack PSYBEAM = new Attack("Psybeam", ElementType.PSYCHIC, 18, 7);

    //ROCK ATTACKS
    public static final Attack ROLLOUT = new Attack("Rollout", ElementType.ROCK, 18, 7);
    public static final Attack ANCIENT_POWER = new Attack("Ancient Power", ElementType.ROCK, 18, 7);
    public static final Attack ROCK_THROW = new Attack("Rock Throw", ElementType.ROCK, 12, 3);
    public static final Attack ROCK_SLIDE = new Attack("Rock Slide", ElementType.ROCK, 25, 10);

    //STEEL ATTACKS
    public static final Attack IRON_TAIL = new Attack("Iron Tail", ElementType.STEEL, 12, 3);

    // WATER ATTACKS
    public static final Attack WATER_GUN = new Attack("Water gun", ElementType.WATER, 15, 5);
    public static final Attack AQUA_TAIL = new Attack("Aqua Tail", ElementType.WATER, 25, 10);
}