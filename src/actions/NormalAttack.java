package actions;

public class NormalAttack extends Attack{
    private static final int MANA_COST = 0;
    private static final int DAMAGE = 5;

    public NormalAttack() {
        super(MANA_COST, DAMAGE);
    }

    @Override
    public String getDescription() {
        return "Normal attack " + super.getDescription();
    }
}
