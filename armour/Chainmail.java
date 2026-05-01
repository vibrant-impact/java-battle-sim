
package armour;

public class Chainmail extends Armour {  
    private int protectionAmount = 90;
    private int dexterityCost = 60;

    public Chainmail() {
        super(); // must be the first line
        super.setProtectionAmount(protectionAmount);
        super.setDexterityCost(dexterityCost);
        super.setArmourType("Chainmail");
    } // constructor
} // class