package pokemon;

import actions.Ember;
import actions.Smokescreen;

public class Charmander extends Pokemon {
    private static final String NAME = "Charmander";
    private static final String TYPE = "Fire";
    private static int MAX_HEALTH = 200;
    private static int MAX_MANA = 100;

    public Charmander() {
        super(NAME, TYPE, MAX_HEALTH, MAX_MANA);
        addAction(new Ember());
        addAction(new Smokescreen());
    }
}
