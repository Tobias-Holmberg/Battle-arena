package actions;

public enum ManaPotionType {

    // Ska vi ha 1 eller flera
    SMALL(5);
    //MEDIUM(10),
    //LARGE(15);

    private final int potionVolume;
    //private int amount;

    ManaPotionType(int potionVolume) {
        this.potionVolume = potionVolume;
        //this.amount = amount;
    }

    /*
    public void usePotion(){
        if(amount > 0){
            amount--;
        }
    }


    public int getAmount() {
        return amount;
    }

     */

    public int getPotionVolume() {
        return potionVolume;
    }
}
