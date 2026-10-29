public abstract class PokemonFactory {
    private String name;
    private String type;

    public PokemonFactory(String name, String type) {
        this.name = name;
        this.type = type;
    }
    public String getName()  {return name;}
    public String getType() {return type;}



    protected void assignName(String name)  {this.name = name;}
    protected void assignType(String type)  {this.type = type;}


    public abstract void setName(String name);
    public abstract void setType(String type);
}


    /*
    protected int maxHp;
    protected int currentHp;

    protected int maxMana;
    protected int currentManna;

     */