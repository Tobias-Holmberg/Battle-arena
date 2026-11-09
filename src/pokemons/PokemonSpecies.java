package pokemons;
import attacks.Attack;
import attacks.AttackList;

public enum PokemonSpecies {
    ARTICUNO(ElementType.ICE, 135,
            new Attack[]{
                    AttackList.GUST,
                    AttackList.ICE_SHARD,
                    AttackList.AIR_CUTTER,
                    AttackList.ICE_BEAM
            }
    ),           //Ice
    BULBASAUR(ElementType.GRASS, 115,
            new Attack[]{
                    AttackList.TACKLE,
                    AttackList.RAZOR_LEAF,
                    AttackList.POISON_POWDER,//Göra om
                    AttackList.MEGA_DRAIN
            }
    ),        //Grass
    CHARMANDER(ElementType.FIRE,105,
            new Attack[]{
                    AttackList.SCRATCH,
                    AttackList.EMBER,
                    AttackList.FIRE_FANG,
                    AttackList.FLAMETHROWER
            }
    ),       //Fire
    CUBONE(ElementType.GROUND,120,
            new Attack[]{
                    AttackList.BONE_CLUB,
                    AttackList.HEADBUTT,
                    AttackList.BONEMERANG,
                    AttackList.EARTHQUAKE
            }
    ),               //Ground
    DRATINI(ElementType.DRAGON,115,
            new Attack[]{
                    AttackList.WRAP,
                    AttackList.TWISTER,
                    AttackList.SLAM,
                    AttackList.DRAGON_PULSE
            }

    ),             //Dragon
    EEVEE (ElementType.NORMAL,110,
            new Attack[]{
                    AttackList.TACKLE,
                    AttackList.QUICK_ATTACK,
                    AttackList.BITE,
                    AttackList.SWIFT
            }

    ),                //Normal
    EPSEON(ElementType.PSYCHIC,115,
            new Attack[]{
                    AttackList.QUICK_ATTACK,
                    AttackList.CONFUSION,
                    AttackList.PSYBEAM,
                    AttackList.PSYCHIC
            }

    ),               //Psychic
    FLAREON(ElementType.FIRE, 115,
            new Attack[]{
                    AttackList.QUICK_ATTACK,
                    AttackList.EMBER,
                    AttackList.FIRE_FANG,
                    AttackList.FLAMETHROWER
            }

    ),             //Fire
    GENGAR(ElementType.GHOST,120,
            new Attack[]{
                    AttackList.LICK,
                    AttackList.POISON_JAB,
                    AttackList.SHADOW_BALL,
                    AttackList.DARK_PULSE
            }
    ),               //Ghost
    GEODUDE(ElementType.ROCK, 125,
            new Attack[]{
                    AttackList.ROCK_THROW,
                    AttackList.MUD_SLAP,
                    AttackList.ROLLOUT,
                    AttackList.ROCK_SLIDE
            }

    ),             //Rock
    JOLTEON(ElementType.ELECTRIC,110,
            new Attack[]{
                    AttackList.QUICK_ATTACK,
                    AttackList.THUNDER_SHOCK,
                    AttackList.THUNDER_FANG,
                    AttackList.THUNDER
            }

    ),             //Electric
    MACHAMP(ElementType.FIGHTING, 130,
            new Attack[]{
                    AttackList.KARATE_CHOP,
                    AttackList.LOW_SWEEP,
                    AttackList.SEISMIC_TOSS,
                    AttackList.DYNAMIC_PUNCH
            }

    ),             //Fighter
    MEW (ElementType.PSYCHIC, 135,
            new Attack[]{
                    AttackList.POUND,
                    AttackList.CONFUSION,
                    AttackList.ANCIENT_POWER,
                    AttackList.PSYCHIC
            }

    ),                    //Psychic
    PINSIR(ElementType.BUG, 125,
            new Attack[]{
                    AttackList.VICE_GRIP,
                    AttackList.BUG_BITE,
                    AttackList.SUBMISSION,
                    AttackList.X_SCISSOR
            }

    ),               //Bug
    SANDSHREW(ElementType.GROUND,115,
            new Attack[]{
                    AttackList.SCRATCH,
                    AttackList.SAND_ATTACK, // Gör om
                    AttackList.ROLLOUT,
                    AttackList.EARTHQUAKE
            }

    ),         //Ground
    SQUIRTLE(ElementType.WATER,120,
            new Attack[]{
                    AttackList.TACKLE,
                    AttackList.WATER_GUN,
                    AttackList.BITE,
                    AttackList.AQUA_TAIL
            }

    ),           //Water
    UMBREON(ElementType.DARK,140,
            new Attack[]{
                    AttackList.QUICK_ATTACK,
                    AttackList.PURSUIT,
                    AttackList.BITE,
                    AttackList.DARK_PULSE
            }

    ),             //Dark
    VAPOREON(ElementType.WATER,130,
            new Attack[]{
                    AttackList.QUICK_ATTACK,
                    AttackList.WATER_GUN,
                    AttackList.BITE,
                    AttackList.AQUA_TAIL
            }

    );           //Water

    private final ElementType type;
    private final int maxHealth;
    private final Attack[] attacks;


    PokemonSpecies(ElementType type, int maxHealth, Attack[] attacks) {
        this.type = type;
        this.maxHealth = maxHealth;
        this.attacks = attacks;
    }

    public Pokemon create() {
        Pokemon p = new Pokemon(this, type, maxHealth);
        for (Attack a : attacks){
            p.addAttack(a);
        }
        return p;
    }
}

