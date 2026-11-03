import Attacks.Attacks;
import Pokemons.Vaporeon;

public class Main {
    public static void main(String[] args) {


        Vaporeon vaporeon = new Vaporeon(12,12);

        System.out.println(vaporeon.getName() + " " + vaporeon.getType());

        for (Attacks attacks : vaporeon.getAttacks()) {
            System.out.println(attacks.getName() + " " + attacks.getType());
        }

        //Ui.mainMenyUi();




        /*
        Klasser

        EffectivenessType
        Klass med stor switch som kollar Attackens Effectiveness om 2x dmg eller less dmg eller normal

        ------------------------

        Lists
        en klass med alla listor som
        List med Attack per type (Fire, Water, Grass, Ground, mm)
        List med Pokemon's premade's
        vad mer kan vara bra här?


        ------------------------

        Vaporeon
        En hård kodad Pokemon som går att välja
        har sina attacker
        och sina stats


        ------------------------

        Ui
        Ansvarar för alla switches
        Ansvarar för allt användaren ser som meny

        ------------------------

        Health
        Current Hp
        Max Hp
        Calculate healing
        Calculate damaged taken

        generate Hp for the Reg Pokemon

        ------------------------

        Mana
        Current Mana
        Max Mana
        Calculate abilities cost

        generate Mana for the Reg Pokemon

        ------------------------

        Attacks.Attacks
        asdasd
        asdasd
        asdasd

        ------------------------

        ContainUi
        Strings msg

        ------------------------

        UserInputControl
        Check Strings for numbers
        Check int choices in menyUi's

        ------------------------
        */


    }
}
