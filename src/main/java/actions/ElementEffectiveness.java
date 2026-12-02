package actions;

import pokemons.ElementType;

import java.util.Map;

public class ElementEffectiveness {


    private static final Map<ElementType, Map<ElementType, Double>> EFFECTIVENESS =
            Map.ofEntries(

                    Map.entry(ElementType.BUG, Map.ofEntries(
                            Map.entry(ElementType.GRASS, 2.0),
                            Map.entry(ElementType.PSYCHIC, 2.0),
                            Map.entry(ElementType.DARK, 2.0),
                            Map.entry(ElementType.FIRE, 0.5),
                            Map.entry(ElementType.FIGHTING, 0.5),
                            Map.entry(ElementType.POISON, 0.5),
                            Map.entry(ElementType.FLYING, 0.5),
                            Map.entry(ElementType.GHOST, 0.5),
                            Map.entry(ElementType.STEEL, 0.5)
                            // Map.entry(ElementType.FAIRY, 0.5)
                    )),

                    Map.entry(ElementType.DARK, Map.ofEntries(
                            Map.entry(ElementType.PSYCHIC, 2.0),
                            Map.entry(ElementType.GHOST, 2.0),
                            Map.entry(ElementType.FIGHTING, 0.5),
                            Map.entry(ElementType.DARK, 0.5)
                            // Map.entry(ElementType.FAIRY, 0.5)
                    )),

                    Map.entry(ElementType.DRAGON, Map.ofEntries(
                            Map.entry(ElementType.DRAGON, 2.0),
                            Map.entry(ElementType.STEEL, 0.5)
                            // Map.entry(ElementType.FAIRY, 0.0)
                    )),

                    Map.entry(ElementType.ELECTRIC, Map.ofEntries(
                            Map.entry(ElementType.WATER, 2.0),
                            Map.entry(ElementType.FLYING, 2.0),
                            Map.entry(ElementType.ELECTRIC, 0.5),
                            Map.entry(ElementType.GRASS, 0.5),
                            Map.entry(ElementType.DRAGON, 0.5),
                            Map.entry(ElementType.GROUND, 0.0)
                    )),

                    Map.entry(ElementType.FIGHTING, Map.ofEntries(
                            Map.entry(ElementType.NORMAL, 2.0),
                            Map.entry(ElementType.ICE, 2.0),
                            Map.entry(ElementType.ROCK, 2.0),
                            Map.entry(ElementType.DARK, 2.0),
                            Map.entry(ElementType.STEEL, 2.0),
                            Map.entry(ElementType.POISON, 0.5),
                            Map.entry(ElementType.FLYING, 0.5),
                            Map.entry(ElementType.PSYCHIC, 0.5),
                            Map.entry(ElementType.BUG, 0.5),
                            // Map.entry(ElementType.FAIRY, 0.5),
                            Map.entry(ElementType.GHOST, 0.0)
                    )),

                    Map.entry(ElementType.FIRE, Map.ofEntries(
                            Map.entry(ElementType.GRASS, 2.0),
                            Map.entry(ElementType.ICE, 2.0),
                            Map.entry(ElementType.BUG, 2.0),
                            Map.entry(ElementType.STEEL, 2.0),
                            Map.entry(ElementType.WATER, 0.5),
                            Map.entry(ElementType.FIRE, 0.5),
                            Map.entry(ElementType.ROCK, 0.5),
                            Map.entry(ElementType.DRAGON, 0.5)
                    )),

                    Map.entry(ElementType.FLYING, Map.ofEntries(
                            Map.entry(ElementType.FIGHTING, 2.0),
                            Map.entry(ElementType.BUG, 2.0),
                            Map.entry(ElementType.GRASS, 2.0),
                            Map.entry(ElementType.ELECTRIC, 0.5),
                            Map.entry(ElementType.ROCK, 0.5),
                            Map.entry(ElementType.STEEL, 0.5)
                    )),

                    Map.entry(ElementType.GHOST, Map.ofEntries(
                            Map.entry(ElementType.PSYCHIC, 2.0),
                            Map.entry(ElementType.GHOST, 2.0),
                            Map.entry(ElementType.DARK, 0.5),
                            Map.entry(ElementType.NORMAL, 0.0)
                    )),

                    Map.entry(ElementType.GRASS, Map.ofEntries(
                            Map.entry(ElementType.WATER, 2.0),
                            Map.entry(ElementType.GROUND, 2.0),
                            Map.entry(ElementType.ROCK, 2.0),
                            Map.entry(ElementType.FIRE, 0.5),
                            Map.entry(ElementType.GRASS, 0.5),
                            Map.entry(ElementType.POISON, 0.5),
                            Map.entry(ElementType.FLYING, 0.5),
                            Map.entry(ElementType.BUG, 0.5),
                            Map.entry(ElementType.DRAGON, 0.5),
                            Map.entry(ElementType.STEEL, 0.5)
                    )),

                    Map.entry(ElementType.GROUND, Map.ofEntries(
                            Map.entry(ElementType.FIRE, 2.0),
                            Map.entry(ElementType.ELECTRIC, 2.0),
                            Map.entry(ElementType.POISON, 2.0),
                            Map.entry(ElementType.ROCK, 2.0),
                            Map.entry(ElementType.STEEL, 2.0),
                            Map.entry(ElementType.GRASS, 0.5),
                            Map.entry(ElementType.BUG, 0.5),
                            Map.entry(ElementType.FLYING, 0.0)
                    )),

                    Map.entry(ElementType.ICE, Map.ofEntries(
                            Map.entry(ElementType.DRAGON, 2.0),
                            Map.entry(ElementType.FLYING, 2.0),
                            Map.entry(ElementType.GRASS, 2.0),
                            Map.entry(ElementType.GROUND, 2.0),
                            Map.entry(ElementType.FIRE, 0.5),
                            Map.entry(ElementType.ICE, 0.5),
                            Map.entry(ElementType.STEEL, 0.5),
                            Map.entry(ElementType.WATER, 0.5)
                    )),

                    Map.entry(ElementType.NORMAL, Map.ofEntries(
                            Map.entry(ElementType.ROCK, 0.5),
                            Map.entry(ElementType.STEEL, 0.5),
                            Map.entry(ElementType.GHOST, 0.0)
                    )),

                    Map.entry(ElementType.POISON, Map.ofEntries(
                            Map.entry(ElementType.GRASS, 2.0),
                            // Map.entry(ElementType.FAIRY, 2.0),
                            Map.entry(ElementType.POISON, 0.5),
                            Map.entry(ElementType.GROUND, 0.5),
                            Map.entry(ElementType.ROCK, 0.5),
                            Map.entry(ElementType.GHOST, 0.5),
                            Map.entry(ElementType.STEEL, 0.0)
                    )),

                    Map.entry(ElementType.PSYCHIC, Map.ofEntries(
                            Map.entry(ElementType.FIGHTING, 2.0),
                            Map.entry(ElementType.POISON, 2.0),
                            Map.entry(ElementType.PSYCHIC, 0.5),
                            Map.entry(ElementType.STEEL, 0.5),
                            Map.entry(ElementType.DARK, 0.0)
                    )),

                    Map.entry(ElementType.ROCK, Map.ofEntries(
                            Map.entry(ElementType.FIRE, 2.0),
                            Map.entry(ElementType.ICE, 2.0),
                            Map.entry(ElementType.FLYING, 2.0),
                            Map.entry(ElementType.BUG, 2.0),
                            Map.entry(ElementType.FIGHTING, 0.5),
                            Map.entry(ElementType.GROUND, 0.5),
                            Map.entry(ElementType.STEEL, 0.5)
                    )),

                    Map.entry(ElementType.STEEL, Map.ofEntries(
                            Map.entry(ElementType.ICE, 2.0),
                            Map.entry(ElementType.ROCK, 2.0),
                            // Map.entry(ElementType.FAIRY, 2.0),
                            Map.entry(ElementType.FIRE, 0.5),
                            Map.entry(ElementType.WATER, 0.5),
                            Map.entry(ElementType.ELECTRIC, 0.5),
                            Map.entry(ElementType.STEEL, 0.5)
                    )),

                    Map.entry(ElementType.WATER, Map.ofEntries(
                            Map.entry(ElementType.FIRE, 2.0),
                            Map.entry(ElementType.GROUND, 2.0),
                            Map.entry(ElementType.ROCK, 2.0),
                            Map.entry(ElementType.GRASS, 0.5),
                            Map.entry(ElementType.WATER, 0.5),
                            Map.entry(ElementType.DRAGON, 0.5)
                    ))
            );

    public static double getMultiplier(ElementType attackType, ElementType defenderType) {
        return EFFECTIVENESS
                .getOrDefault(attackType, Map.of()) //  returns empty map if there is no attackType in the map
                .getOrDefault(defenderType, 1.0);
    }
}
