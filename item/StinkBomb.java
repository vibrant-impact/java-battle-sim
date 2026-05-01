
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;

public class StinkBomb extends Item {
    public StinkBomb() {
        super("Stink Bomb", 150);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Decrease Enemy Dexterity
        enemy.setDexterity(enemy.getDexterity() - 30);
        // 2. Increase Player Protection
        pArmour.setProtectionAmount(pArmour.getProtectionAmount() + 30);
        
        System.out.println(Color.ANSI_PURPLE + "❗ The enemy is gagging! 🤢" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Enemy's dexterity decreased by 30!" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your protection has increased by 30!" + Color.ANSI_RESET);
    }
}