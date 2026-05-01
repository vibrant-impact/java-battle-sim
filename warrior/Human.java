
package warrior;

public class Human extends Warrior {
    private int minHealth = 100;
    private int bonusHealth = 75;
    private int minStrength = 100;
    private int bonusStrength = 75;
    private int minDexterity = 50;
    private int bonusDexterity = 25;
    private int gold = 50;

    public Human() {
        super();
        super.setHealth(randNum.nextInt(bonusHealth) + minHealth); // 100 - 174
        super.setStrength(randNum.nextInt(bonusStrength) + minStrength);
        super.setDexterity(randNum.nextInt(bonusDexterity) + minDexterity);
        super.setCurrentGold(gold);
    } // constructor
} // class