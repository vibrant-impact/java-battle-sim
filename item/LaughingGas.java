
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;


public class LaughingGas extends Item {
    public LaughingGas() {
        super("Laughing Gas", 100);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Decrease Enemy Dexterity
        enemy.setDexterity(enemy.getDexterity() - 40);
        // 2. Decrease Enemy Health
        enemy.setHealth(enemy.getHealth() - 20);

        System.out.println(Color.ANSI_PURPLE + "❗ The enemy is incapacitated with laughter! 🤣" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Enemy's dexterity decreased by 40!" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Enemy's health decreased by 20!" + Color.ANSI_RESET);
    }
}    