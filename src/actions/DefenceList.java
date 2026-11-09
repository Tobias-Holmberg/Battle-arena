package actions;

import pokemons.ElementType;

public class DefenceList {

    //NORMAL DEFENCES
    public static final Defence GROWL =
            new Defence("Growl", ElementType.NORMAL, 5, 1.5);
    public static final Defence ENDURE =
            new Defence("Endure", ElementType.NORMAL, 25, 100);
    public static final Defence PROTECT =
            new Defence("Protect", ElementType.NORMAL, 15, 10);
    public static final Defence DEFENSE_CURL =
            new Defence("Defense Curl", ElementType.NORMAL, 8, 1.7);
    public static final Defence SMOKESCREEN =
            new Defence("Smokescreen", ElementType.NORMAL, 4, 1.33);

    // FIRE DEFENCES

    // WATER DEFENCES
    public static final Defence WITHDRAW =
            new Defence("Withdraw", ElementType.WATER, 5, 1.5);
    public static final Defence WATER_SHIELD =
            new Defence("Water Shield", ElementType.WATER, 8, 2.0);
    public static final Defence AQUA_BARRIER =
            new Defence("Aqua Barrier", ElementType.WATER, 10, 2.5);

    // GRASS DEFENCES
    public static final Defence SLEEP_POWDER =
            new Defence("Sleep Powder", ElementType.GRASS, 20, 50);


    // ELECTRIC DEFENCES
    public static final Defence ELECTRIC_SHIELD =
            new Defence("Electric Shield", ElementType.ELECTRIC, 8, 2.0);
    public static final Defence LIGHTNING_BARRIER =
            new Defence("Lightning Barrier", ElementType.ELECTRIC, 14, 3.0);

    //PSYCHIC
    public static final Defence LIGHT_SCREEN =
            new Defence("Light Screen", ElementType.PSYCHIC, 6, 1.8);
    public static final Defence REFLECT =
            new Defence("Reflect", ElementType.PSYCHIC, 8, 2.0);
    public static final Defence AMNESIA =
            new Defence("Amnesia", ElementType.PSYCHIC, 9, 2.5);

    //FIGHTING
    public static final Defence DETECT =
            new Defence("Detect", ElementType.FIGHTING, 13, 5.0);

    //STEEL
    public static final Defence IRON_DEFENSE =
            new Defence("Iron Defense", ElementType.STEEL, 8, 1.8);

    //POISON
    public static final Defence ACID_ARMOR =
            new Defence("Acid Armor", ElementType.POISON, 5, 1.5);


}

