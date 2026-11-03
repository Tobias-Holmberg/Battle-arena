package actions;

public class NormalDefence extends Defence{
    private static final int BLOCK = 2;
    private static final int MANA_COST = 0;

    public NormalDefence() {
        super(MANA_COST);
    }

    @Override
    public int reduceDamage(int damage) {
        return Math.max(0, damage - BLOCK);
    }

    @Override
    public String getDescription() {
        return "Normal defence (-" + BLOCK + " HP damage, " + super.getDescription() + ")";
    }
}
