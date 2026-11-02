package actions;

public class VineWhip extends Attack {
    private static final int MANA_COST = 3;
    public static final int DAMAGE = 25;

    public VineWhip() {
        super(MANA_COST, DAMAGE);
    }

    @Override
    public String getDescription() {
        return "Grass attack Vine Whip " + super.getDescription();
    }
}
