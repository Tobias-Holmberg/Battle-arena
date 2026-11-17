
package actions;

import pokemons.ElementType;

public class DefenceList {

    // NORMAL DEFENCES
    public static final Defence GROWL =
            new Defence("Growl", ElementType.NORMAL, 1.5, 5);
    public static final Defence ENDURE =
            new Defence("Endure", ElementType.NORMAL, 100, 25);
    public static final Defence PROTECT =
            new Defence("Protect", ElementType.NORMAL, 10, 15);
    public static final Defence DEFENSE_CURL =
            new Defence("Defense Curl", ElementType.NORMAL, 1.7, 8);
    public static final Defence SMOKESCREEN =
            new Defence("Smokescreen", ElementType.NORMAL, 1.33, 4);

    // FIRE DEFENCES

    // WATER DEFENCES
    public static final Defence WITHDRAW =
            new Defence("Withdraw", ElementType.WATER, 1.5, 5);
    public static final Defence WATER_SHIELD =
            new Defence("Water Shield", ElementType.WATER, 2.0, 8);
    public static final Defence AQUA_BARRIER =
            new Defence("Aqua Barrier", ElementType.WATER, 2.5, 10);

    // GRASS DEFENCES
    public static final Defence SLEEP_POWDER =
            new Defence("Sleep Powder", ElementType.GRASS, 50, 20);

    // ELECTRIC DEFENCES
    public static final Defence ELECTRIC_SHIELD =
            new Defence("Electric Shield", ElementType.ELECTRIC, 2.0, 8);
    public static final Defence LIGHTNING_BARRIER =
            new Defence("Lightning Barrier", ElementType.ELECTRIC, 3.0, 14);

    // PSYCHIC
    public static final Defence LIGHT_SCREEN =
            new Defence("Light Screen", ElementType.PSYCHIC, 1.8, 6);
    public static final Defence REFLECT =
            new Defence("Reflect", ElementType.PSYCHIC, 2.0, 8);
    public static final Defence AMNESIA =
            new Defence("Amnesia", ElementType.PSYCHIC, 2.5, 9);

    // FIGHTING
    public static final Defence DETECT =
            new Defence("Detect", ElementType.FIGHTING, 5.0, 13);

    // STEEL
    public static final Defence IRON_DEFENSE =
            new Defence("Iron Defense", ElementType.STEEL, 1.8, 8);

    // POISON
    public static final Defence ACID_ARMOR =
            new Defence("Acid Armor", ElementType.POISON, 1.5, 5);
}
