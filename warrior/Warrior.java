
package warrior;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

import item.Item;

public abstract class Warrior {
    protected SecureRandom randNum = new SecureRandom();
    private int health;     // hit points when you hit 0 you are unsubscribed!
    private int strength;   // how hard you can hit, determines the damage
    private int dexterity;  // how nimble/fast/skilled/sure-footed you are 
    private int currentGold = 50; // currency for buying items in the shop
    private List<Item> inventory = new ArrayList<>(); // List to hold items the warrior has

    public Warrior() {}

    // getters
    public int getHealth() {
        return this.health;
    }
    public int getStrength() {
        return this.strength;
    }
    public int getDexterity() {
        return this.dexterity;
    }
    public int getCurrentGold() {
        return this.currentGold;
    }
    public List<Item> getInventory() {
        return this.inventory;
    }

    // setters
    public void setHealth(int health) {
        this.health = health;
    }
    public void setStrength(int strength) {
        this.strength = strength;
    }
    public void setDexterity(int dexterity) {
        this.dexterity = dexterity;
    }
    public void setCurrentGold(int currentGold) {
        this.currentGold = currentGold;
    }
    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }
    public void addItemToInventory(Item item) {
        this.inventory.add(item);
    }
    
    public void takeDamage(int damageAmount) {
        this.health -= damageAmount;
        if(this.health < 0)
            this.health = 0;
    }
    
} // class