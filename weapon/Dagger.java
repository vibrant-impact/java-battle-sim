
package weapon;

import armour.Armour;
import warrior.Warrior;

public class Dagger extends Weapon {
    private int damageAmount = 50;
    private int dexterityCost = 25;
    private String weaponType = "Dagger";
    private int hitChance = 70; // ideally we want 60 - 80

    public Dagger() {
        super();
        super.setDamageAmount(damageAmount);
        super.setDexterityCost(dexterityCost);
        super.setWeaponType(weaponType);
    } // constructor

    public int strike(Warrior warrior, Armour armour, Weapon weapon) {
        int damage = 0;
        // Warrior object => strength(for damage bonus), dexterity(increase hit chance)
        // Armour object => dexterityCost(reduces hit chance)
        // Weapon object => dexterityCost(reduces hit chance), damageAmount(obvious)
        int finalDexterity = (warrior.getDexterity() / 10)
            + ((armour.getDexterityCost() / 10) + (weapon.getDexterityCost() / 10));
        int roll = super.randNum.nextInt(100) + 1;

        if(roll <= hitChance + finalDexterity) { // hit!
            damage = weapon.getDamageAmount() 
                + super.randNum.nextInt(warrior.getStrength() / 10);
        }
        
        return damage;
    } // strike()
    
} // class