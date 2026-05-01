
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;

public class ThrowingKnives extends Item {
    public ThrowingKnives() {
        super("Throwing Knives", 100);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Dexterity
        player.setDexterity(player.getDexterity() + 30);
        // 2. Decrease Enemy Health
        enemy.setHealth(enemy.getHealth() - 20);

        System.out.println(Color.ANSI_PURPLE + "❗ You throw the knives with precision! 🗡️" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your dexterity has increased by 30!" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Enemy's health has decreased by 20!" + Color.ANSI_RESET);
    }
}