package actions;

public class Ember extends Attack {

    private static final int MANA_COST = 4;
    private static final int DAMAGE = 40;

    public Ember() {
        super(MANA_COST, DAMAGE);
    }

    @Override
    public String getDescription() {
        return "Fire attack Ember " + super.getDescription();
    }
}
