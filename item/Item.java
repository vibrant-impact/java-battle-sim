
package item;
import warrior.Warrior;
import armour.Armour;

public abstract class Item {
    private String itemName;
    private int goldCost;

    public Item(String itemName, int goldCost) {
        this.itemName = itemName;
        this.goldCost = goldCost;
    }

    public Item() {}

    // Getters
    public String getItemName() {
        return itemName;
    } 
    public int getGoldCost() {
        return goldCost;
    }

    // Setters
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public void setGoldCost(int goldCost) {
        this.goldCost = goldCost;
    }

    // Abstract method: Each child class MUST implement this
    public abstract void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour);
}