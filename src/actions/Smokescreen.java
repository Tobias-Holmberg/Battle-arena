package actions;

public class Smokescreen extends Defence{

    private static final int SCREEN_FACTOR = 3;
    private static final int MANA_COST = 10;

    public Smokescreen() {
        super(MANA_COST);
    }

    @Override
    public int reduceDamage(int damage) {

        return Math.max(0, (int)(damage / SCREEN_FACTOR ));
    }

    @Override
    public String getDescription() {
        return "Smoke screen (damage/3, " + super.getDescription() + ")";
    }
}
