package pokemons;
import actions.AttackList;
import actions.DefenceList;

    public class Articuno extends Pokemon {

        private static final int MAX_HEALTH = 135;
        private static final int MAX_MANA = 25;

        public Articuno() {
            super(PokemonSpecies.ARTICUNO, ElementType.ICE, MAX_HEALTH, MAX_MANA);

            addAction(AttackList.GUST);
            addAction(AttackList.ICE_SHARD);
            addAction(AttackList.AIR_CUTTER);
            addAction(AttackList.ICE_BEAM);

            addAction(DefenceList.MIST);
            addAction(DefenceList.TAILWIND);
            addAction(DefenceList.SNOWSCAPE);
            addAction(DefenceList.FEATHER_DANCE);
        }
    }
/*
        HP: 135
        Mana: 25
        Ice

        Even effective mot: Ice the rest                        (Normal dmg)
        Super effective mot: Grass, Ground, Flying, Dragon      (2x dmg)
        Less effective mot: Fire, Water, Steel                  (50% mindre dmg)
        No effective mot: Ingen                                 (0 dmg)

        Gust
        Damage: 10
        Mana: 3
        Typ: Flying
        Standard basattack, motsvarar Pound/Tackle för Flying‑typer.

        Ice Shard
        Damage: 15
        Mana: 5
        Typ: Ice
        Snabb ice attack, motsvarar Ember/Water Gun/Confusion i styrka.

        Air Cutter
        Damage: 18
        Mana: 7
        Typ: Flying
        Mellanattack som passar Articuno eleganta stil.
        Motsvarar Bite / Psybeam / Ancient Power i ditt system.

        Ice Beam
        Damage: 25
        Mana: 10
        Typ: Ice
        Articuno signaturattack.
        Samma styrkenivå som Flamethrower / Psychic / Aqua Tail / Earthquake.
*/
