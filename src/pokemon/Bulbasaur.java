package pokemon;

import actions.ProtectiveBarrier;
import actions.VineWhip;

public class Bulbasaur extends Pokemon{

    private static final String NAME = "Bulbasaur";
    private static final String TYPE = "Grass";
    private static int MAX_HEALTH = 200;
    private static int MAX_MANA = 100;

    public Bulbasaur() {
        super(NAME, TYPE, MAX_HEALTH, MAX_MANA);
        addAction(new VineWhip());
        addAction(new ProtectiveBarrier());
    }
}
