public class Attacks {
    private String name;
    private AttackType type;
    private int damage;
    private int manaCost;

    public Attacks(String name, AttackType type, int damage, int manaCost) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.manaCost = manaCost;
    }

    //----------------------------------------------------------------------------------
    // Getters
    public String getName() {return name;}
    public AttackType getType() {return type;}
    public int getDamage() {return damage;}
    public int getManaCost() {return manaCost;}
}