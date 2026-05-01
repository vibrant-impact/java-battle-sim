
package armour;

public class Platemail extends Armour {  
    private int protectionAmount = 150;
    private int dexterityCost = 80;

    public Platemail() {
        super(); // must be the first line
        super.setProtectionAmount(protectionAmount);
        super.setDexterityCost(dexterityCost);
        super.setArmourType("Platemail");
    } // constructor
} // class