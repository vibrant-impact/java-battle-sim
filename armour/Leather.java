
package armour;

public class Leather extends Armour {  
    private int protectionAmount = 50;
    private int dexterityCost = 50;

    public Leather() {
        super(); // must be the first line
        super.setProtectionAmount(protectionAmount);
        super.setDexterityCost(dexterityCost);
        super.setArmourType("Leather");
    } // constructor
} // class