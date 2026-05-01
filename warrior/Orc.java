
package warrior;

public class Orc extends Warrior {
    private int minHealth = 250;
    private int bonusHealth = 120;
    private int minStrength = 180;
    private int bonusStrength = 90;
    private int minDexterity = 40;
    private int bonusDexterity = 15;
    private int gold = 50;

    public Orc() {
        super();
        super.setHealth(randNum.nextInt(bonusHealth) + minHealth); // 250 - 369
        super.setStrength(randNum.nextInt(bonusStrength) + minStrength);
        super.setDexterity(randNum.nextInt(bonusDexterity) + minDexterity);
        super.setCurrentGold(gold);
    } // constructor
} // class