package actions;

public class ProtectiveBarrier extends Defence{
    private static final int BARRIER = 20;
    private static final int MANA_COST = 10;

    public ProtectiveBarrier() {
        super(MANA_COST);
    }

    @Override
    public int reduceDamage(int damage) {
        return Math.max(0, damage - BARRIER);
    }

    @Override
    public String getDescription() {
        return "Protective barrier (-" + BARRIER + " HP damage, " + super.getDescription() + ")";
    }
}
