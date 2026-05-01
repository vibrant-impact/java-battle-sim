
package warrior;

public class Elf extends Warrior {
    private int minHealth = 150;
    private int bonusHealth = 85;
    private int minStrength = 80;
    private int bonusStrength = 55;
    private int minDexterity = 70;
    private int bonusDexterity = 30;
    private int gold = 50;

    public Elf() {
        super();
        super.setHealth(randNum.nextInt(bonusHealth) + minHealth); // 150 - 234
        super.setStrength(randNum.nextInt(bonusStrength) + minStrength);
        super.setDexterity(randNum.nextInt(bonusDexterity) + minDexterity);
        super.setCurrentGold(gold);
    } // constructor
} // class