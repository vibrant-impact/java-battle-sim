
package weapon;
import warrior.*;
import armour.*;
import item.*;

import java.security.SecureRandom;

public abstract class Weapon {
    protected SecureRandom randNum = new SecureRandom();
    private int damageAmount;
    private int dexterityCost;
    private String weaponType;

    public Weapon() {}

    // getters 
    public int getDamageAmount() {
        return this.damageAmount;
    }
    public int getDexterityCost() {
        return this.dexterityCost;
    }
    public String getWeaponType() {
        return this.weaponType;
    }

    // abstract method meaning it's poloymorphic (many-forms)
    public abstract int strike(Warrior warrior, Armour armour, Weapon weapon);

    // setters
    public void setDamageAmount(int damageAmount) {
        this.damageAmount = damageAmount;
    }
    public void setDexterityCost(int dexterityCost) {
        this.dexterityCost = dexterityCost;
    }
    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }

} // class