public class Attacks {
    protected String name;
    protected String type;
    protected int damage;
    protected int manaCost;

    public Attacks(String name, String type, int damage, int manaCost) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.manaCost = manaCost;
    }
}